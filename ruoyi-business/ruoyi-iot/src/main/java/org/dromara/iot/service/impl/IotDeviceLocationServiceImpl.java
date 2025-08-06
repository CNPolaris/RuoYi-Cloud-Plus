package org.dromara.iot.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.iot.mapper.IotDeviceLocationMapper;
import org.dromara.iot.service.IIotDeviceLocationService;
import org.dromara.iot.domain.vo.IotDeviceLocationVo;
import org.dromara.iot.domain.bo.IotDeviceLocationBo;
import org.dromara.iot.domain.IotDeviceLocation;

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
public class IotDeviceLocationServiceImpl implements IIotDeviceLocationService {

    private final IotDeviceLocationMapper baseMapper;

    /**
     * 查询历史轨迹
     *
     * @param locationId 主键
     * @return 历史轨迹
     */
    @Override
    public IotDeviceLocationVo queryById(Long locationId){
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
    public TableDataInfo<IotDeviceLocationVo> queryPageList(IotDeviceLocationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IotDeviceLocation> lqw = buildQueryWrapper(bo);
        Page<IotDeviceLocationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的历史轨迹列表
     *
     * @param bo 查询条件
     * @return 历史轨迹列表
     */
    @Override
    public List<IotDeviceLocationVo> queryList(IotDeviceLocationBo bo) {
        LambdaQueryWrapper<IotDeviceLocation> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IotDeviceLocation> buildQueryWrapper(IotDeviceLocationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IotDeviceLocation> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(IotDeviceLocation::getLocationId);
        lqw.eq(bo.getDeviceId() != null, IotDeviceLocation::getDeviceId, bo.getDeviceId());
        lqw.eq(bo.getLng() != null, IotDeviceLocation::getLng, bo.getLng());
        lqw.eq(bo.getLat() != null, IotDeviceLocation::getLat, bo.getLat());
        lqw.eq(bo.getAlt() != null, IotDeviceLocation::getAlt, bo.getAlt());
        lqw.eq(bo.getSpeed() != null, IotDeviceLocation::getSpeed, bo.getSpeed());
        lqw.eq(bo.getDirection() != null, IotDeviceLocation::getDirection, bo.getDirection());
        lqw.eq(bo.getRecordTime() != null, IotDeviceLocation::getRecordTime, bo.getRecordTime());
        return lqw;
    }

    /**
     * 新增历史轨迹
     *
     * @param bo 历史轨迹
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IotDeviceLocationBo bo) {
        IotDeviceLocation add = MapstructUtils.convert(bo, IotDeviceLocation.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setLocationId(add.getLocationId());
        }
        return flag;
    }

    /**
     * 修改历史轨迹
     *
     * @param bo 历史轨迹
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IotDeviceLocationBo bo) {
        IotDeviceLocation update = MapstructUtils.convert(bo, IotDeviceLocation.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IotDeviceLocation entity){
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
}
