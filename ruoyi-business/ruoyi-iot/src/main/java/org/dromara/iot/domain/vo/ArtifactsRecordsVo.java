package org.dromara.iot.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.iot.domain.ArtifactsRecords;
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
 * 下载记录视图对象 artifacts_records
 *
 * @author Polaris
 * @date 2025-08-19
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ArtifactsRecords.class)
public class ArtifactsRecordsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @ExcelProperty(value = "ID")
    private Long id;

    /**
     * 下载的版本ID
     */
    @ExcelProperty(value = "下载的版本ID")
    private Long versionId;

    /**
     * 下载IP地址
     */
    @ExcelProperty(value = "下载IP地址")
    private String ipAddress;

    /**
     * 用户代理信息
     */
    @ExcelProperty(value = "用户代理信息")
    private String userAgent;

    /**
     * 下载时间
     */
    @ExcelProperty(value = "下载时间")
    private Date downloadTime;


}
