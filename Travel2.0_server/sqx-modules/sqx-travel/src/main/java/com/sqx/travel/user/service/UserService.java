package com.sqx.travel.user.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.domain.travel.ApplysBo;
import com.sqx.travel.user.domain.bo.*;
import com.sqx.domain.repository.domain.travel.ApplyInfoVo;
import com.sqx.travel.user.domain.vo.HomePageVO;
import com.sqx.travel.user.domain.vo.IndexDataVO;
import com.sqx.travel.user.domain.vo.UserVO;

/**
 * @author chengming
 * @since 2025/4/24
 */
public interface UserService {
    Result<UserVO> info(Long userId, Long targetUserId);

    Result<Void> forgetPassword(ForgetPasswordBO forgetPasswordBO);

    Page<UserEntity> list(ListUserBO listUserBO);

    void update(UpdateUserBO updateUserBO);

    Result<UserEntity> getUserInfoByPhone(String phone);

    Result<UserEntity> findUser(String param);

    IndexDataVO indexData(Long userId);

    IPage<ApplyInfoVo> applys(ApplysBo applysBo);

    HomePageVO homepage(Long userId);

    void delete(DeleteUserBO deleteUserBO);

    void updatePublishNum(UpdatePublishNumBo updatePublishNumBo);

    void refundDeposit(RefundDepositBo refundDepositBo);

    void updateVip(UpdateVipBo updateVipBo);
}
