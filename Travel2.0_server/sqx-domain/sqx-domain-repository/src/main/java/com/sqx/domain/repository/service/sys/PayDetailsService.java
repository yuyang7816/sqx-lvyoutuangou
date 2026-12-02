package com.sqx.domain.repository.service.sys;

import com.sqx.domain.repository.entity.sys.PayDetails;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Administrator
* @description 针对表【pay_details】的数据库操作Service
* @createDate 2024-08-09 09:22:33
*/
public interface PayDetailsService extends IService<PayDetails> {

    PayDetails getByOrderNo(String orderNo);
}
