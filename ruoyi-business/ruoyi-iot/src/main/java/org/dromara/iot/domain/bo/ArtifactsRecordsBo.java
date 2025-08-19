package org.dromara.iot.domain.bo;

import org.dromara.iot.domain.ArtifactsRecords;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 下载记录业务对象 artifacts_records
 *
 * @author Polaris
 * @date 2025-08-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ArtifactsRecords.class, reverseConvertGenerate = false)
public class ArtifactsRecordsBo extends BaseEntity {

    private Long id;
    /**
     * 下载的版本ID
     */
    @NotNull(message = "下载的版本ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long versionId;

    /**
     * 下载IP地址
     */
    private String ipAddress;

    /**
     * 用户代理信息
     */
    private String userAgent;

    /**
     * 下载时间
     */
    private Date downloadTime;


}
