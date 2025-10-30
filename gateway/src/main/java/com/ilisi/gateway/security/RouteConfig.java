package com.ilisi.gateway.security;


import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.function.Predicate;

//@Component
public class RouteConfig {

  /*  public static final List<String> openApiEndpoints = List.of(
            "/AuthentificationService/api/auth/login",
            "/AuthentificationService/api/auth/login",
            "users/getAllUsers"
    );

    public Predicate<ServerHttpRequest> isSecured =
            request -> openApiEndpoints
                    .stream()
                    .noneMatch(uri -> {
                        System.out.println(request.getURI().getPath().equals(uri));
                        return request.getURI().getPath().equals(uri);
                    });
*/
}
