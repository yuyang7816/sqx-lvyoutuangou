package com.sqx.travel.tour.service.impl;

import cn.hutool.core.io.FileUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.core.utils.GenUtil;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.common.file.domain.UploadRes;
import com.sqx.common.redis.utils.ConfigUtil;
import com.sqx.domain.repository.domain.travel.*;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.travel.*;
import com.sqx.domain.repository.service.sys.IUserService;
import com.sqx.domain.repository.service.travel.*;
import com.sqx.travel.file.service.FileService;
import com.sqx.travel.publication.record.db.service.IPublicationRecordService;
import com.sqx.travel.tour.domain.bo.*;
import com.sqx.travel.tour.enums.TravelBaseInfoStatus;
import com.sqx.travel.tour.enums.TravelTimePeriodStatus;
import com.sqx.travel.tour.service.TravelBaseInfoService;
import com.sqx.travel.tour.utils.TravelDateUtil;
import com.sqx.travel.utils.SortField;
import com.sqx.travel.utils.excel.ExcelUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.io.File;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2024/8/6
 */
@Service
public class TravelBaseInfoServiceImpl implements TravelBaseInfoService {
    @Resource
    private ITravelBaseInfoService travelBaseInfoService;
    @Resource
    private ITravelTimePeriodService travelTimePeriodService;
    @Resource
    private ITravelJourneyService travelJourneyService;
    @Resource
    private ITravelApplyInfoService travelApplyInfoService;
    @Resource
    private IUserService userService;
    @Resource
    private ITravelCollectService iTravelCollectService;
    @Resource
    private ICommentService iCommentService;
    @Resource
    private IPublicationRecordService iPublicationRecordService;
    @Resource
    private ITravelApplyInfoService iTravelApplyInfoService;
    @Resource
    private FileService fileService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result save(TravelBaseInfoSaveBo travelBaseInfoSaveBo) {
        checkBaseInfoParam(travelBaseInfoSaveBo);

        checkPublisher(travelBaseInfoSaveBo.getPublisherId());

        // 保存基本信息
        TravelBaseInfo travelBaseInfo = new TravelBaseInfo();
        BeanUtils.copyProperties(travelBaseInfoSaveBo,travelBaseInfo);
        travelBaseInfo.setStatus(TravelBaseInfoStatus.ENABLE.code());
        travelBaseInfoService.save(travelBaseInfo);

        // 保存时间段
        if (CollectionUtils.isNotEmpty(travelBaseInfoSaveBo.getTravelTimePeriodList())) {
            List<TravelTimePeriodSaveData> travelTimePeriodList = travelBaseInfoSaveBo.getTravelTimePeriodList();
            for (TravelTimePeriodSaveData travelTimePeriodSaveData : travelTimePeriodList) {
                TravelTimePeriod travelTimePeriod = new TravelTimePeriod();
                BeanUtils.copyProperties(travelTimePeriodSaveData, travelTimePeriod);
                travelTimePeriod.setBaseInfoId(travelBaseInfo.getId());
                travelTimePeriod.setStatus(TravelTimePeriodStatus.ENABLE.code());
                travelTimePeriodService.save(travelTimePeriod);

                // 保存具体行程
                if (CollectionUtils.isNotEmpty(travelTimePeriodSaveData.getTravelJourneyList())) {
                    List<TravelJourney> travelJourneyList = travelTimePeriodSaveData.getTravelJourneyList();
                    for (TravelJourney travelJourney : travelJourneyList) {
                        travelJourney.setBaseInfoId(travelBaseInfo.getId());
                        travelJourney.setTimePeriodId(travelTimePeriod.getId());
                    }

                    travelJourneyService.saveBatch(travelJourneyList);
                }
            }
        }

        userService.decrPublishNum(travelBaseInfoSaveBo.getPublisherId(), 1);
        iPublicationRecordService.saveTravel(travelBaseInfoSaveBo.getPublisherId(), travelBaseInfo.getId());
        return Result.success(travelBaseInfo);
    }

    private void checkPublisher(Long publisherId) {
        UserEntity userEntity = userService.getById(publisherId);
        if (Objects.isNull(userEntity)) {
            throw new BizException("发布者信息不存在");
        }

        if (userEntity.getPublishNum() < 1) {
            throw new BizException("发布次数不足");
        }

        String deposit = ConfigUtil.getConfigValue("446");
        if (userEntity.getDeposit().compareTo(new BigDecimal(deposit)) < 0) {
            throw new BizException("保证金余额不足, 请先缴纳保证金");
        }
    }

