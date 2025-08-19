package org.dromara.iot.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.iot.domain.ArtifactsVersions;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 软件软件版本视图对象 artifacts_versions
 *
 * @author Polaris
 * @date 2025-08-19
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ArtifactsVersions.class)
public class ArtifactsVersionsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @ExcelProperty(value = "ID")
    private Long id;

    /**
     * 所属产品ID
     */
    @ExcelProperty(value = "所属产品ID")
    private Long productId;

    /**
     * 版本号，如1.0.0
     */
    @ExcelProperty(value = "版本号，如1.0.0")
    private String versionNumber;

    /**
     * 发布日期
     */
    @ExcelProperty(value = "发布日期")
    private Date releaseDate;

    /**
     * 更新日志
     */
    @ExcelProperty(value = "更新日志")
    private String changelog;

    /**
     * 安装包下载链接
     */
    @ExcelProperty(value = "安装包下载链接")
    private String downloadUrl;

    /**
     * 文件大小，单位字节
     */
    @ExcelProperty(value = "文件大小，单位字节")
    private Long fileSize;

    /**
     * MD5校验和
     */
    @ExcelProperty(value = "MD5校验和")
    private String md5Checksum;

    /**
     * SHA256校验和
     */
    @ExcelProperty(value = "SHA256校验和")
    private String sha256Checksum;

    /**
     * 操作系统兼容性(windows_amd64、android、linux_amd64、linux_arm64)
     */
    @ExcelProperty(value = "操作系统兼容性(windows_amd64、android、linux_amd64、linux_arm64)")
    private String osCompatibility;

    /**
     * 硬件要求
     */
    @ExcelProperty(value = "硬件要求")
    private String hardwareRequirements;

    /**
     * 版本类型 (alpha,beta,stable)
     */
    @ExcelProperty(value = "版本类型 (alpha,beta,stable)")
    private String versionType;

    /**
     * 是否为最新版本
     */
    @ExcelProperty(value = "是否为最新版本")
    private Long isLatest;

    /**
     * 版本状态 (released, archived, deleted)
     */
    @ExcelProperty(value = "版本状态 (released, archived, deleted)")
    private String status;


}
