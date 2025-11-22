package com.todo;

import io.vertx.core.Vertx;
import io.vertx.ext.web.Router;

public class Server {

    public static void main(String[] args) {
        Vertx vertx = Vertx.vertx();

        Router router = Router.router(vertx);

        // Basic Test API
        router.get("/").handler(ctx -> {
            ctx.response()
                    .putHeader("content-type", "text/plain")
                    .end("Vert.x Server is Running ✅");
        });

        vertx.createHttpServer()
                .requestHandler(router)
                .listen(8080, http -> {
                    if (http.succeeded()) {
                        System.out.println("🚀 Server started on http://localhost:8080");
                    } else {
                        System.out.println("❌ Failed to start server: " + http.cause());
                    }
                });
    }
}