    /**
     * 校验旅游信息保存参数
     * @param travelBaseInfoSaveBo
     */
    private void checkBaseInfoParam(TravelBaseInfoSaveBo travelBaseInfoSaveBo) {
        // 校验旅游时间段
        checkTimePeriod(travelBaseInfoSaveBo.getTravelTimePeriodList());

        // 旅游时间不能重复
//        checkRepeatTimePeriod(travelBaseInfoSaveBo.getTravelTimePeriodList(), null);
    }

    /**
     * 结束时间是否早于开始时间
     * @param travelTimePeriodList
     */
    private void checkTimePeriod(List<TravelTimePeriodSaveData> travelTimePeriodList) {
        if (CollectionUtils.isEmpty(travelTimePeriodList)) {
            throw new BizException("旅游时间段不能为空");
        }

        for (TravelTimePeriodSaveData travelTimePeriodSaveData : travelTimePeriodList) {
            // 旅游结束时间不能早于开始时间
            if (TravelDateUtil.checkEndTimeEarlierThanStartTime(travelTimePeriodSaveData.getStartTime(), travelTimePeriodSaveData.getEndTime())) {
                throw new SqxException("旅游结束时间不能早于开始时间");
            }

            // 旅游开始时间不能早于当前时间
            if (TravelDateUtil.checkTimeEarlierThanNow(travelTimePeriodSaveData.getStartTime())){
                throw new SqxException("旅游开始时间不能早于当前时间");
            }
        }
    }

    /**
     * 校验旅游时间段是否重复
     * @param travelTimePeriodList 时间段列表
     * @param baseInfoId 旅游信息id
     */
    private void checkRepeatTimePeriod(List<TravelTimePeriodSaveData> travelTimePeriodList, Long baseInfoId) {
        // 查询已经有的时间段
        if (Objects.nonNull(baseInfoId)) {
            QueryWrapper<TravelTimePeriod> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(TravelTimePeriod::getBaseInfoId, baseInfoId);
            List<TravelTimePeriod> timePeriodList = travelTimePeriodService.list(queryWrapper);

            List<TravelTimePeriodSaveData> alreadyTimePeriodList = timePeriodList.stream().map(item -> {
                TravelTimePeriodSaveData travelTimePeriodSaveData = new TravelTimePeriodSaveData();
                travelTimePeriodSaveData.setStartTime(item.getStartTime());
                travelTimePeriodSaveData.setEndTime(item.getEndTime());

                return travelTimePeriodSaveData;
            }).collect(Collectors.toList());

            travelTimePeriodList.addAll(alreadyTimePeriodList);
        }

        if (checkForOverlap(travelTimePeriodList)) {
            throw new SqxException("旅游时间段有重叠，请检查后再提交");
        }
    }

    /**
     * 校验时间段是否有重叠
     * @param travelTimePeriodList
     * @return
     */
    private boolean checkForOverlap(List<TravelTimePeriodSaveData> travelTimePeriodList) {
        // 按开始时间排序
        travelTimePeriodList.sort(Comparator.comparing(TravelTimePeriodSaveData::getStartTime));

        TravelTimePeriodSaveData prev = null;
        for (TravelTimePeriodSaveData current : travelTimePeriodList) {
            if (prev != null && prev.getEndTime().isAfter(current.getStartTime())) {
                // 发现重叠
                return true;
            }

            prev = current;
        }

        // 没有重叠
        return false;
    }

    @Override
    public Result page(Integer page, Integer limit, TravelBaseInfoListBo travelBaseInfoListBo) {
        Page<TravelBaseInfo> initPage = PageUtil.initPage(page, limit);

        QueryWrapper<TravelBaseInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(travelBaseInfoListBo.getTitle()), TravelBaseInfo::getTitle, travelBaseInfoListBo.getTitle())
                .like(StringUtils.isNotBlank(travelBaseInfoListBo.getTag()), TravelBaseInfo::getTag, travelBaseInfoListBo.getTag())
                .eq(StringUtils.isNotBlank(travelBaseInfoListBo.getCity()), TravelBaseInfo::getCity, travelBaseInfoListBo.getCity())
                .eq(Objects.nonNull(travelBaseInfoListBo.getChoiceness()), TravelBaseInfo::getChoiceness, travelBaseInfoListBo.getChoiceness())
                .eq(Objects.nonNull(travelBaseInfoListBo.getPublisherId()), TravelBaseInfo::getPublisherId, travelBaseInfoListBo.getPublisherId())
                .eq(Objects.nonNull(travelBaseInfoListBo.getStatus()), TravelBaseInfo::getStatus, travelBaseInfoListBo.getStatus())
                .orderByDesc(TravelBaseInfo::getCreateTime);

