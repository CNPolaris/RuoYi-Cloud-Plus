package org.dromara.iot.domain.bo;

import org.dromara.iot.domain.ArtifactsVersions;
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
 * 软件软件版本业务对象 artifacts_versions
 *
 * @author Polaris
 * @date 2025-08-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ArtifactsVersions.class, reverseConvertGenerate = false)
public class ArtifactsVersionsBo extends BaseEntity {

    private Long id;
    /**
     * 所属产品ID
     */
    @NotNull(message = "所属产品ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long productId;

    /**
     * 版本号，如1.0.0
     */
    @NotBlank(message = "版本号，如1.0.0不能为空", groups = { AddGroup.class, EditGroup.class })
    private String versionNumber;

    /**
     * 发布日期
     */
    @NotNull(message = "发布日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date releaseDate;

    /**
     * 更新日志
     */
    private String changelog;

    /**
     * 安装包下载链接
     */
    @NotBlank(message = "安装包下载链接不能为空", groups = { AddGroup.class, EditGroup.class })
    private String downloadUrl;

    /**
     * 文件大小，单位字节
     */
    private Long fileSize;

    /**
     * MD5校验和
     */
    private String md5Checksum;

    /**
     * SHA256校验和
     */
    private String sha256Checksum;

    /**
     * 操作系统兼容性(windows_amd64、android、linux_amd64、linux_arm64)
     */
    private String osCompatibility;

    /**
     * 硬件要求
     */
    private String hardwareRequirements;

    /**
     * 版本类型 (alpha,beta,stable)
     */
    private String versionType;

    /**
     * 是否为最新版本
     */
    private Long isLatest;

    /**
     * 版本状态 (released, archived, deleted)
     */
    private String status;


}
