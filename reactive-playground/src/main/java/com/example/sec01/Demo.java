package com.example.sec01;

import java.time.Duration;

import com.example.sec01.publisher.PublisherImpl;
import com.example.sec01.subscriber.SubscriberImpl;

public class Demo {

    public static void main(String[] args) throws InterruptedException {
        demo3();
    }
    private static void demo1(){
        var publisher = new PublisherImpl();
        var subscriber = new SubscriberImpl();
        publisher.subscribe(subscriber);
    }

    private static void demo2() throws InterruptedException{
        var publisher = new PublisherImpl();
        var subscriber = new SubscriberImpl();
        publisher.subscribe(subscriber);
        subscriber.getSubscription().request(5);
        Thread.sleep(Duration.ofSeconds(2));
        subscriber.getSubscription().request(5);
        Thread.sleep(Duration.ofSeconds(2));
        subscriber.getSubscription().request(5);
        Thread.sleep(Duration.ofSeconds(2));
        subscriber.getSubscription().request(5);
        Thread.sleep(Duration.ofSeconds(2));
        subscriber.getSubscription().request(5);
        Thread.sleep(Duration.ofSeconds(2));
        subscriber.getSubscription().request(3);
    }

        private static void demo3() throws InterruptedException{
        var publisher = new PublisherImpl();
        var subscriber = new SubscriberImpl();
        publisher.subscribe(subscriber);
        subscriber.getSubscription().request(1);
        Thread.sleep(Duration.ofSeconds(2));
        subscriber.getSubscription().request(100);
        Thread.sleep(Duration.ofSeconds(2));
        subscriber.getSubscription().request(1);
        Thread.sleep(Duration.ofSeconds(2));
        subscriber.getSubscription().cancel();
        subscriber.getSubscription().request(5);
        Thread.sleep(Duration.ofSeconds(2));
        subscriber.getSubscription().request(5);
        Thread.sleep(Duration.ofSeconds(2));
        subscriber.getSubscription().request(3);
    }
}
