package com.sqx.travel.points.user.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.points.user.domain.bo.PointsTaskUserInfoBo;
import com.sqx.travel.points.user.domain.bo.PointsTaskUserPageBo;
import com.sqx.travel.points.user.domain.bo.PointsTaskUserSaveBo;
import com.sqx.travel.points.user.domain.bo.PointsTaskUserUpdateBo;
import com.sqx.travel.points.user.domain.vo.PointsTaskUserVo;

/**
 * 用户完成积分任务记录 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:11:01
 */
public interface PointsTaskUserService {

    void saveInfo(PointsTaskUserSaveBo pointsTaskUserSaveBo);

    IPage<PointsTaskUserVo> pageInfo(PointsTaskUserPageBo pointsTaskUserPageBo);

    PointsTaskUserVo info(PointsTaskUserInfoBo pointsTaskUserInfoBo);

    void updateInfo(PointsTaskUserUpdateBo pointsTaskUserUpdateBo);

    void delete(PointsTaskUserInfoBo pointsTaskUserInfoBo);
}
