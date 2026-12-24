# Laboratorio 2 · Spring Boot, Gradle y Docker

**Fidel Toro · ID 8**
Universidad Central de Venezuela · Aplicaciones con Tecnología de Internet II · Reto 03

El servicio expone `GET /hola` y devuelve un saludo en texto plano UTF-8. El objetivo es comprobar que el mismo JAR funciona directamente en Windows y dentro de un contenedor Linux.

[Proyecto](lab2springboot) · [Documentación del reto 2](docs/reto2.md)

## Compilación y pruebas

Se necesita un JDK 21 con `JAVA_HOME` y `java` configurados, Git y Docker Desktop con contenedores Linux. El proyecto incluye Gradle Wrapper 8.13. La primera compilación requiere acceso a Internet.

En PowerShell, desde una carpeta de trabajo:

```powershell
git clone --branch reto3 https://github.com/fidelgtc/ATI2-2026-8-poc.git
Set-Location ATI2-2026-8-poc/lab2springboot
java -version
docker run --rm hello-world
.\gradlew.bat clean build
```

Spring Boot 3.4.5 inicia Tomcat desde `HolaApplication`. Las dos pruebas MockMvc verifican el código HTTP y el texto que devuelve `HolaController` con y sin configuración personalizada. El soporte de Compose está desactivado para poder ejecutar el JAR sin Docker.

## Ejecución sin Docker

```powershell
java -jar build/libs/lab2springboot-0.0.1-SNAPSHOT.jar
```

Abrir [localhost:8080/hola](http://localhost:8080/hola). Detener con Ctrl+C antes de cambiar de modo. Para probar el segundo saludo localmente:

```powershell
java -jar build/libs/lab2springboot-0.0.1-SNAPSHOT.jar "--hola.mensaje=¡Hola mundo, ahora desde Docker Fidel Toro!"
```

## Ejecución con Docker

Después de detener el proceso local, ejecutar desde `lab2springboot`:

```powershell
docker build -t ati2-fidel-reto3 .
docker run --rm -p 127.0.0.1:8080:8080 ati2-fidel-reto3
```

Volver a abrir la misma URL. El Dockerfile copia el JAR ejecutable a una imagen de Java 21 y define `HOLA_MENSAJE`. Ctrl+C detiene el contenedor.

## Resultados y capturas

Pasaron las dos pruebas de Gradle. En esta PC otro servicio ocupaba 8080. Para reproducir las capturas, añadir `--server.port=18080 --server.address=127.0.0.1` al final de los comandos de Java y usar `-p 127.0.0.1:18080:8080` en Docker. Consultar [localhost:18080/hola](http://localhost:18080/hola).

| Ejecución | Respuesta observada | Registro |
| --- | --- | --- |
| JAR local | ¡Hola desde mi IDE con Java y Gradle Fidel Toro! | [HTTP 200](docs/local.txt) |
| JAR con el saludo actualizado | ¡Hola mundo, ahora desde Docker Fidel Toro! | [HTTP 200](docs/local-personalizado.txt) |
| Contenedor Linux | ¡Hola mundo, ahora desde Docker Fidel Toro! | [HTTP 200 y puertos](docs/docker.txt) |

**Sin Docker, saludo inicial**

![Respuesta local](docs/local.png)

**Sin Docker, saludo actualizado**

![Respuesta personalizada del JAR](docs/local-personalizado.png)

**Con Docker**

![Respuesta del contenedor](docs/docker.png)

## Conclusiones

Gradle generó un JAR ejecutable que pude usar en ambos entornos. Al cambiar el saludo mediante una propiedad de Spring, obtuve el mismo texto personalizado sin recompilar el controlador. La coincidencia de los mensajes muestra por qué el saludo por sí solo no identifica el entorno. Para comprobar la ejecución en Docker, detuve el proceso Java local y verifiqué con `docker ps` que el contenedor publicaba su puerto 8080 en el 18080 de la PC.

El repositorio conserva el código y el Wrapper. La carpeta `build/` se excluye de Git porque se regenera al compilar. Por eso hay que ejecutar el build antes de construir la imagen.
