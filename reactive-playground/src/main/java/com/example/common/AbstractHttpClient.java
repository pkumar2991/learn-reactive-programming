package com.example.common;

import reactor.netty.http.client.HttpClient;
import reactor.netty.resources.LoopResources;

public abstract class AbstractHttpClient {

    private static final String BASE_URL = "http://localhost:7200";
    protected final HttpClient httpClient;

    public AbstractHttpClient() {
        this.httpClient = HttpClient.create().runOn(LoopResources.create("http-client", 1, true))
                .baseUrl(BASE_URL);
    }

}
