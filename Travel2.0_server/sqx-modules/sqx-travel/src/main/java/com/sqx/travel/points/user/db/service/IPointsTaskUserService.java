package com.sqx.travel.points.user.db.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.travel.points.user.domain.bo.PointsTaskUserPageBo;
import com.sqx.travel.points.user.domain.entity.PointsTaskUser;
import com.sqx.travel.points.user.domain.vo.PointsTaskUserVo;

import java.util.List;

/**
 * <p>
 * 用户完成积分任务记录 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:11:01
 */
public interface IPointsTaskUserService extends IService<PointsTaskUser> {

    List<PointsTaskUser> listCompletedTask(Long userId, Long taskId, Integer type);

    IPage<PointsTaskUserVo> pageInfo(Page<PointsTaskUser> initPage, PointsTaskUserPageBo pointsTaskUserPageBo);
}
