package com.sqx.travel.deposit.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.travel.deposit.domain.bo.DepositTransactionPageBo;
import com.sqx.travel.deposit.domain.entity.DepositTransaction;
import com.sqx.travel.deposit.domain.vo.DepositTransactionVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 保证金交易明细 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-19 10:37:52
 */
public interface DepositTransactionMapper extends BaseMapper<DepositTransaction> {

    IPage<DepositTransactionVo> pageInfo(Page<DepositTransaction> initPage, @Param("param") DepositTransactionPageBo depositTransactionPageBo);
}
