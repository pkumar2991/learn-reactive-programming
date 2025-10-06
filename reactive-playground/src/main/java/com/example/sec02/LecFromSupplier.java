package com.example.sec02;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.common.Util;

import reactor.core.publisher.Mono;

public class LecFromSupplier {

    private static final Logger log = LoggerFactory.getLogger(LecFromSupplier.class);

    public static void main(String[] args) {
        var list = List.of(1,2,3,4,5);
        Mono.just(sum(list));
        Mono.fromSupplier(() -> sum(list))
        .subscribe(Util.subscriber("Sum Subscriber"));
        
    }

    private static Integer sum(List<Integer> list) {
        log.info("Calculating sum...");
        return list.stream().reduce(0, Integer::sum);
    }   

}
