package io.vertx.starter;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.Promise;
import io.vertx.core.Vertx;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class MainVerticle extends AbstractVerticle {
private static final Logger LOG = (Logger) LoggerFactory.getLogger(MainVerticle.class);

  public static void main(String[] args) {
    Vertx vertx1 = Vertx.vertx();
    vertx1.deployVerticle(new MainVerticle());
  }
  @Override
  public void start(Promise<Void> startPromise) throws Exception {
    vertx.createHttpServer().requestHandler(req ->
    {req.response()
            .putHeader("content-type", "text/plain")
            .end("Hello from Vert.x!");
        }).listen(8888, http -> {
          if(http.succeeded()){
            startPromise.complete();
            LOG.trace("HTTP erver started on port 8888");
          }else{
            startPromise.fail(http.cause());
          }
    });
  }

}
