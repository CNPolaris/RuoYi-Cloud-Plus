package org.dromara.iot.domain.bo;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 航行轨迹查询Bo
 */
@Data
@NoArgsConstructor
public class LocationHistoryBo {
    private Long mmsi;
    private Date startTime;
    private Date endTime;
    private Integer segmentPage;
    private Integer segmentSize;
}
