package io.vertx.starter.verticles;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.Promise;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VerticleN extends AbstractVerticle {

    private static final Logger Log = (Logger) LoggerFactory.getLogger(MainVerticle.class);
    @Override
    public void start(final Promise<Void> startPromise) throws Exception {
        Log.debug("Started {} on thread : {} with config: {} ",getClass().getName(),Thread.currentThread().getName(),config().toString());
        startPromise.complete();
    }
}
