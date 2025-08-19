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
import org.dromara.iot.domain.bo.ArtifactsVersionsBo;
import org.dromara.iot.domain.vo.ArtifactsVersionsVo;
import org.dromara.iot.domain.ArtifactsVersions;
import org.dromara.iot.mapper.ArtifactsVersionsMapper;
import org.dromara.iot.service.IArtifactsVersionsService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 软件软件版本Service业务层处理
 *
 * @author Polaris
 * @date 2025-08-19
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ArtifactsVersionsServiceImpl implements IArtifactsVersionsService {

    private final ArtifactsVersionsMapper baseMapper;

    /**
     * 查询软件软件版本
     *
     * @param id 主键
     * @return 软件软件版本
     */
    @Override
    public ArtifactsVersionsVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询软件软件版本列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 软件软件版本分页列表
     */
    @Override
    public TableDataInfo<ArtifactsVersionsVo> queryPageList(ArtifactsVersionsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ArtifactsVersions> lqw = buildQueryWrapper(bo);
        Page<ArtifactsVersionsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的软件软件版本列表
     *
     * @param bo 查询条件
     * @return 软件软件版本列表
     */
    @Override
    public List<ArtifactsVersionsVo> queryList(ArtifactsVersionsBo bo) {
        LambdaQueryWrapper<ArtifactsVersions> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ArtifactsVersions> buildQueryWrapper(ArtifactsVersionsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ArtifactsVersions> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ArtifactsVersions::getId);
        lqw.eq(bo.getProductId() != null, ArtifactsVersions::getProductId, bo.getProductId());
        lqw.eq(StringUtils.isNotBlank(bo.getVersionNumber()), ArtifactsVersions::getVersionNumber, bo.getVersionNumber());
        lqw.eq(bo.getReleaseDate() != null, ArtifactsVersions::getReleaseDate, bo.getReleaseDate());
        lqw.eq(StringUtils.isNotBlank(bo.getChangelog()), ArtifactsVersions::getChangelog, bo.getChangelog());
        lqw.eq(StringUtils.isNotBlank(bo.getDownloadUrl()), ArtifactsVersions::getDownloadUrl, bo.getDownloadUrl());
        lqw.eq(bo.getFileSize() != null, ArtifactsVersions::getFileSize, bo.getFileSize());
        lqw.eq(StringUtils.isNotBlank(bo.getMd5Checksum()), ArtifactsVersions::getMd5Checksum, bo.getMd5Checksum());
        lqw.eq(StringUtils.isNotBlank(bo.getSha256Checksum()), ArtifactsVersions::getSha256Checksum, bo.getSha256Checksum());
        lqw.eq(StringUtils.isNotBlank(bo.getOsCompatibility()), ArtifactsVersions::getOsCompatibility, bo.getOsCompatibility());
        lqw.eq(StringUtils.isNotBlank(bo.getHardwareRequirements()), ArtifactsVersions::getHardwareRequirements, bo.getHardwareRequirements());
        lqw.eq(StringUtils.isNotBlank(bo.getVersionType()), ArtifactsVersions::getVersionType, bo.getVersionType());
        lqw.eq(bo.getIsLatest() != null, ArtifactsVersions::getIsLatest, bo.getIsLatest());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), ArtifactsVersions::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增软件软件版本
     *
     * @param bo 软件软件版本
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ArtifactsVersionsBo bo) {
        ArtifactsVersions add = MapstructUtils.convert(bo, ArtifactsVersions.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改软件软件版本
     *
     * @param bo 软件软件版本
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ArtifactsVersionsBo bo) {
        ArtifactsVersions update = MapstructUtils.convert(bo, ArtifactsVersions.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ArtifactsVersions entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除软件软件版本信息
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
