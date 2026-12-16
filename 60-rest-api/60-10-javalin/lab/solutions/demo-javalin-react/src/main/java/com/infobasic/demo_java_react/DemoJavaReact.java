package com.infobasic.demo_java_react;

import com.infobasic.controller.UserController;

import io.javalin.Javalin;

/**
 * Hello world!
 *
 */
public class DemoJavaReact 
{
    public static void main( String[] args )
    {
        Javalin app = Javalin.create().start(7001);
        app.before(ctx -> {
            ctx.header("Access-Control-Allow-Origin", "*");
            ctx.header("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            ctx.header("Access-Control-Allow-Headers", "Content-Type, Authorization");
        });

        app.options("/*", ctx -> {ctx.status(204);});

        UserController UserController = new UserController();
        UserController.registerRoutes(app);

    }
}
