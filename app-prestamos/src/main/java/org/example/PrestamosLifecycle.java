package org.example;

import io.quarkus.runtime.ShutdownEvent;
import io.quarkus.runtime.StartupEvent;
import io.vertx.core.Vertx;
import io.vertx.ext.consul.CheckOptions;
import io.vertx.ext.consul.ConsulClient;
import io.vertx.ext.consul.ConsulClientOptions;
import io.vertx.ext.consul.ServiceOptions;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.net.InetAddress;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class PrestamosLifecycle {
    @Inject
    @ConfigProperty(name="consul.host",defaultValue = "127.0.0.1")
    String consulHost;

    @Inject
    @ConfigProperty(name="consul.port",defaultValue = "8500")
    Integer consulPort;

    @Inject
    @ConfigProperty(name = "quarkus.http.port", defaultValue = "8070")
    Integer appPort;

    String serviceId;


    public void init(@Observes StartupEvent event, Vertx vertx) {
        System.out.println("************AuthorsLifecycle init");
        System.out.println(vertx);

        try {

            ConsulClientOptions options = new ConsulClientOptions()
                    .setHost(consulHost)
                    .setPort(consulPort);

            ConsulClient consulClient = ConsulClient.create(vertx, options);


            serviceId = UUID.randomUUID().toString();
            var ipaddress = InetAddress.getLocalHost().getHostAddress();

            var urlCheck = String.format("http://%s:%d/ping", ipaddress, appPort);
            var cheakOptions = new CheckOptions()
                    .setHttp(urlCheck)
                    .setInterval("10s")
                    .setDeregisterAfter("10s");

            var tags = List.of(
                    "traefik.enable=true",
                    "traefik.http.routers.prestamos.rule=PathPrefix(`/app-prestamos`)",
                    "traefik.http.middlewares.prestamos-stripprefix.stripPrefix.prefixes=/app-prestamos",
                    "traefik.http.routers.prestamos.middlewares=prestamos-stripprefix"
            );

            ServiceOptions serviceOptions = new ServiceOptions()
                    .setName("app-prestamos")
                    .setId(serviceId)
                    .setAddress(ipaddress)
                    .setPort(appPort)
                    .setCheckOptions(cheakOptions)
                    .setTags(tags);

            consulClient.registerService(serviceOptions)
                    .onSuccess(success -> {
                        System.out.println("prestamos service registered in Consul");

                    })
                    .onFailure(error -> {
                        error.printStackTrace();
                    });

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void stop(@Observes ShutdownEvent event, Vertx vertx) {
        System.out.println("Prestamos Lifecycle stop");
        ConsulClientOptions options = new ConsulClientOptions()
                .setHost(consulHost)
                .setPort(consulPort);

        ConsulClient consulClient = ConsulClient.create(vertx, options);

        consulClient.deregisterService(serviceId)
                .onSuccess(success -> {
                    System.out.println("Prestamos deregistered in Consul");

                })
                .onFailure(error -> {
                    error.printStackTrace();
                });

    }

}
