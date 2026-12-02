package com.sqx.domain.repository.mapper.sys;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.domain.repository.domain.travel.CashOutVo;
import com.sqx.domain.repository.entity.sys.CashOut;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
* @author Administrator
* @description 针对表【cash_out】的数据库操作Mapper
* @createDate 2024-08-09 09:17:48
* @Entity com.sqx.domain.repository.entity.sys.CashOut
*/
public interface CashOutMapper extends BaseMapper<CashOut> {

    IPage<CashOutVo> cashOutList(Page<CashOut> initPage,
                                 @Param("userName") String userName,
                                 @Param("phone") String phone,
                                 @Param("state") Integer state,
                                 @Param("userId") Long userId,
                                 @Param("startTime") String startTime,
                                 @Param("endTime") String endTime,
                                 @Param("classify") Integer classify
    );
}




