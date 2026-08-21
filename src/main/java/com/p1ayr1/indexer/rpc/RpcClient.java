package com.p1ayr1.indexer.rpc;

import com.p1ayr1.indexer.utils.DataUtil;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class RpcClient {
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private static final String RPC_URL = "https://ethereum-rpc.publicnode.com";

    public String call(String method, Object[] params) throws IOException, InterruptedException {
        RpcRequest body = new RpcRequest("2.0", 1L, method, params);
        System.out.println(DataUtil.parseObjectToString(params));
        String requestBody = DataUtil.parseObjectToString(body);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(RPC_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response =
                httpClient.send(
                        request,
                        HttpResponse.BodyHandlers.ofString()
                );
        return response.body();


    }

    public static class  RpcRequest {
        public  String jsonrpc;
        public Long id;
        public String method;
        public Object[] params;

        public RpcRequest() {
        }

        public RpcRequest(String jsonrpc, Long id, String method, Object[] params) {
            this.jsonrpc = jsonrpc;
            this.method = method;
            this.params = params;
            this.id = id;
        }
    }
}
