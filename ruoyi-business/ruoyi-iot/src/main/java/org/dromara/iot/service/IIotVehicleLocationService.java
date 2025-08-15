package org.dromara.iot.service;

import org.dromara.iot.domain.IotVehicleLocation;
import org.dromara.iot.domain.bo.LocationHistoryBo;
import org.dromara.iot.domain.vo.IotVehicleLocationVo;
import org.dromara.iot.domain.bo.IotVehicleLocationBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.Date;
import java.util.List;

/**
 * 历史轨迹Service接口
 *
 * @author Polaris
 * @date 2025-08-06
 */
public interface IIotVehicleLocationService {

    /**
     * 查询历史轨迹
     *
     * @param locationId 主键
     * @return 历史轨迹
     */
    IotVehicleLocationVo queryById(Long locationId);

    /**
     * 分页查询历史轨迹列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 历史轨迹分页列表
     */
    TableDataInfo<IotVehicleLocationVo> queryPageList(IotVehicleLocationBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的历史轨迹列表
     *
     * @param bo 查询条件
     * @return 历史轨迹列表
     */
    List<IotVehicleLocationVo> queryList(IotVehicleLocationBo bo);

    /**
     * 新增历史轨迹
     *
     * @param bo 历史轨迹
     * @return 是否新增成功
     */
    Boolean insertByBo(IotVehicleLocationBo bo);

    /**
     * 批量插入
     * @param locationBos
     * @return
     */
    Boolean insertBatchByBoList(List<IotVehicleLocationBo> locationBos);

    /**
     * 修改历史轨迹
     *
     * @param bo 历史轨迹
     * @return 是否修改成功
     */
    Boolean updateByBo(IotVehicleLocationBo bo);

    /**
     * 校验并批量删除历史轨迹信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 查询时间片内的轨迹点总数
     * @param bo
     * @return
     */
    Long selectLocationCount(LocationHistoryBo bo);

    /**
     *
     * @param bo
     * @return
     */
    List<IotVehicleLocationVo> selectLocationList(LocationHistoryBo bo);
}
