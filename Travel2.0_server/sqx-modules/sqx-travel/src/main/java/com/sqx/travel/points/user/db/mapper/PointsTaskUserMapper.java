package com.sqx.travel.points.user.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.travel.points.user.domain.bo.PointsTaskUserPageBo;
import com.sqx.travel.points.user.domain.entity.PointsTaskUser;
import com.sqx.travel.points.user.domain.vo.PointsTaskUserVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 用户完成积分任务记录 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:11:01
 */
public interface PointsTaskUserMapper extends BaseMapper<PointsTaskUser> {

    IPage<PointsTaskUserVo> pageInfo(Page<PointsTaskUser> initPage, @Param("param") PointsTaskUserPageBo pointsTaskUserPageBo);
}
