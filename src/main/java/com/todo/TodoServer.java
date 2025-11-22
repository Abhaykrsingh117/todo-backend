package com.todo;

import io.vertx.core.Vertx;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.handler.BodyHandler;

import java.util.ArrayList;
import java.util.List;

public class TodoServer {

    private static final List<JsonObject> tasks = new ArrayList<>();

    public static void main(String[] args) {

        Vertx vertx = Vertx.vertx();
        Router router = Router.router(vertx);

        router.route().handler(BodyHandler.create()); // enable request body

        // Get all tasks
        router.get("/api/tasks").handler(ctx -> {
            ctx.response()
                    .putHeader("Content-Type", "application/json")
                    .end(new JsonArray(tasks).encodePrettily());
        });

        // Add new task
        router.post("/api/tasks").handler(ctx -> {
            JsonObject body = ctx.body().asJsonObject();
            body.put("id", tasks.size() + 1);
            tasks.add(body);
            ctx.response()
                    .putHeader("Content-Type", "application/json")
                    .end(body.encodePrettily());
        });

        // Update task
        router.put("/api/tasks/:id").handler(ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            JsonObject body = ctx.body().asJsonObject();

            for (JsonObject t : tasks) {
                if (t.getInteger("id") == id) {
                    t.mergeIn(body);
                    ctx.response().end(t.encodePrettily());
                    return;
                }
            }
            ctx.response().setStatusCode(404).end("Task Not Found");
        });

        // Delete task
        router.delete("/api/tasks/:id").handler(ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            tasks.removeIf(t -> t.getInteger("id") == id);
            ctx.response().end("Task Deleted");
        });

        vertx.createHttpServer()
                .requestHandler(router)
                .listen(8080, http -> {
                    if (http.succeeded()) {
                        System.out.println("✅ To-Do API running at: http://localhost:8080/api/tasks");
                    } else {
                        System.out.println("❌ Failed to start: " + http.cause());
                    }
                });
    }
}