        if (CollectionUtils.isNotEmpty(travelBaseInfoListBo.getSortFields())) {
            for (SortField sortField : travelBaseInfoListBo.getSortFields()) {
                switch (sortField.getField()) {
                    case "price":
                        if ("asc".equals(sortField.getOrder())) {
                            queryWrapper.lambda().orderByAsc(TravelBaseInfo::getPrice);
                        } else {
                            queryWrapper.lambda().orderByDesc(TravelBaseInfo::getPrice);
                        }
                        break;
                    default:
                        break;
                }
            }
        }

        queryWrapper.lambda().orderByDesc(TravelBaseInfo::getCreateTime);

        IPage<TravelBaseInfo> baseInfoIPage = travelBaseInfoService.page(initPage, queryWrapper);
        List<TravelBaseInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(baseInfoIPage.getRecords())) {
            for (TravelBaseInfo travelBaseInfo : baseInfoIPage.getRecords()) {
                TravelBaseInfoVo vo = new TravelBaseInfoVo();
                BeanUtils.copyProperties(travelBaseInfo, vo);

                UserEntity publisher = userService.getById(travelBaseInfo.getPublisherId());
                if (publisher != null) {
                    vo.setPublisherName(publisher.getUserName());
                }

                // 最新一条评论
                Comment comment = iCommentService.getOne(new LambdaQueryWrapper<Comment>()
                        .eq(Comment::getParentId, 0)
                        .eq(Comment::getTargetId, travelBaseInfo.getId())
                        .eq(Comment::getTargetType, 2)
                        .last("limit 1")
                );

                if (Objects.nonNull(comment)) {
                    UserEntity userEntity = userService.getById(comment.getUserId());

                    CommentVo commentVo = new CommentVo();
                    BeanUtils.copyProperties(comment, commentVo);
                    commentVo.setUserEntity(userEntity);
                    vo.setCommentVo(commentVo);
                }

                List<Long> baseInfoIds = new ArrayList<>();
                baseInfoIds.add(travelBaseInfo.getId());
                long count = iTravelApplyInfoService.countTourNum(baseInfoIds);
                vo.setApplyCount(count);

                voList.add(vo);
            }
        }

        IPage<TravelBaseInfoVo> voIPage = PageUtil.copyPage(baseInfoIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result info(Long userId, Long baseInfoId) {
        TravelBaseInfoVo vo = new TravelBaseInfoVo();

        // 查询旅游基本信息
        TravelBaseInfo travelBaseInfo = travelBaseInfoService.getById(baseInfoId);
        if (Objects.isNull(travelBaseInfo)) {
            throw new SqxException("旅游信息不存在");
        }
        BeanUtils.copyProperties(travelBaseInfo, vo);

        // 旅游时间段
        List<TravelTimePeriodVo> travelTimePeriodVoList = getTravelTimePeriod(baseInfoId, travelBaseInfo.getNumber());
        vo.setTravelTimePeriodVoList(travelTimePeriodVoList);

        // 已售数量
        Long soldNum = getSoldNum(baseInfoId);
        vo.setSoldNum(soldNum);

        // 发布者用户名和联系方式
        UserEntity publisherUserInfo = userService.getById(travelBaseInfo.getPublisherId());
        if (Objects.nonNull(publisherUserInfo)) {
            vo.setPublisherName(publisherUserInfo.getUserName());
            vo.setPublisherAvatar(publisherUserInfo.getAvatar());
        }

        // 用户是否收藏
        boolean hasCollect = checkUserCollectTravel(userId, travelBaseInfo.getId());
        vo.setHasCollect(hasCollect);

        travelBaseInfoService.incrView(baseInfoId, 1);
        return Result.success(vo);
    }

    private boolean checkUserCollectTravel(Long userId, Long baseInfoId) {
        if (Objects.isNull(userId)) {
            return false;
        }

        return iTravelCollectService.checkUserCollect(userId, baseInfoId, 1);
    }

    /**
     * 获取团游已售数量
     * @param baseInfoId
     * @return
     */
    private Long getSoldNum(Long baseInfoId) {
        List<Long> list = new ArrayList<>();
        list.add(baseInfoId);
        return travelApplyInfoService.countTourNum(list);
    }

    /**
     * 查询旅游时间段
     * @param baseInfoId
     * @return
     */
    private List<TravelTimePeriodVo> getTravelTimePeriod(Long baseInfoId, Integer num) {
        QueryWrapper<TravelTimePeriod> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TravelTimePeriod::getBaseInfoId, baseInfoId)
                .orderByDesc(TravelTimePeriod::getStartTime);
        List<TravelTimePeriod> timePeriodList = travelTimePeriodService.list(queryWrapper);

        List<TravelTimePeriodInfoVo> timePeriodInfoVoList = new ArrayList<>();
        for (TravelTimePeriod travelTimePeriod : timePeriodList) {
            TravelTimePeriodInfoVo vo = new TravelTimePeriodInfoVo();
            BeanUtils.copyProperties(travelTimePeriod, vo);

            // 当前已约人数
            Long currNum = getCurrNum(baseInfoId, travelTimePeriod.getId());
            vo.setCurrNum(currNum);

            if (1 == travelTimePeriod.getStatus() && currNum >= num) {
                vo.setStatus(3);
            }

            // 周几
            vo.setStartDayOfWeek(travelTimePeriod.getStartTime().getDayOfWeek().getValue());
            vo.setEndDayOfWeek(travelTimePeriod.getEndTime().getDayOfWeek().getValue());

            // 旅游行程
            List<TravelJourney> travelJourneyList = travelJourneyService.list(new LambdaQueryWrapper<TravelJourney>()
                    .eq(TravelJourney::getBaseInfoId, baseInfoId)
                    .eq(TravelJourney::getTimePeriodId, travelTimePeriod.getId())
            );
            vo.setTravelJourneyList(travelJourneyList);

            timePeriodInfoVoList.add(vo);
        }

        Map<String, List<TravelTimePeriodInfoVo>> timePeriodMap = timePeriodInfoVoList.stream().collect(Collectors.groupingBy(item -> item.getStartTime().toLocalDate().format(DateTimeFormatter.ofPattern("yyyy-MM"))));
        List<TravelTimePeriodVo> travelTimePeriodVoList = new ArrayList<>();
        timePeriodMap.forEach((date, list) -> {
            TravelTimePeriodVo travelTimePeriodVo = new TravelTimePeriodVo();
            travelTimePeriodVo.setDate(date);
            travelTimePeriodVo.setTravelTimePeriodList(list);

            travelTimePeriodVoList.add(travelTimePeriodVo);
        });

        travelTimePeriodVoList.sort(Comparator.comparing(TravelTimePeriodVo::getDate));
        return travelTimePeriodVoList;
    }

    /**
     * 获取团游时间段已约人数
     * @param baseInfoId
     * @param timePeriodId
     * @return
     */
    private Long getCurrNum(Long baseInfoId, Long timePeriodId) {
        QueryWrapper<TravelApplyInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TravelApplyInfo::getBaseInfoId, baseInfoId)
                .eq(TravelApplyInfo::getTimePeriodId, timePeriodId);

        return travelApplyInfoService.count(queryWrapper);
    }

    @Override
    public Result update(TravelBaseInfoUpdateBo travelBaseInfoUpdateBo) {
        TravelBaseInfo travelBaseInfo = travelBaseInfoService.getById(travelBaseInfoUpdateBo.getId());
        if (Objects.isNull(travelBaseInfo)) {
            throw new SqxException("旅游信息不存在");
        }

        BeanUtils.copyProperties(travelBaseInfoUpdateBo, travelBaseInfo);
        travelBaseInfoService.updateById(travelBaseInfo);

        if (CollectionUtils.isNotEmpty(travelBaseInfoUpdateBo.getTravelTimePeriodList())) {
            // 删除原有时间段
            travelTimePeriodService.remove(new LambdaQueryWrapper<TravelTimePeriod>()
                    .eq(TravelTimePeriod::getBaseInfoId, travelBaseInfo.getId())
            );

            // 删除原有路程
            travelJourneyService.remove(new LambdaQueryWrapper<TravelJourney>()
                    .eq(TravelJourney::getBaseInfoId, travelBaseInfo.getId())
            );

            List<TravelTimePeriodSaveData> travelTimePeriodList = travelBaseInfoUpdateBo.getTravelTimePeriodList();
            for (TravelTimePeriodSaveData travelTimePeriodSaveData : travelTimePeriodList) {
                TravelTimePeriod travelTimePeriod = new TravelTimePeriod();
                BeanUtils.copyProperties(travelTimePeriodSaveData, travelTimePeriod);
                travelTimePeriod.setBaseInfoId(travelBaseInfo.getId());
                travelTimePeriod.setStatus(TravelTimePeriodStatus.ENABLE.code());
                travelTimePeriodService.save(travelTimePeriod);

                // 保存具体行程
                if (CollectionUtils.isNotEmpty(travelTimePeriodSaveData.getTravelJourneyList())) {
                    List<TravelJourney> travelJourneyList = travelTimePeriodSaveData.getTravelJourneyList();
                    for (TravelJourney travelJourney : travelJourneyList) {
                        travelJourney.setBaseInfoId(travelBaseInfo.getId());
                        travelJourney.setTimePeriodId(travelTimePeriod.getId());
                    }

                    travelJourneyService.saveBatch(travelJourneyList);
                }
            }
        }

        return Result.success();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result delete(Long baseInfoId) {
        TravelBaseInfo travelBaseInfo = travelBaseInfoService.getById(baseInfoId);
        if (Objects.isNull(travelBaseInfo)) {
            throw new SqxException("旅游信息不存在");
        }

        travelBaseInfoService.removeById(baseInfoId);

        TravelBaseInfoServiceImpl currentProxy = (TravelBaseInfoServiceImpl) AopContext.currentProxy();
        // 删除旅游时间段
        currentProxy.removeTimePeriod(baseInfoId);

        // 删除旅游行程
        currentProxy.removeJourney(baseInfoId);
        return Result.success();
    }

    @Override
    public Result destination(DestinationBo destinationBo) {
        Page<TravelBaseInfo> initPage = PageUtil.initPage(destinationBo.getPage(), destinationBo.getLimit());

        QueryWrapper<TravelBaseInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(destinationBo.getChoiceness()), TravelBaseInfo::getChoiceness, destinationBo.getChoiceness())
                .eq(Objects.nonNull(destinationBo.getStatus()), TravelBaseInfo::getStatus, destinationBo.getStatus())
                .like(TravelBaseInfo::getCity, destinationBo.getAreaName());

        IPage<TravelBaseInfo> travelBaseInfoIPage = travelBaseInfoService.page(initPage, queryWrapper);
        List<TravelBaseInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(travelBaseInfoIPage.getRecords())) {
            for (TravelBaseInfo travelBaseInfo : travelBaseInfoIPage.getRecords()) {
                TravelBaseInfoVo vo = new TravelBaseInfoVo();
                BeanUtils.copyProperties(travelBaseInfo, vo);

                // 已售数量
                Long soldNum = getSoldNum(travelBaseInfo.getId());
                vo.setSoldNum(soldNum);

                voList.add(vo);
            }
        }

        voList.sort(Comparator.comparing(TravelBaseInfoVo::getSoldNum).reversed());
        IPage<TravelBaseInfoVo> voIPage = PageUtil.copyPage(travelBaseInfoIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result classify(TravelBaseInfoClassifyBo travelBaseInfoClassifyBo) {
        Page<TravelBaseInfoVo> initPage = PageUtil.initPage(travelBaseInfoClassifyBo.getPage(), travelBaseInfoClassifyBo.getLimit());

        if (1 == travelBaseInfoClassifyBo.getClassify()) {
            IPage<TravelBaseInfoVo> voIPage = overseaPremium(initPage);
            return Result.success(voIPage);
        }

        if (2 == travelBaseInfoClassifyBo.getClassify()) {
            IPage<TravelBaseInfoVo> voIPage = topRate(initPage);
            return Result.success(voIPage);
        }

        if (3 == travelBaseInfoClassifyBo.getClassify()) {
            IPage<TravelBaseInfoVo> voIPage = visaExempt(initPage);
            return Result.success(voIPage);
        }

        if (4 == travelBaseInfoClassifyBo.getClassify()) {
            IPage<TravelBaseInfoVo> voIPage = latest(initPage);
            return Result.success(voIPage);
        }

        if (5 == travelBaseInfoClassifyBo.getClassify()) {
            IPage<TravelBaseInfoVo> voIPage = domestic(initPage);
            return Result.success(voIPage);
        }

        if (6 == travelBaseInfoClassifyBo.getClassify()) {
            IPage<TravelBaseInfoVo> voIPage = hot(initPage);
            return Result.success(voIPage);
        }

        if (7 == travelBaseInfoClassifyBo.getClassify()) {
            IPage<TravelBaseInfoVo> voIPage = oversea(initPage);
            return Result.success(voIPage);
        }

        throw new BizException("不支持的分类");
    }

    @Override
    public Result overseaType(TravelBaseInfoOverseaTypeBo travelBaseInfoOverseaTypeBo) {
        Page<TravelBaseInfoVo> initPage = PageUtil.initPage(travelBaseInfoOverseaTypeBo.getPage(), travelBaseInfoOverseaTypeBo.getLimit());
        IPage<TravelBaseInfoVo> voIPage = travelBaseInfoService.overseaType(initPage, travelBaseInfoOverseaTypeBo.getType());
        return Result.success(voIPage);
    }

    @Override
    public Result unRefPage(UnRefPageBo unRefPageBo) {
        Page<TravelBaseInfoVo> initPage = PageUtil.initPage(unRefPageBo.getPage(), unRefPageBo.getLimit());
        IPage<TravelBaseInfoVo> voIPage = travelBaseInfoService.unRefPage(initPage, unRefPageBo);
        return Result.success(voIPage);
    }

    @Override
    public Result<IPage<BaseInfoApplyListVo>> applyList(BaseInfoApplyListBo baseInfoApplyListBo) {
        Page<BaseInfoApplyListVo.ApplyInfo> initPage = PageUtil.initPage(baseInfoApplyListBo.getPage(), baseInfoApplyListBo.getLimit());
        IPage<BaseInfoApplyListVo.ApplyInfo> iPage = travelBaseInfoService.applyPage(initPage, baseInfoApplyListBo);
        if (CollectionUtils.isEmpty(iPage.getRecords())) {
            return Result.success(new Page<>());
        }

        Map<String, List<BaseInfoApplyListVo.ApplyInfo>> applyInfoMap = iPage.getRecords()
                .stream()
                .collect(Collectors.groupingBy(BaseInfoApplyListVo.ApplyInfo::getOrderNum));

        List<BaseInfoApplyListVo> voList = new ArrayList<>();
        applyInfoMap.forEach((key, value) -> {
            BaseInfoApplyListVo vo = new BaseInfoApplyListVo();
            vo.setOrderNum(key);
            vo.setAmount(value.get(0).getAmount());
            vo.setConsignee(value.get(0).getConsignee());
            vo.setMobile(value.get(0).getMobile());
            vo.setStartTime(value.get(0).getStartTime());
            vo.setEndTime(value.get(0).getEndTime());
            vo.setOrderStatus(value.get(0).getOrderStatus());
            vo.setOrderId(value.get(0).getOrderId());
            vo.setApplyInfos(value);

            voList.add(vo);
        });

        voList.sort(Comparator.comparing(BaseInfoApplyListVo::getOrderNum).reversed());
        IPage<BaseInfoApplyListVo> voIPage = PageUtil.copyPage(iPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result exportApplyList(BaseInfoApplyListBo baseInfoApplyListBo) {
        List<BaseInfoApplyListVo.ApplyInfo> voList = travelBaseInfoService.applyList(baseInfoApplyListBo);

        List<BaseInfoApplyListExportData> exportData = voList.stream().map(item -> {
            BaseInfoApplyListExportData data = new BaseInfoApplyListExportData();
            BeanUtils.copyProperties(item, data);

            data.setApplyTime(item.getCreateTime());
            return data;
        }).collect(Collectors.toList());

        File file = new File("tmp/" + GenUtil.genOrderNo() + ".xlsx");
        try {
            FileUtil.touch(file);
            ExcelUtil.write(file, BaseInfoApplyListExportData.class, exportData);

            UploadRes res = fileService.upload(file);

            return Result.success(res);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 删除临时文件
            FileUtil.del(file);
        }

        return Result.failed();
    }

    @Override
    public Result adminSave(TravelBaseInfoAdminSaveBo travelBaseInfoAdminSaveBo) {
        checkPublisher(travelBaseInfoAdminSaveBo.getPublisherId());

        // 保存基本信息
        TravelBaseInfo travelBaseInfo = new TravelBaseInfo();
        BeanUtils.copyProperties(travelBaseInfoAdminSaveBo,travelBaseInfo);
        travelBaseInfo.setStatus(TravelBaseInfoStatus.ENABLE.code());
        travelBaseInfoService.save(travelBaseInfo);

        userService.decrPublishNum(travelBaseInfoAdminSaveBo.getPublisherId(), 1);
        iPublicationRecordService.saveTravel(travelBaseInfoAdminSaveBo.getPublisherId(), travelBaseInfo.getId());
        return Result.success(travelBaseInfo);
    }

    @Override
    public Result updateStatus(UpdateBaseInfoStatusBo updateBaseInfoStatusBo) {
        checkDeposit(updateBaseInfoStatusBo.getBaseInfoId());

        travelBaseInfoService.update(new TravelBaseInfo(), new LambdaUpdateWrapper<TravelBaseInfo>()
                .eq(TravelBaseInfo::getId, updateBaseInfoStatusBo.getBaseInfoId())
                .set(TravelBaseInfo::getStatus, updateBaseInfoStatusBo.getStatus())
        );

        return Result.success();
    }

    private void checkDeposit(Long baseInfoId) {
        TravelBaseInfo travelBaseInfo = travelBaseInfoService.getById(baseInfoId);
        if (Objects.isNull(travelBaseInfo)) {
            throw new BizException("旅游信息不存在");
        }

        UserEntity userEntity = userService.getById(travelBaseInfo.getPublisherId());
        if (Objects.isNull(userEntity)) {
            throw new BizException("发布者用户不存在");
        }

        String deposit = ConfigUtil.getConfigValue("446");
        if (userEntity.getDeposit().compareTo(new BigDecimal(deposit)) < 0) {
            throw new BizException("保证金余额不足, 请先缴纳保证金");
        }
    }

    /**
     * 国际路线
     * @param initPage
     * @return
     */
    private IPage<TravelBaseInfoVo> oversea(Page<TravelBaseInfoVo> initPage) {
        return travelBaseInfoService.oversea(initPage);
    }

    /**
     * 当季热品
     * @param initPage
     * @return
     */
    private IPage<TravelBaseInfoVo> hot(Page<TravelBaseInfoVo> initPage) {
        return travelBaseInfoService.hot(initPage);
    }

    /**
     * 国内精品
     * @param initPage
     * @return
     */
    private IPage<TravelBaseInfoVo> domestic(Page<TravelBaseInfoVo> initPage) {
        return travelBaseInfoService.domestic(initPage);
    }

    /**
     * 最新上架
     * @param initPage
     * @return
     */
    private IPage<TravelBaseInfoVo> latest(Page<TravelBaseInfoVo> initPage) {
        return travelBaseInfoService.latest(initPage);
    }

    /**
     * 免签出行
     * @param initPage
     * @return
     */
    private IPage<TravelBaseInfoVo> visaExempt(Page<TravelBaseInfoVo> initPage) {
        return travelBaseInfoService.visaExempt(initPage);
    }

    /**
     * 好评榜单
     * @param initPage
     * @return
     */
    private IPage<TravelBaseInfoVo> topRate(Page<TravelBaseInfoVo> initPage) {
        return travelBaseInfoService.topRate(initPage);
    }

    /**
     * 境外精品
     * @param initPage
     * @return
     */
    private IPage<TravelBaseInfoVo> overseaPremium(Page<TravelBaseInfoVo> initPage) {
        return travelBaseInfoService.overseaPremium(initPage);
    }

    /**
     * 删除旅游行程
     * @param baseInfoId
     */
    @Transactional(rollbackFor = Exception.class)
    public void removeJourney(Long baseInfoId) {
        QueryWrapper<TravelJourney> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TravelJourney::getBaseInfoId,baseInfoId);

        travelJourneyService.remove(queryWrapper);
    }

    /**
     * 删除旅游时间段
     * @param baseInfoId
     */
    @Transactional(rollbackFor = Exception.class)
    public void removeTimePeriod(Long baseInfoId) {
        QueryWrapper<TravelTimePeriod> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TravelTimePeriod::getBaseInfoId, baseInfoId);

        travelTimePeriodService.remove(queryWrapper);
    }
}
