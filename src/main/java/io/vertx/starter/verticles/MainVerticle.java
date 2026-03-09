package io.vertx.starter.verticles;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.Promise;
import io.vertx.core.Vertx;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class MainVerticle extends AbstractVerticle {

    private static final Logger Log = (Logger) LoggerFactory.getLogger(MainVerticle.class);

    public static void main(String[] args) {
        final Vertx vertx1 = Vertx.vertx();
        vertx1.deployVerticle(new MainVerticle());
    }

    @Override
    public void start(final Promise<Void> startPromise) throws Exception {
        Log.debug("Started {} on thread : {}",getClass().getName(),Thread.currentThread().getName());
        vertx.deployVerticle(new VerticleA());
        vertx.deployVerticle(new VerticleB());
        startPromise.complete();
    }
}
