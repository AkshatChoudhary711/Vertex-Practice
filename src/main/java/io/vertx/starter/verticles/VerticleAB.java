package io.vertx.starter.verticles;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.Promise;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VerticleAB extends AbstractVerticle {

    private static final org.slf4j.Logger Log = (Logger) LoggerFactory.getLogger(MainVerticle.class);
    @Override
    public void start(final Promise<Void> startPromise) throws Exception {
        Log.debug("Started {} on thread : {}",getClass().getName(),Thread.currentThread().getName());
        startPromise.complete();
    }
}
