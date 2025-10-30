# Examen Práctico - Progreso 1 - EcoLogistics S.A.

Prototipo funcional de integración para EcoLogistics S.A. que implementa una solución para modernizar el ecosistema tecnológico de la empresa, pasando de un modelo de transferencia de archivos a un modelo basado en APIs RESTful.

## 1. Stack Tecnológico (Línea Base Oficial)

* **Lenguaje:** Java 17 (JDK 21) 
* **Gestor de Dependencias:** Maven 
* **Framework de Integración:** Apache Camel 3.21.0 
* **Servidor API REST:** Jetty (embebido por Apache Camel)

## 2. Patrones de Integración Aplicados

Este prototipo demuestra la aplicación de los siguientes patrones clásicos:

1.  **File Transfer (Transferencia de Archivos):** La ruta `CargaInicialCSV` lee el archivo `envios.csv` desde el directorio local al iniciar la aplicación. 
2.  **Transform (Transformación):** Los datos leídos del CSV son transformados (Unmarshal) a un formato JSON estandarizado [cite: 11] (objetos Java/POJOs) y luego cargados en un servicio en memoria (`EnvioService`).
3.  **API REST (Integración de API):** La solución expone una API RESTful (`GET /envios`, `POST /envios`, etc.) para la consulta y registro de los datos. 

## 3. Instrucciones de Instalación y Compilación

1.  Clonar el repositorio.
2.  Asegurarse de tener Java 17+ y Maven instalados.
3.  Desde la raíz del proyecto (`/evaluacion-practica-ecologistics/`), ejecutar la compilación de Maven:

```bash
# Limpia, descarga dependencias, compila y empaqueta en un JAR ejecutable
mvn clean install
```
## 4. Instrucciones de Ejecución (Reproducible)

* El proyecto está empaquetado como un uber-jar (JAR ejecutable) que incluye todas las dependencias, cumpliendo con el requisito de ejecución por script.
* Asegúrate de que el archivo envios.csv esté presente en la misma carpeta raíz del proyecto.
* Ejecuta el siguiente comando desde la raíz:
``` bash
java -jar target/integracion-camel-1.0.0-SNAPSHOT.jar
```
### Comportamiento Esperado (Logs)

Al ejecutar el JAR, la aplicación se iniciará y la consola mostrará los siguientes logs, confirmando la carga, transformación y publicación:
* Logs de inicio de Jetty y la API REST en el puerto 8080.
* Logs de la ruta CargaInicialCSV, indicando la lectura del archivo.
* Logs del EnvioService, confirmando la carga y transformación de los 3 registros en memoria.

## 5. Pruebas Funcionales (Postman)
Con la aplicación ejecutándose:
* Importa el archivo postman_collection.json (incluido en este repositorio) en Postman.
* Ejecuta las 3 peticiones de la colección para validar los endpoints de la API.

## 6. Documentación OpenAPI
La documentación formal de la API (contrato) se encuentra en el archivo ```openapi.yaml``` ubicado en la raíz del proyecto, cumpliendo con la estructura de entrega.