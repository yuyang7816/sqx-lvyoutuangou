package com.sqx.travel.points.task.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.points.task.domain.bo.PointsTaskInfoBo;
import com.sqx.travel.points.task.domain.bo.PointsTaskPageBo;
import com.sqx.travel.points.task.domain.bo.PointsTaskSaveBo;
import com.sqx.travel.points.task.domain.bo.PointsTaskUpdateBo;
import com.sqx.travel.points.task.domain.vo.PointsTaskVo;

import java.util.List;

/**
 * 积分任务 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:10:36
 */
public interface PointsTaskService {

    void saveInfo(PointsTaskSaveBo pointsTaskSaveBo);

    IPage<PointsTaskVo> pageInfo(PointsTaskPageBo pointsTaskPageBo);

    PointsTaskVo info(PointsTaskInfoBo pointsTaskInfoBo);

    void updateInfo(PointsTaskUpdateBo pointsTaskUpdateBo);

    void delete(PointsTaskInfoBo pointsTaskInfoBo);

    List<PointsTaskVo> userTaskList(Long userId);

    void completedTask(Long userId, Long taskId);
}
