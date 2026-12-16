package com.infobasic.controller;

import java.util.List;

import com.infobasic.model.UserApplication;

import io.javalin.Javalin;
import io.javalin.http.Context;

public class UserController {

    private String basePath = "/users";
    private String apiVersion = "/api/v1";

    public void registerRoutes(Javalin app) {
        app.get("/heartbeat", this::heartbeat);
        app.get(apiVersion + basePath, ctx -> ctx.json(getAllUsers()));
    }

    public void heartbeat(Context ctx) {
        System.out.println("UserController is alive!");
        ctx.json("UserController is alive!");
    }
    
    public List<UserApplication> getAllUsers(){
        return List.of(new UserApplication(), new UserApplication());
    }
}
