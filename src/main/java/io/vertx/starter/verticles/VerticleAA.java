package io.vertx.starter.verticles;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.Promise;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VerticleAA extends AbstractVerticle {

    private static final Logger Log = (Logger) LoggerFactory.getLogger(MainVerticle.class);
    public void start(final Promise<Void> startPromise) throws Exception {
        Log.debug("Started {} on thread : {}",getClass().getName(),Thread.currentThread().getName());
        startPromise.complete();
    }

    @Override
    public void stop(Promise<Void> stopPromise) throws Exception {
        Log.debug("Stopped {}",getClass().getName());
        stopPromise.complete();
    }
}
