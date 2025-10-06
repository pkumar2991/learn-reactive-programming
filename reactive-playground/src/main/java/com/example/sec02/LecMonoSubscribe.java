package com.example.sec02;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import reactor.core.publisher.Mono;

public class LecMonoSubscribe {

    private static final Logger log = LoggerFactory.getLogger(LecMonoSubscribe.class);
    public static void main(String[] args) {
        
        var mono = Mono.just("Hello");
        mono.subscribe(data -> log.info(data));
    }
}
