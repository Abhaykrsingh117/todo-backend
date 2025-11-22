package com.todo;

import io.vertx.core.Vertx;
import io.vertx.core.json.JsonObject;
import io.vertx.mysqlclient.MySQLConnectOptions;
import io.vertx.sqlclient.PoolOptions;
import io.vertx.sqlclient.SqlConnection;
import io.vertx.sqlclient.SqlClient;

public class DBTest {

    public static void main(String[] args) {

        // Step 1: Configure MySQL Connection
        MySQLConnectOptions connectOptions = new MySQLConnectOptions()
                .setPort(3306)
                .setHost("localhost")
                .setDatabase("todo_app")
                .setUser("root")           // change if your username is different
                .setPassword("Root@123" + "");  // <-- change this

        // Step 2: Pool options
        PoolOptions poolOptions = new PoolOptions()
                .setMaxSize(5);

        // Step 3: Create SQL Client
        io.vertx.sqlclient.Pool client = io.vertx.mysqlclient.MySQLPool.pool(connectOptions, poolOptions);

        // Step 4: Try connecting to DB
        client.getConnection(ar -> {
            if (ar.succeeded()) {
                System.out.println("✅ MySQL Connected Successfully!");
                SqlConnection conn = ar.result();
                conn.close();
            } else {
                System.out.println("❌ Failed to connect to MySQL: " + ar.cause());
            }
        });
    }
}

