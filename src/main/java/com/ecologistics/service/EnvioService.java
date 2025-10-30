package com.ecologistics.service;

import com.ecologistics.model.Envio;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class EnvioService {

    private final ConcurrentMap<String, Envio> enviosMap = new ConcurrentHashMap<>();

    public void cargarEnvios(List<Envio> nuevosEnvios) {
        System.out.println("[INFO] Archivo cargado con " + nuevosEnvios.size() + " registros.");
        for (Envio envio : nuevosEnvios) {
            enviosMap.put(envio.getId(), envio);
        }
        System.out.println("[INFO] Datos transformados a formato JSON y cargados en memoria.");
    }

    public List<Envio> listarEnvios() {
        return new ArrayList<>(enviosMap.values());
    }

    public Envio obtenerEnvio(String id) {
        return enviosMap.get(id);
    }

    public Envio registrarEnvio(Envio nuevoEnvio) {
        String nuevoId = String.format("%03d", enviosMap.size() + 1);
        nuevoEnvio.setId(nuevoId);
        enviosMap.put(nuevoId, nuevoEnvio);
        return nuevoEnvio;
    }
}