package com.todo;

import io.vertx.core.Vertx;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.handler.BodyHandler;
import io.vertx.ext.web.handler.CorsHandler;

import io.vertx.mysqlclient.MySQLConnectOptions;
import io.vertx.sqlclient.PoolOptions;
import io.vertx.mysqlclient.MySQLPool;

public class TodoApp {

    public static void main(String[] args) {

        Vertx vertx = Vertx.vertx();
        Router router = Router.router(vertx);

        // NEW CORS for Vert.x 4.5+
        router.route().handler(
                CorsHandler.create()
                        .addOrigin("*")
                        .allowedMethod(io.vertx.core.http.HttpMethod.GET)
                        .allowedMethod(io.vertx.core.http.HttpMethod.POST)
                        .allowedMethod(io.vertx.core.http.HttpMethod.PUT)
                        .allowedMethod(io.vertx.core.http.HttpMethod.DELETE)
                        .allowedHeader("Content-Type")
        );

        router.route().handler(BodyHandler.create());

        // RAILWAY MYSQL DETAILS
        // RAILWAY MYSQL CONNECTION (Best option)
        MySQLConnectOptions connectOptions = new MySQLConnectOptions()
                .setHost("mysql.railway.internal")
                .setPort(3306)
                .setDatabase("railway")
                .setUser("root")
                .setPassword("GJFqPNatCUPczXTISJLUVEdONVLOApzC")
                .setSsl(false);  // IMPORTANT: Railway uses internal network, NO SSL needed

        PoolOptions poolOptions = new PoolOptions().setMaxSize(5);
        MySQLPool client = MySQLPool.pool(vertx, connectOptions, poolOptions);

        // HOME ROUTE
        router.get("/").handler(ctx -> {
            ctx.response()
                    .putHeader("Content-Type", "application/json")
                    .end("{\"message\":\"Backend Running ✅\"}");
        });

        // TEST ROUTE
        router.get("/test").handler(ctx -> {
            ctx.response()
                    .putHeader("Content-Type", "application/json")
                    .end("{\"message\":\"Todo App with Railway DB is Running 🚀\"}");
        });

        // ===== YOUR CRUD ROUTES (PUT YOUR OLD CRUD CODE HERE) =====
        // You already wrote these. Just keep them.
        // (Add Task, Get Tasks, Update, Delete, etc.)

        // START SERVER
        vertx.createHttpServer()
                .requestHandler(router)
                .listen(8080, http -> {
                    if (http.succeeded()) {
                        System.out.println("🚀 Server running at http://localhost:8080");
                    } else {
                        System.out.println("❌ Failed: " + http.cause());
                    }
                });
    }
}
