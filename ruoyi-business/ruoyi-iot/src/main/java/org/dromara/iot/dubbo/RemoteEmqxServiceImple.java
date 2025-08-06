package org.dromara.iot.dubbo;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.dromara.iot.api.RemoteEmqxService;
import org.springframework.beans.factory.annotation.Value;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Credentials;
import okhttp3.Response;
import org.springframework.stereotype.Service;

import java.io.IOException;


@Slf4j
@RequiredArgsConstructor
@Service
@DubboService
public class RemoteEmqxServiceImple implements RemoteEmqxService {

    @Value("${emqx.host}")
    private String emqxHost;

    @Value("${emqx.port}")
    private Integer emqxPort;

    @Value("${emqx.api-key}")
    private String emqxApiKey;

    @Value("emqx.secret-key")
    private String emqxSecretKey;


    /**
     * 调用API踢出客户端连接
     *
     * @param clientId
     * @return
     */
    @Override
    public Boolean denyClientApi(String clientId) {
        try {
            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                .url("http://{host}:{port}/api/v5/clients/{clientid}".replace("{host}", emqxHost).replace("{port}", emqxPort.toString()).replace("{clientid}", clientId))
                .header("Content-Type", "application/json")
                .header("Authorization", Credentials.basic(emqxApiKey, emqxSecretKey))
                .delete()
                .build();
            Response response = client.newCall(request).execute();
            if (response.isSuccessful()) {
                return true;
            }
            return false;
        } catch (IOException e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
}
