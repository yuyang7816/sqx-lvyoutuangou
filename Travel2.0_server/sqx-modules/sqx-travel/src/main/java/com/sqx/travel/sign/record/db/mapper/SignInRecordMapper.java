package com.sqx.travel.sign.record.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.travel.sign.record.domain.bo.SignInRecordPageBo;
import com.sqx.travel.sign.record.domain.entity.SignInRecord;
import com.sqx.travel.sign.record.domain.vo.SignInRecordVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 签到记录 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:57:09
 */
public interface SignInRecordMapper extends BaseMapper<SignInRecord> {

    IPage<SignInRecordVo> pageInfo(Page<SignInRecord> initPage, @Param("param") SignInRecordPageBo signInRecordPageBo);
}
