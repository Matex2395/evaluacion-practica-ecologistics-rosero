package com.ecologistics;

import com.ecologistics.service.EnvioService;
import com.ecologistics.util.CustomListAggregationStrategy;
import org.apache.camel.main.Main;
import org.apache.camel.dataformat.csv.CsvDataFormat;

public class App {

    public static void main(String... args) throws Exception {

        Main main = new Main();

        CsvDataFormat csvFormat = new CsvDataFormat();
        csvFormat.setHeaderDisabled(false);
        main.bind("csvDataFormat", csvFormat);

        main.bind("listAggregator", new CustomListAggregationStrategy());
        EnvioService envioService = new EnvioService();
        main.bind("envioService", envioService);

        main.configure().addRoutesBuilder(new IntegrationRoute(envioService));

        System.out.println("[INFO] Iniciando Integración EcoLogistics con API en Jetty (Puerto 8080)...");
        main.run(args);
    }
}