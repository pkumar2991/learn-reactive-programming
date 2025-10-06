package com.example.sec01.publisher;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.slf4j.Logger;

import com.github.javafaker.Faker;

public class SubscriptionImpl implements Subscription {

    private static final Logger log = org.slf4j.LoggerFactory.getLogger(SubscriptionImpl.class);
    private final Subscriber<? super String> subscriber;
    private boolean isCancelled;
    private final Faker faker;
    private static final int MAX_EMAILS = 10;
    private int count = 0;

    public SubscriptionImpl(Subscriber<? super String> subscriber) {
        this.subscriber = subscriber;
        this.faker = Faker.instance();
    }

    @Override
    public void cancel() {
        log.info("Subscription cancelled");
        isCancelled = true;
    }

    @Override
    public void request(long requested) {
        if (isCancelled) {
            return;
        }
        if( requested > MAX_EMAILS ) {
            this.subscriber.onError(new IllegalArgumentException("Cannot request more than " + MAX_EMAILS + " items"));
            isCancelled = true;
            return;
        }
        log.info("Subscriber has requested {} items", requested);
        for (int i = 0; i < requested && count < MAX_EMAILS; i++) {
            count++;
            String email = faker.internet().emailAddress();
            subscriber.onNext(email);
            if (count == MAX_EMAILS) {
                log.info("Sent all {} emails, completing subscription", MAX_EMAILS);
                subscriber.onComplete();
                break;
            }
        }
    }

}
