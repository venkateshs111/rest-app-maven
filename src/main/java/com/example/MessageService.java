package com.example;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Path("/message")
public class MessageService {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "REST service is running!";
    }

    @GET
    @Path("/{name}")
    @Produces(MediaType.TEXT_PLAIN)
    public String greet(@PathParam("name") String name) {
        return "Hello " + name;
    }

    @POST
    @Consumes(MediaType.TEXT_PLAIN)
    @Produces(MediaType.TEXT_PLAIN)
    public String echo(String msg) {
        return "Received: " + msg;
    }
}
