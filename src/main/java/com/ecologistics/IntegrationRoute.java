package com.ecologistics;

import com.ecologistics.model.Envio;
import com.ecologistics.service.EnvioService;
import org.apache.camel.builder.RouteBuilder;

public class IntegrationRoute extends RouteBuilder {

    private final EnvioService envioService;

    public IntegrationRoute(EnvioService envioService) {
        this.envioService = envioService;
    }

    @Override
    public void configure() {

        restConfiguration()
                .component("jetty")
                .bindingMode(org.apache.camel.model.rest.RestBindingMode.json)
                .host("0.0.0.0").port(8080)
                .contextPath("/api");

        rest("/envios")
                .get().description("Listar todos los envíos").outType(Envio[].class)
                .to("bean:envioService?method=listarEnvios")
                .get("/{id}").description("Obtener envío por ID").outType(Envio.class)
                .to("bean:envioService?method=obtenerEnvio(${header.id})")
                .post().description("Registrar un nuevo envío").type(Envio.class).outType(Envio.class)
                .to("bean:envioService?method=registrarEnvio");


        from("file:./?fileName=envios.csv&noop=true&initialDelay=100&repeatCount=1")
                .routeId("CargaInicialCSV")
                .log("[INFO] Iniciando carga de archivo CSV: ${file:name}")
                .unmarshal("csvDataFormat")
                .log("[INFO] Datos CSV convertidos a lista de Mapas.")
                .split(body())
                .setHeader("id_envio", simple("${body[id_envio]}"))
                .setHeader("cliente", simple("${body[cliente]}"))
                .setHeader("direccion", simple("${body[direccion]}"))
                .setHeader("estado", simple("${body[estado]}"))
                .bean(this, "crearObjetoEnvio")
                .end()
                .log("[INFO] Datos transformados a formato Envio.java estandarizado.")
                .aggregate(constant(true), getContext().getRegistry().lookupByNameAndType("listAggregator", org.apache.camel.AggregationStrategy.class))
                .completionTimeout(2000)
                .to("bean:envioService?method=cargarEnvios");
    }

    public Envio crearObjetoEnvio(org.apache.camel.Exchange exchange) {
        return new Envio(
                (String) exchange.getIn().getHeader("id_envio"),
                (String) exchange.getIn().getHeader("cliente"),
                (String) exchange.getIn().getHeader("direccion"),
                (String) exchange.getIn().getHeader("estado")
        );
    }
}