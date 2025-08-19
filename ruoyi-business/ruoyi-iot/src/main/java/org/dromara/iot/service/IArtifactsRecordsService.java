package org.dromara.iot.service;

import org.dromara.iot.domain.ArtifactsRecords;
import org.dromara.iot.domain.vo.ArtifactsRecordsVo;
import org.dromara.iot.domain.bo.ArtifactsRecordsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 下载记录Service接口
 *
 * @author Polaris
 * @date 2025-08-19
 */
public interface IArtifactsRecordsService {

    /**
     * 查询下载记录
     *
     * @param id 主键
     * @return 下载记录
     */
    ArtifactsRecordsVo queryById(Long id);

    /**
     * 分页查询下载记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 下载记录分页列表
     */
    TableDataInfo<ArtifactsRecordsVo> queryPageList(ArtifactsRecordsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的下载记录列表
     *
     * @param bo 查询条件
     * @return 下载记录列表
     */
    List<ArtifactsRecordsVo> queryList(ArtifactsRecordsBo bo);

    /**
     * 新增下载记录
     *
     * @param bo 下载记录
     * @return 是否新增成功
     */
    Boolean insertByBo(ArtifactsRecordsBo bo);

    /**
     * 修改下载记录
     *
     * @param bo 下载记录
     * @return 是否修改成功
     */
    Boolean updateByBo(ArtifactsRecordsBo bo);

    /**
     * 校验并批量删除下载记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
