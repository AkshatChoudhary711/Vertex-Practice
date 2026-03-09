package io.vertx.starter.verticles;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.DeploymentOptions;
import io.vertx.core.Promise;
import io.vertx.core.json.JsonObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class VerticleA extends AbstractVerticle {

    private static final Logger Log = (Logger) LoggerFactory.getLogger(MainVerticle.class);
    @Override
    public void start(final Promise<Void> startPromise) throws Exception {
        Log.debug("Started {} on thread : {}",getClass().getName(),Thread.currentThread().getName());
        vertx.deployVerticle(new VerticleAA(), whenDeployed -> {
            Log.debug("Deployed {}",VerticleAA.class.getName());
            vertx.undeploy(whenDeployed.result());
        });
        vertx.deployVerticle(new VerticleAB(),whenDeployed -> {
            Log.debug("Deployed {}",VerticleAB.class.getName());
            vertx.undeploy(whenDeployed.result());
        });
        vertx.deployVerticle(VerticleN.class.getName(),new DeploymentOptions()
                .setInstances(4)
                .setConfig(new JsonObject()
                        .put("id", UUID.randomUUID().toString())
                        .put("name",VerticleN.class.getSimpleName())
                )
        );
        startPromise.complete();
    }
}
