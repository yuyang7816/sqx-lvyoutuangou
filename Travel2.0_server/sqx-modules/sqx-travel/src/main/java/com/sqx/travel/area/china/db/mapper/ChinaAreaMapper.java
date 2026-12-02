package com.sqx.travel.area.china.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.travel.area.china.domain.bo.ChinaAreaCityBo;
import com.sqx.travel.area.china.domain.entity.ChinaArea;
import com.sqx.travel.area.china.domain.vo.ChinaAreaVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 中国行政地区表 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-25 10:31:16
 */
public interface ChinaAreaMapper extends BaseMapper<ChinaArea> {

    List<ChinaAreaVo> city(@Param("param") ChinaAreaCityBo chinaAreaCityBo);
}
