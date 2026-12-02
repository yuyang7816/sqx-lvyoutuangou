package com.sqx.travel.points.user.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.travel.points.user.db.service.IPointsTaskUserService;
import com.sqx.travel.points.user.domain.bo.PointsTaskUserInfoBo;
import com.sqx.travel.points.user.domain.bo.PointsTaskUserPageBo;
import com.sqx.travel.points.user.domain.bo.PointsTaskUserSaveBo;
import com.sqx.travel.points.user.domain.bo.PointsTaskUserUpdateBo;
import com.sqx.travel.points.user.domain.entity.PointsTaskUser;
import com.sqx.travel.points.user.domain.vo.PointsTaskUserVo;
import com.sqx.travel.points.user.service.PointsTaskUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * 用户完成积分任务记录 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:11:01
 */
@Service
public class PointsTaskUserServiceImpl implements PointsTaskUserService {

    @Resource
    private IPointsTaskUserService iPointsTaskUserService;

    @Override
    public void saveInfo(PointsTaskUserSaveBo pointsTaskUserSaveBo) {
        PointsTaskUser pointsTaskUser = new PointsTaskUser();
        BeanUtils.copyProperties(pointsTaskUserSaveBo, pointsTaskUser);

        iPointsTaskUserService.save(pointsTaskUser);
    }

    @Override
    public IPage<PointsTaskUserVo> pageInfo(PointsTaskUserPageBo pointsTaskUserPageBo) {
        Page<PointsTaskUser> initPage = PageUtil.initPage(pointsTaskUserPageBo.getPage(), pointsTaskUserPageBo.getLimit());

        IPage<PointsTaskUserVo> voIPage = iPointsTaskUserService.pageInfo(initPage, pointsTaskUserPageBo);
        return voIPage;
    }

    @Override
    public PointsTaskUserVo info(PointsTaskUserInfoBo pointsTaskUserInfoBo) {
        PointsTaskUser pointsTaskUser = iPointsTaskUserService.getById(pointsTaskUserInfoBo.getId());
        if (Objects.isNull(pointsTaskUser)) {
            throw new BizException("信息不存在");
        }

        PointsTaskUserVo vo = new PointsTaskUserVo();
        BeanUtils.copyProperties(pointsTaskUser, vo);
        return vo;
    }

    @Override
    public void updateInfo(PointsTaskUserUpdateBo pointsTaskUserUpdateBo) {
        PointsTaskUser pointsTaskUser = new PointsTaskUser();
        BeanUtils.copyProperties(pointsTaskUserUpdateBo, pointsTaskUser);

        iPointsTaskUserService.updateById(pointsTaskUser);
    }

    @Override
    public void delete(PointsTaskUserInfoBo pointsTaskUserInfoBo) {
        iPointsTaskUserService.removeById(pointsTaskUserInfoBo.getId());
    }
}
