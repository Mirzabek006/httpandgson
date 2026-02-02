package org.example;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
String url="http://localhost:8080";
      HttpClient client = HttpClient.newBuilder()
              .version(HttpClient.Version.HTTP_1_1) //Http 1 versiyasi
              .followRedirects(HttpClient.Redirect.NORMAL) //Rediresctni boshqarish
              .connectTimeout(Duration.ofSeconds(1000))//Kutish vaqtni
              .build();
      HttpRequest request = HttpRequest.newBuilder()
              .uri(URI.create(url))
              .GET()
              .header("User-Agent","Java HttpClient")
              .build();
      HttpRequest request2 = HttpRequest.newBuilder()
              .uri(URI.create("http://localhost:8080"))
              .POST(HttpRequest.BodyPublishers.ofString(url))
              .build();
      HttpClient client1= HttpClient.newBuilder().build();
      HttpRequest request1=HttpRequest.newBuilder()
              .uri(URI.create("http://localhost:8080"))
              .build();

      HttpResponse<String> response= client.send(request,HttpResponse.BodyHandlers.ofString());
        System.out.println(response.statusCode());
        System.out.println(response.body());


        client.sendAsync(request1,HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)
                .thenAccept(System.out::println)
                .join();
    }
}