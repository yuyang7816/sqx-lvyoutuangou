package com.sqx.travel.sign.config.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.sign.config.domain.bo.SignInConfigInfoBo;
import com.sqx.travel.sign.config.domain.bo.SignInConfigPageBo;
import com.sqx.travel.sign.config.domain.bo.SignInConfigSaveBo;
import com.sqx.travel.sign.config.domain.bo.SignInConfigUpdateBo;
import com.sqx.travel.sign.config.domain.vo.SignInConfigVo;

import java.util.List;

/**
 * 签到配置 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:55:57
 */
public interface SignInConfigService {

    void saveInfo(SignInConfigSaveBo signInConfigSaveBo);

    IPage<SignInConfigVo> pageInfo(SignInConfigPageBo signInConfigPageBo);

    SignInConfigVo info(SignInConfigInfoBo signInConfigInfoBo);

    void updateInfo(SignInConfigUpdateBo signInConfigUpdateBo);

    void delete(SignInConfigInfoBo signInConfigInfoBo);

    List<SignInConfigVo> listInfo();

}
