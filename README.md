# Novela · Prueba de migración a JPA

Esta variante de 2021 conserva el modelo de novelas, capítulos, personajes, usuarios y compras y añade una prueba de persistencia con JPA. El nombre histórico del repositorio es `spring-nuevo`. El [POM](pom.xml) compila con destino Java 8 y utiliza JSF, PrimeFaces e Hibernate y carece de dependencias de Spring.

**Código histórico para consulta.** La clase [`main.prueba`](src/main/java/main/prueba.java) abre una transacción e intenta insertar una novela. Ejecútala únicamente en un entorno aislado con una base desechable, tras revisar la configuración.

## Relación con Primefaces-antiguo

En `5cfccac`, las 44 clases de `src/main/java/com` eran idénticas a las de [Primefaces-antiguo](https://github.com/JorgePallolTrigueros/Primefaces-antiguo) en `472a132`. Aquel proyecto conserva los fuentes para generar el WAR, 39 vistas XHTML, los mapeos de Hibernate y las pruebas antiguas. Es la referencia para recuperar la interfaz y consultar los flujos completos.

Esta variante aporta [`persistence.xml`](src/main/java/META-INF/persistence.xml), el programa de prueba y una selección distinta de dependencias. El POM genera un JAR por defecto y declara Hibernate Core 5.4.27.Final, PrimeFaces 7.0, JSF API 2.1 y MySQL Connector/J 8.0.23. Se retiraron las entradas duplicadas de Hibernate y PrimeFaces conservando sus versiones efectivas. Se añadieron Servlet API 4.0.0 y EL API 3.0.0 con alcance `provided` para compilar los componentes web heredados.

## Cómo revisarlo

1. Abre `pom.xml` como proyecto Maven y revisa [las entidades](src/main/java/com/pallol/novela/entities) y la unidad de persistencia `construccionsivefaces`.
2. El descriptor está en `src/main/java/META-INF/persistence.xml`. Para probarlo, configura el IDE para copiarlo como `META-INF/persistence.xml` en la ruta de clases. Una futura normalización de Maven debería situarlo en `src/main/resources/META-INF/`. Comprueba siempre que el descriptor cargado es el revisado.
3. Ejecuta `mvn -DskipTests test-compile` desde la raíz en una copia limpia. Se comprobó la compilación de los 46 fuentes Java con JDK 21 y Maven 3.9.16, sin ejecutar el programa ni empaquetarlo. La configuración actual usa Maven Central y retira la opción obsoleta `-endorseddirs`. Maven utiliza la codificación de la plataforma, que en la comprobación fue UTF-8.
4. Para la prueba JPA, prepara una base MySQL desechable con el esquema ya creado y proporciona al proceso las tres variables JDBC indicadas abajo. El descriptor actual usa `javax.persistence.schema-generation.database.action=none`. **Descarta las configuraciones compiladas antiguas antes de probar nada**. La versión histórica configuraba la eliminación y recreación de las tablas.

| Variables de entorno | Uso |
| --- | --- |
| `NOVELA_DB_URL`, `NOVELA_DB_USER`, `NOVELA_DB_PASSWORD` | URL JDBC y cuenta de prueba de MySQL que `main.prueba` pasa a JPA. |
| `NOVELA_SMTP_USER`, `NOVELA_SMTP_PASSWORD`, `NOVELA_BASE_URL` | Remitente, clave y URL base sin barra final para el código heredado de recuperación por correo. La prueba JPA se limita al acceso a datos. |

[ConfiguracionLocal](src/main/java/com/pallol/novela/util/ConfiguracionLocal.java) exige valores presentes y no vacíos cuando se solicitan. Conserva los secretos fuera del repositorio, rota las credenciales históricas de MySQL y correo y revoca las anteriores. Las copias bajo `target/` se han retirado del índice. El historial puede contener datos privados.

## Límites de esta revisión

Faltan las vistas, la configuración `hibernate.cfg.xml` que usan los DAO heredados, una migración reproducible y pruebas automatizadas propias. La clase de prueba solo ilustra la escritura mediante JPA. Sigue pendiente validar el empaquetado, probar con una base aislada y revisar el acceso, la recuperación de contraseñas, las consultas y la gestión de archivos antes de reutilizar estos componentes en un servicio.
