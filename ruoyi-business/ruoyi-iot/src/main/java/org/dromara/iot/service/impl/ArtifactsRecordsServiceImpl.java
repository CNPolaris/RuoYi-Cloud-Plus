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
import org.dromara.iot.domain.bo.ArtifactsRecordsBo;
import org.dromara.iot.domain.vo.ArtifactsRecordsVo;
import org.dromara.iot.domain.ArtifactsRecords;
import org.dromara.iot.mapper.ArtifactsRecordsMapper;
import org.dromara.iot.service.IArtifactsRecordsService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 下载记录Service业务层处理
 *
 * @author Polaris
 * @date 2025-08-19
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ArtifactsRecordsServiceImpl implements IArtifactsRecordsService {

    private final ArtifactsRecordsMapper baseMapper;

    /**
     * 查询下载记录
     *
     * @param id 主键
     * @return 下载记录
     */
    @Override
    public ArtifactsRecordsVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询下载记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 下载记录分页列表
     */
    @Override
    public TableDataInfo<ArtifactsRecordsVo> queryPageList(ArtifactsRecordsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ArtifactsRecords> lqw = buildQueryWrapper(bo);
        Page<ArtifactsRecordsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的下载记录列表
     *
     * @param bo 查询条件
     * @return 下载记录列表
     */
    @Override
    public List<ArtifactsRecordsVo> queryList(ArtifactsRecordsBo bo) {
        LambdaQueryWrapper<ArtifactsRecords> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ArtifactsRecords> buildQueryWrapper(ArtifactsRecordsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ArtifactsRecords> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ArtifactsRecords::getId);
        lqw.eq(bo.getVersionId() != null, ArtifactsRecords::getVersionId, bo.getVersionId());
        lqw.eq(StringUtils.isNotBlank(bo.getIpAddress()), ArtifactsRecords::getIpAddress, bo.getIpAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getUserAgent()), ArtifactsRecords::getUserAgent, bo.getUserAgent());
        lqw.eq(bo.getDownloadTime() != null, ArtifactsRecords::getDownloadTime, bo.getDownloadTime());
        return lqw;
    }

    /**
     * 新增下载记录
     *
     * @param bo 下载记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ArtifactsRecordsBo bo) {
        ArtifactsRecords add = MapstructUtils.convert(bo, ArtifactsRecords.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改下载记录
     *
     * @param bo 下载记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ArtifactsRecordsBo bo) {
        ArtifactsRecords update = MapstructUtils.convert(bo, ArtifactsRecords.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ArtifactsRecords entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除下载记录信息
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
