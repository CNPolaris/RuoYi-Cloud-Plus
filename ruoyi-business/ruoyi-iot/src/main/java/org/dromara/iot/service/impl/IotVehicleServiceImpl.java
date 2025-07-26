package org.dromara.iot.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.common.core.constant.Constants;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.iot.domain.IotBroker;
import org.dromara.iot.domain.IotVehicle;
import org.dromara.iot.domain.bo.IotVehicleBo;
import org.dromara.iot.mapper.IotBrokerMapper;
import org.dromara.iot.utils.BrokerUtils;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.dromara.iot.domain.vo.IotVehicleVo;
import org.dromara.iot.mapper.IotVehicleMapper;
import org.dromara.iot.service.IIotVehicleService;
import org.dromara.iot.utils.MMSIUtils;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 载具信息Service业务层处理
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class IotVehicleServiceImpl implements IIotVehicleService {

    private final IotVehicleMapper baseMapper;
    private final IotBrokerMapper brokerMapper;

    /**
     * 查询载具信息
     *
     * @param id 主键
     * @return 载具信息
     */
    @Override
    public IotVehicleVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询载具信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 载具信息分页列表
     */
    @Override
    public TableDataInfo<IotVehicleVo> queryPageList(IotVehicleBo bo, PageQuery pageQuery) {
        QueryWrapper<IotVehicleVo> wrapper = Wrappers.query();
        wrapper.eq(StringUtils.isNotBlank(bo.getStatus()), "vehicle.status", bo.getStatus())
            .like(StringUtils.isNotBlank(bo.getMmsi()), "vehicle.mmsi", bo.getMmsi())
            .orderByAsc("vehicle.id");
        Page<IotVehicleVo> result = baseMapper.selectVehicleByQuery(pageQuery.build(), wrapper);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的载具信息列表
     *
     * @param bo 查询条件
     * @return 载具信息列表
     */
    @Override
    public List<IotVehicleVo> queryList(IotVehicleBo bo) {
        LambdaQueryWrapper<IotVehicle> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IotVehicle> buildQueryWrapper(IotVehicleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IotVehicle> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(IotVehicle::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getMmsi()), IotVehicle::getMmsi, bo.getMmsi());
        lqw.eq(bo.getModelId() != null, IotVehicle::getModelId, bo.getModelId());
        lqw.eq(bo.getProductionTime() != null, IotVehicle::getProductionTime, bo.getProductionTime());
        return lqw;
    }

    /**
     * 新增载具信息
     *
     * @param bo 载具信息
     * @return 是否新增成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertByBo(IotVehicleBo bo) {
        for(int i = 0; i < 3; i++){
            try {
                String mmsi = MMSIUtils.generateRandomMMSI();
                IotVehicle add = MapstructUtils.convert(bo, IotVehicle.class);
                add.setMmsi(mmsi);
                validEntityBeforeSave(add);
                boolean flag = baseMapper.insert(add) > 0;
                if (flag) {
                    bo.setId(add.getId());
                    bo.setMmsi(add.getMmsi());
                }
                // 新增broker管理
                insertBroker(bo);
                return flag;
            } catch (DataIntegrityViolationException e) {
                // 忽略唯一约束冲突，重试
                if (i == 3 - 1) {
                    return false;
                }
            }
        }
        return false;
    }

    /**
     * 修改载具信息
     *
     * @param bo 载具信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IotVehicleBo bo) {
        IotVehicle update = MapstructUtils.convert(bo, IotVehicle.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IotVehicle entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除载具信息信息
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
     * 关联增加Broker记录
     * @param bo
     */
    private void insertBroker(IotVehicleBo bo){
        IotBroker broker = new IotBroker();
        broker.setApiKey(BrokerUtils.generateConnectionKey());
        broker.setSecretKey(BrokerUtils.generateConnectionKey());
        broker.setMmsi(bo.getMmsi());
        broker.setStatus(Constants.SUCCESS);
        broker.setValidTimeStart(bo.getValidTimeStart());
        broker.setValidTimeEnd(bo.getValidTimeEnd());
        brokerMapper.insert(broker);
    }
}
