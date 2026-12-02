package com.sqx.travel.points.user.db.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.travel.points.user.db.mapper.PointsTaskUserMapper;
import com.sqx.travel.points.user.db.service.IPointsTaskUserService;
import com.sqx.travel.points.user.domain.bo.PointsTaskUserPageBo;
import com.sqx.travel.points.user.domain.entity.PointsTaskUser;
import com.sqx.travel.points.user.domain.vo.PointsTaskUserVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 用户完成积分任务记录 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:11:01
 */
@Service
public class IPointsTaskUserServiceImpl extends ServiceImpl<PointsTaskUserMapper, PointsTaskUser> implements IPointsTaskUserService {

    @Resource
    private PointsTaskUserMapper pointsTaskUserMapper;

    @Override
    public List<PointsTaskUser> listCompletedTask(Long userId, Long taskId, Integer type) {
        QueryWrapper<PointsTaskUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(taskId), PointsTaskUser::getTaskId, taskId)
                .eq(PointsTaskUser::getUseId, userId)
                .eq(PointsTaskUser::getType, type);

        if (1 == type) {
            LocalDateTime startTime = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
            LocalDateTime endTime = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);

            queryWrapper.lambda().between(PointsTaskUser::getCreateTime, startTime, endTime);
        }

        return this.list(queryWrapper);
    }

    @Override
    public IPage<PointsTaskUserVo> pageInfo(Page<PointsTaskUser> initPage, PointsTaskUserPageBo pointsTaskUserPageBo) {
        return pointsTaskUserMapper.pageInfo(initPage, pointsTaskUserPageBo);
    }
}
