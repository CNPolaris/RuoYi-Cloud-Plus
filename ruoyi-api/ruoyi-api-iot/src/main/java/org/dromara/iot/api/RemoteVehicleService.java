package org.dromara.iot.api;

import org.dromara.iot.api.domain.bo.RemoteEventInfoBo;

public interface RemoteVehicleService {

    Boolean updateVehicleOnline(RemoteEventInfoBo bo);

    Boolean updateVehicleOffline(RemoteEventInfoBo bo);
}
