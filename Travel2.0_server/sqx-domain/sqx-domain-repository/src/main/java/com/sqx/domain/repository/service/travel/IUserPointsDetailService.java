package com.sqx.domain.repository.service.travel;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.domain.repository.entity.travel.UserPointsDetail;

/**
 * <p>
 * 积分明细 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-17 17:46:26
 */
public interface IUserPointsDetailService extends IService<UserPointsDetail> {

    /**
     * 保存签到获得的积分明细
     * @param userId 用户名
     * @param points 积分
     */
    void saveSignInPoints(Long userId, Integer points);

    /**
     * 保存报名扣除的积分明细
     * @param userId 用户名
     * @param points 积分
     * @param title 报名的团游标题
     */
    void saveOrderPoints(Long userId, Integer points, String title);


    /**
     * 保存完成任务获得的积分明细
     * @param userId 用户名
     * @param points 积分
     * @param title 任务标题
     */
    void saveTaskPoints(Long userId, Integer points, String title);


    void cancelOrderPoints(Long userId, Integer points);
}
