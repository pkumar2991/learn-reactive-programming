package com.example.sec02;

import org.slf4j.Logger;

import com.example.common.Util;
import com.example.sec02.client.ExternalServiceClient;

public class Lec11NonBlocking10 {

    private static final Logger log = org.slf4j.LoggerFactory.getLogger(Lec11NonBlocking10.class);
    public static void main(String[] args) {
        var client = new ExternalServiceClient();
        log.info("Staring call");

        for (int i = 1; i <= 100; i++) {
            int finalI = i;
            client.getProductName(finalI)
                    .subscribe(Util.subscriber("client " + finalI));
        }

        Util.sleepSeconds(2);
    }
}
