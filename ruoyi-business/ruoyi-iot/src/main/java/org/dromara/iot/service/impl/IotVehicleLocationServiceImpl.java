package org.dromara.iot.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.iot.domain.IotBrokerMsg;
import org.dromara.iot.domain.bo.LocationHistoryBo;
import org.springframework.stereotype.Service;
import org.dromara.iot.domain.bo.IotVehicleLocationBo;
import org.dromara.iot.domain.vo.IotVehicleLocationVo;
import org.dromara.iot.domain.IotVehicleLocation;
import org.dromara.iot.mapper.IotVehicleLocationMapper;
import org.dromara.iot.service.IIotVehicleLocationService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 历史轨迹Service业务层处理
 *
 * @author Polaris
 * @date 2025-08-06
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class IotVehicleLocationServiceImpl implements IIotVehicleLocationService {

    private final IotVehicleLocationMapper baseMapper;

    /**
     * 查询历史轨迹
     *
     * @param locationId 主键
     * @return 历史轨迹
     */
    @Override
    public IotVehicleLocationVo queryById(Long locationId){
        return baseMapper.selectVoById(locationId);
    }

    /**
     * 分页查询历史轨迹列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 历史轨迹分页列表
     */
    @Override
    public TableDataInfo<IotVehicleLocationVo> queryPageList(IotVehicleLocationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IotVehicleLocation> lqw = buildQueryWrapper(bo);
        Page<IotVehicleLocationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的历史轨迹列表
     *
     * @param bo 查询条件
     * @return 历史轨迹列表
     */
    @Override
    public List<IotVehicleLocationVo> queryList(IotVehicleLocationBo bo) {
        LambdaQueryWrapper<IotVehicleLocation> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IotVehicleLocation> buildQueryWrapper(IotVehicleLocationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IotVehicleLocation> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(IotVehicleLocation::getLocationId);
        lqw.eq(bo.getVehicleId() != null, IotVehicleLocation::getVehicleId, bo.getVehicleId());
        lqw.eq(bo.getLng() != null, IotVehicleLocation::getLng, bo.getLng());
        lqw.eq(bo.getLat() != null, IotVehicleLocation::getLat, bo.getLat());
        lqw.eq(bo.getAlt() != null, IotVehicleLocation::getAlt, bo.getAlt());
        lqw.eq(bo.getSpeed() != null, IotVehicleLocation::getSpeed, bo.getSpeed());
        lqw.eq(bo.getDirection() != null, IotVehicleLocation::getDirection, bo.getDirection());
        lqw.eq(bo.getRecordTime() != null, IotVehicleLocation::getRecordTime, bo.getRecordTime());
        return lqw;
    }

    /**
     * 新增历史轨迹
     *
     * @param bo 历史轨迹
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IotVehicleLocationBo bo) {
        IotVehicleLocation add = MapstructUtils.convert(bo, IotVehicleLocation.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setLocationId(add.getLocationId());
        }
        return flag;
    }

    /**
     * 批量插入
     *
     * @param locationBos
     * @return
     */
    @Override
    public Boolean insertBatchByBoList(List<IotVehicleLocationBo> locationBos) {

        List<IotVehicleLocation> locations = MapstructUtils.convert(locationBos, IotVehicleLocation.class);
        boolean flag = baseMapper.insertBatch(locations);
        return flag;
    }

    /**
     * 修改历史轨迹
     *
     * @param bo 历史轨迹
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IotVehicleLocationBo bo) {
        IotVehicleLocation update = MapstructUtils.convert(bo, IotVehicleLocation.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IotVehicleLocation entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除历史轨迹信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 查询时间片内的轨迹点总数
     *
     * @param bo
     * @return
     */
    @Override
    public Long selectLocationCount(LocationHistoryBo bo) {
        LambdaQueryWrapper<IotVehicleLocation> lqw = buildSegmentQueryWrapper(bo);
        return baseMapper.selectCount(lqw);
    }

    /**
     * @param bo
     * @return
     */
    @Override
    public List<IotVehicleLocationVo> selectLocationList(LocationHistoryBo bo) {
        LambdaQueryWrapper<IotVehicleLocation> lqw = buildSegmentQueryWrapper(bo);
        lqw.select(IotVehicleLocation::getVehicleId, IotVehicleLocation::getLat,
            IotVehicleLocation::getLng, IotVehicleLocation::getDirection, IotVehicleLocation::getSpeed, IotVehicleLocation::getRecordTime
        );
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(bo.getSegmentPage());
        pageQuery.setPageSize(bo.getSegmentSize());
        List<IotVehicleLocationVo> locationVos = baseMapper.selectVoPage(pageQuery.build(), lqw).getRecords();

        return locationVos;
    }
    private LambdaQueryWrapper<IotVehicleLocation> buildSegmentQueryWrapper(LocationHistoryBo bo) {
        LambdaQueryWrapper<IotVehicleLocation> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getMmsi() != null, IotVehicleLocation::getVehicleId, bo.getMmsi());
        lqw.ge(bo.getStartTime() != null, IotVehicleLocation::getRecordTime, bo.getStartTime().getTime());
        lqw.le(bo.getEndTime() != null, IotVehicleLocation::getRecordTime, bo.getEndTime().getTime());
        return lqw;
    }

}
