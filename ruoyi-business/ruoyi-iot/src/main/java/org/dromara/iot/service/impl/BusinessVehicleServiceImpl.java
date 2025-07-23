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
import org.springframework.stereotype.Service;
import org.dromara.iot.domain.bo.BusinessVehicleBo;
import org.dromara.iot.domain.vo.BusinessVehicleVo;
import org.dromara.iot.domain.BusinessVehicle;
import org.dromara.iot.mapper.BusinessVehicleMapper;
import org.dromara.iot.service.IBusinessVehicleService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 载具管理Service业务层处理
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BusinessVehicleServiceImpl implements IBusinessVehicleService {

    private final BusinessVehicleMapper baseMapper;

    /**
     * 查询载具管理
     *
     * @param id 主键
     * @return 载具管理
     */
    @Override
    public BusinessVehicleVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询载具管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 载具管理分页列表
     */
    @Override
    public TableDataInfo<BusinessVehicleVo> queryPageList(BusinessVehicleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BusinessVehicle> lqw = buildQueryWrapper(bo);
        Page<BusinessVehicleVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的载具管理列表
     *
     * @param bo 查询条件
     * @return 载具管理列表
     */
    @Override
    public List<BusinessVehicleVo> queryList(BusinessVehicleBo bo) {
        LambdaQueryWrapper<BusinessVehicle> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BusinessVehicle> buildQueryWrapper(BusinessVehicleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BusinessVehicle> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BusinessVehicle::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getVin()), BusinessVehicle::getVin, bo.getVin());
        lqw.eq(bo.getModelId() != null, BusinessVehicle::getModelId, bo.getModelId());
        lqw.eq(bo.getProductionTime() != null, BusinessVehicle::getProductionTime, bo.getProductionTime());
        return lqw;
    }

    /**
     * 新增载具管理
     *
     * @param bo 载具管理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BusinessVehicleBo bo) {
        BusinessVehicle add = MapstructUtils.convert(bo, BusinessVehicle.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改载具管理
     *
     * @param bo 载具管理
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BusinessVehicleBo bo) {
        BusinessVehicle update = MapstructUtils.convert(bo, BusinessVehicle.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BusinessVehicle entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除载具管理信息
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
