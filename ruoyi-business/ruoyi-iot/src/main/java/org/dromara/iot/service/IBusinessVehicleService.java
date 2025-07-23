package org.dromara.iot.service;

import org.dromara.iot.domain.vo.BusinessVehicleVo;
import org.dromara.iot.domain.bo.BusinessVehicleBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 载具管理Service接口
 *
 * @author Polaris
 * @date 2025-07-23
 */
public interface IBusinessVehicleService {

    /**
     * 查询载具管理
     *
     * @param id 主键
     * @return 载具管理
     */
    BusinessVehicleVo queryById(Long id);

    /**
     * 分页查询载具管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 载具管理分页列表
     */
    TableDataInfo<BusinessVehicleVo> queryPageList(BusinessVehicleBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的载具管理列表
     *
     * @param bo 查询条件
     * @return 载具管理列表
     */
    List<BusinessVehicleVo> queryList(BusinessVehicleBo bo);

    /**
     * 新增载具管理
     *
     * @param bo 载具管理
     * @return 是否新增成功
     */
    Boolean insertByBo(BusinessVehicleBo bo);

    /**
     * 修改载具管理
     *
     * @param bo 载具管理
     * @return 是否修改成功
     */
    Boolean updateByBo(BusinessVehicleBo bo);

    /**
     * 校验并批量删除载具管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
