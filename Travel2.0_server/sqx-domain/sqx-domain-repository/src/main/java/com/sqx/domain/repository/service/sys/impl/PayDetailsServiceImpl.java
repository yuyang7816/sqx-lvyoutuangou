package com.sqx.domain.repository.service.sys.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.entity.sys.PayDetails;
import com.sqx.domain.repository.service.sys.PayDetailsService;
import com.sqx.domain.repository.mapper.sys.PayDetailsMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【pay_details】的数据库操作Service实现
* @createDate 2024-08-09 09:22:33
*/
@Slf4j
@Service
public class PayDetailsServiceImpl extends ServiceImpl<PayDetailsMapper, PayDetails>
    implements PayDetailsService{

    public PayDetails getByOrderNo(String orderNo) {
        log.info("orderNo:{}", orderNo);
        return this.getOne(new LambdaQueryWrapper<PayDetails>()
                .eq(PayDetails::getOrderNo, orderNo)
        );
    }
}




