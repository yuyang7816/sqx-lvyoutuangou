package com.sqx.travel.points.task.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.mapper.app.UserDao;
import com.sqx.domain.repository.service.travel.IUserPointsDetailService;
import com.sqx.travel.points.task.db.service.IPointsTaskService;
import com.sqx.travel.points.task.domain.bo.PointsTaskInfoBo;
import com.sqx.travel.points.task.domain.bo.PointsTaskPageBo;
import com.sqx.travel.points.task.domain.bo.PointsTaskSaveBo;
import com.sqx.travel.points.task.domain.bo.PointsTaskUpdateBo;
import com.sqx.travel.points.task.domain.entity.PointsTask;
import com.sqx.travel.points.task.domain.vo.PointsTaskVo;
import com.sqx.travel.points.task.service.PointsTaskService;
import com.sqx.travel.points.user.db.service.IPointsTaskUserService;
import com.sqx.travel.points.user.domain.entity.PointsTaskUser;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 积分任务 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:10:36
 */
@Service
public class PointsTaskServiceImpl implements PointsTaskService {

    @Resource
    private IPointsTaskService iPointsTaskService;
    @Resource
    private IPointsTaskUserService iPointsTaskUserService;
    @Resource
    private UserDao userDao;
    @Resource
    private IUserPointsDetailService iUserPointsDetailService;

    @Override
    public void saveInfo(PointsTaskSaveBo pointsTaskSaveBo) {
        PointsTask pointsTask = new PointsTask();
        BeanUtils.copyProperties(pointsTaskSaveBo, pointsTask);
        pointsTask.setStatus(1);

        iPointsTaskService.save(pointsTask);
    }

    @Override
    public IPage<PointsTaskVo> pageInfo(PointsTaskPageBo pointsTaskPageBo) {
        Page<PointsTask> initPage = PageUtil.initPage(pointsTaskPageBo.getPage(), pointsTaskPageBo.getLimit());

        QueryWrapper<PointsTask> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .orderByDesc(PointsTask::getCreateTime);

        IPage<PointsTask> iPage = iPointsTaskService.page(initPage, queryWrapper);
        List<PointsTaskVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (PointsTask record : iPage.getRecords()) {
                PointsTaskVo vo = new PointsTaskVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<PointsTaskVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public PointsTaskVo info(PointsTaskInfoBo pointsTaskInfoBo) {
        PointsTask pointsTask = iPointsTaskService.getById(pointsTaskInfoBo.getId());
        if (Objects.isNull(pointsTask)) {
            throw new BizException("信息不存在");
        }

        PointsTaskVo vo = new PointsTaskVo();
        BeanUtils.copyProperties(pointsTask, vo);
        return vo;
    }

    @Override
    public void updateInfo(PointsTaskUpdateBo pointsTaskUpdateBo) {
        PointsTask pointsTask = new PointsTask();
        BeanUtils.copyProperties(pointsTaskUpdateBo, pointsTask);

        iPointsTaskService.updateById(pointsTask);
    }

    @Override
    public void delete(PointsTaskInfoBo pointsTaskInfoBo) {
        iPointsTaskService.removeById(pointsTaskInfoBo.getId());
    }

    @Override
    public List<PointsTaskVo> userTaskList(Long userId) {
        // 查询所有启用的任务
        QueryWrapper<PointsTask> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(PointsTask::getStatus, 1)
                .orderByDesc(PointsTask::getCreateTime);
        List<PointsTask> pointsTaskList = iPointsTaskService.list(queryWrapper);

        // 查询用户已经做过的任务
        // 做过的一次性任务
        List<PointsTaskUser> userCompletedOnceTaskList = iPointsTaskUserService.listCompletedTask(userId, null,2);

        // 做过的每日任务
        List<PointsTaskUser> userCompletedDailyTaskList = iPointsTaskUserService.listCompletedTask(userId, null,1);

        userCompletedDailyTaskList.addAll(userCompletedOnceTaskList);
        Set<Long> userCompletedTaskIds = userCompletedDailyTaskList.stream().map(PointsTaskUser::getTaskId).collect(Collectors.toSet());

        List<PointsTaskVo> voList = new ArrayList<>();
        for (PointsTask pointsTask : pointsTaskList) {
            PointsTaskVo vo = new PointsTaskVo();
            BeanUtils.copyProperties(pointsTask, vo);
            vo.setCompleted(userCompletedTaskIds.contains(pointsTask.getId()));

            voList.add(vo);
        }

        return voList;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void completedTask(Long userId, Long taskId) {
        PointsTask pointsTask = iPointsTaskService.getById(taskId);
        if (Objects.isNull(pointsTask)) {
            throw new BizException("任务不存在");
        }

        // 校验用户是否已经完成过此任务
        List<PointsTaskUser> pointsTaskUserList = iPointsTaskUserService.listCompletedTask(userId, taskId, pointsTask.getType());
        if (CollectionUtils.isNotEmpty(pointsTaskUserList)) {
            throw new BizException("您已完成此任务，无需再次完成");
        }

        // 保存用户完成任务记录
        PointsTaskUser pointsTaskUser = new PointsTaskUser();
        pointsTaskUser.setTaskId(taskId);
        pointsTaskUser.setUseId(userId);
        pointsTaskUser.setReward(pointsTask.getReward());
        pointsTaskUser.setType(pointsTask.getType());
        iPointsTaskUserService.save(pointsTaskUser);

        // 添加用户积分
        userDao.incrPoints(userId, pointsTask.getReward());

        // 记录积分详情
        iUserPointsDetailService.saveTaskPoints(userId, pointsTask.getReward(), pointsTask.getName());
    }
}
