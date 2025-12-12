package com.example.automation.utils;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.UUID;

public class HttpLoggerFilter implements Filter {

    private static final String LOG_DIR = System.getProperty("serenity.outputDirectory", "target/serenity") + "/api-logs";

    @Override
    public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec, FilterContext ctx) {
        Response response = ctx.next(requestSpec, responseSpec);
        try {
            Files.createDirectories(new File(LOG_DIR).toPath());
            String id = UUID.randomUUID().toString();
            File f = new File(LOG_DIR, id + ".log");
            try (PrintWriter pw = new PrintWriter(new FileWriter(f, true))) {
                pw.println("----- REQUEST -----");
                pw.println(requestSpec.getMethod() + " " + requestSpec.getURI());
                if (requestSpec.getHeaders() != null) pw.println("Headers: " + requestSpec.getHeaders().toString());
                if (requestSpec.getBody() != null) pw.println("Body: " + requestSpec.getBody());
                pw.println();
                pw.println("----- RESPONSE -----");
                pw.println("Status: " + response.getStatusCode());
                pw.println("Headers: " + response.getHeaders().toString());
                pw.println("Body: " + response.getBody().asString());
            }
        } catch (Exception e) {
            // swallow to not fail tests because of logging
            System.err.println("Failed to write API log: " + e.getMessage());
        }
        return response;
    }
}
