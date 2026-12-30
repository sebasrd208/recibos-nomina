# Nómina Backoffice

Sistema de gestión de nómina desarrollado para administrar información de empleados, consultar recibos, generar documentos PDF y realizar envíos de comprobantes por correo electrónico. El proyecto evolucionó de una aplicación Angular a una arquitectura con React en el frontend y Spring Boot en el backend, utilizando Oracle Database como motor de persistencia.

## 1. Objetivo del proyecto

Desarrollar un sistema de nómina que permita centralizar la administración de información de empleados y sus recibos, automatizar procesos y ofrecer acceso desde una aplicación web y dispositivos Android.

El proyecto también funciona como entorno de aprendizaje e implementación de tecnologías utilizadas en sistemas empresariales, incluyendo:

- Desarrollo de APIs REST.
- Integración entre frontend y backend.
- Persistencia mediante Oracle Database.
- Procedimientos almacenados y paquetes PL/SQL.
- Generación y distribución de documentos PDF.
- Procesamiento de tareas por lotes.
- Autenticación mediante contraseñas y Passkeys.
- Desarrollo de aplicaciones móviles.

## 2. Experiencia y responsabilidades

En este proyecto participé en el desarrollo de una solución de nómina, trabajando desde la lógica de negocio en Oracle hasta su integración con el frontend y la aplicación móvil. Me encargué de implementar funcionalidades para la consulta y administración de recibos, así como de integrar paquetes y procedimientos almacenados con Spring Boot mediante MyBatis y una arquitectura por capas.

También trabajé en la seguridad de la aplicación mediante Spring Security, gestión de roles, JWT y autenticación con Passkeys. Implementé procesos automatizados con Spring Batch, generación de recibos PDF con OpenPDF y envío individual y masivo de documentos mediante correo electrónico.

En frontend trabajé con React y Axios para consumir los servicios REST, además de adaptar la aplicación a Android mediante Capacitor. Para habilitar las pruebas desde dispositivos móviles, configuré la comunicación entre el teléfono y el backend a través de la red Wi-Fi local, incluyendo direcciones IP, reglas de Firewall, CORS y certificados HTTPS.

Finalmente, incorporé pruebas unitarias en backend y frontend y utilicé SonarQube para revisar la calidad del código y dar seguimiento a la cobertura de pruebas.

## 3. Tecnologías utilizadas

### Backend

- Java 21.
- Spring Boot 4.0.2.
- Spring Security.
- Spring Batch.
- Spring Mail.
- MyBatis 4.0.1.
- OpenPDF 2.0.3.
- JUnit 5.
- Mockito.
- SonarQube.
- JaCoCo.
- Maven.

### Frontend

- React.
- JavaScript.
- Vite.
- React Router.
- Axios.
- Tailwind CSS.

### Base de datos

- Oracle Database XE.
- SQL.
- PL/SQL.
- Paquetes y procedimientos almacenados.
- Cursores `SYS_REFCURSOR`.
- Almacenamiento de documentos mediante campos BLOB.

### Aplicación móvil

- Capacitor.
- Android.
- Integración de la aplicación con el backend mediante conexión de red.
- Protección de pantalla mediante `FLAG_SECURE`.

## 4. Evolución del frontend: Angular a React

El proyecto comenzó utilizando Angular para el desarrollo de su interfaz. Posteriormente se realizó una migración a React con Vite.

Durante esta migración se reorganizó la estructura del frontend y se incorporaron herramientas para administrar la navegación, las peticiones HTTP y los estilos.

Principales implementaciones:

- Migración de componentes y funcionalidades de Angular a React.
- Configuración de React Router para la navegación.
- Integración de Axios para consumir los endpoints del backend.
- Implementación de Tailwind CSS para los estilos.
- Centralización de la configuración de Axios para la comunicación con los servicios.
- Integración de la autenticación y las funcionalidades de Passkeys.

## 5. Backend y arquitectura

El backend está desarrollado con Java 21 y Spring Boot 4.0.2.

Se implementaron controladores REST para exponer las funcionalidades del sistema y permitir que el frontend consuma los servicios.

La separación por capas permite organizar las responsabilidades:

- **Controller:** recibe las peticiones HTTP y expone los endpoints.
- **Service:** concentra la lógica de negocio.
- **Repository/Mapper:** administra el acceso a los datos mediante MyBatis.
- **DTO:** permite transportar información entre las distintas capas.
- **Configuraciones:** centralizan aspectos como seguridad, cifrado y conexión con otros componentes.

La comunicación entre el frontend y el backend se realiza mediante peticiones HTTP a los endpoints REST.

## 6. Base de datos Oracle

Se utiliza Oracle Database XE como motor de persistencia.

Una parte importante de la lógica de acceso y procesamiento de información se encuentra implementada mediante paquetes y procedimientos almacenados en PL/SQL.

Entre los elementos utilizados se encuentran:

- Paquetes Oracle.
- Procedimientos almacenados.
- Cursores `SYS_REFCURSOR`.
- Consultas y operaciones sobre tablas.
- Manejo de información de empleados.
- Almacenamiento de archivos PDF mediante BLOB.

La integración con Java se realiza mediante MyBatis, permitiendo invocar las operaciones de Oracle desde el backend.

## 7. Administración de nómina y empleados

El sistema incorpora funcionalidades relacionadas con la administración de empleados y sus recibos de nómina.

Entre las operaciones contempladas se encuentran:

- Consulta de información de empleados.
- Recuperación de datos desde Oracle.
- Administración de la información necesaria para generar los recibos.
- Consulta y recuperación de documentos PDF.
- Integración de los datos de empleados con los procesos de nómina.

## 8. Generación de recibos PDF

Se incorporó OpenPDF para generar documentos PDF correspondientes a los recibos de nómina.

Los documentos generados pueden administrarse desde el backend y almacenarse en Oracle mediante campos BLOB.

El sistema permite recuperar los documentos para su consulta y distribución.

## 9. Envío de recibos por correo electrónico

Se integró Spring Mail para permitir el envío de recibos de nómina mediante correo electrónico.

Se contemplan operaciones de envío individual y masivo, utilizando la información de empleados y sus respectivos documentos.

También se incorporó Spring Batch para organizar el procesamiento de tareas relacionadas con los envíos.

Esto permite separar el procesamiento de los registros y administrar operaciones que involucran múltiples empleados.

## 10. Seguridad y autenticación

Se incorporó Spring Security para administrar la autenticación y autorización de las operaciones del backend.

El sistema contempla los roles:

- `USER`
- `ADMIN`

La configuración de seguridad permite restringir el acceso a los recursos dependiendo de los permisos asignados a cada usuario.

### 10.1. Cifrado de datos de empleados con CryptoUtils

Se creó una configuración denominada `CryptoUtils`, encargada de realizar el cifrado de los datos de los empleados mediante el algoritmo **AES (Advanced Encryption Standard)**.

Esta funcionalidad agrega una capa de protección a la información personal administrada por el sistema.

**Funcionamiento:**

- `CryptoUtils` centraliza la funcionalidad de cifrado.
- Se utiliza AES para cifrar los datos de los empleados.
- Al realizar consultas a los endpoints desde Postman, la información protegida se devuelve cifrada en las respuestas JSON.
- Se realizaron pruebas mediante Postman para verificar que los datos de los empleados se reciben cifrados.

Con esta implementación, las consultas realizadas al backend no muestran en texto legible los datos que se encuentran protegidos mediante el mecanismo de cifrado.

### 10.2. Autenticación mediante Passkeys (WebAuthn)

Se implementó un mecanismo de autenticación mediante Passkeys para complementar el acceso tradicional al sistema.

Esta funcionalidad utiliza el estándar WebAuthn y permite registrar y utilizar credenciales criptográficas asociadas a los usuarios.

Se trabajó con los siguientes autenticadores:

- Windows Hello.
- Google Password Manager.
- Dispositivos Android compatibles.

**Características implementadas:**

- Registro de credenciales Passkey.
- Autenticación mediante credenciales registradas.
- Integración del flujo WebAuthn entre React y Spring Boot.
- Almacenamiento de credenciales en Oracle.
- Asociación de las credenciales con los usuarios del sistema.
- Pruebas de registro y autenticación desde distintos dispositivos.

El objetivo es permitir que un usuario pueda utilizar Passkeys compatibles con sus dispositivos para autenticarse sin depender exclusivamente de una contraseña.

## 11. Aplicación Android mediante Capacitor

Se incorporó Capacitor para integrar el frontend desarrollado en React con una aplicación Android.

Esto permitió reutilizar las funcionalidades del sistema web y acceder a ellas desde un dispositivo móvil.

Entre las implementaciones realizadas se encuentran:

- Configuración del proyecto Android.
- Integración de React con Capacitor.
- Comunicación con el backend mediante la dirección de red del servidor.
- Configuración para conexiones HTTPS.
- Pruebas desde un dispositivo Android.
- Incorporación de `FLAG_SECURE` para impedir capturas de pantalla en las vistas protegidas.

La aplicación se ha probado en un dispositivo Redmi Note 14.

## 12. Configuración de red y conexión HTTPS

Se configuró la comunicación entre la computadora de desarrollo y un dispositivo Android a través de la red Wi-Fi local. Inicialmente se realizaron pruebas mediante HTTP y posteriormente se habilitó HTTPS utilizando certificados locales. Esta configuración permitió probar la aplicación móvil contra el backend Spring Boot y trabajar con los requisitos de origen seguro de Passkeys/WebAuthn.

### 12.1. Conexión mediante la red Wi-Fi local

La computadora y el teléfono debían estar conectados a la misma red Wi-Fi. Para consultar la dirección IP de la computadora se utilizó CMD:

```bash
ipconfig
```

Durante las pruebas se utilizaron direcciones de la red `192.168.1.x`. La IP utilizada posteriormente para HTTPS fue:

```text
192.168.1.72
```

Para mantener estable la dirección se documentó la reserva DHCP de esa IP desde el router, asociándola a la dirección MAC de la computadora. También se verificó que el teléfono no estuviera conectado a una red de invitados que bloqueara la comunicación entre dispositivos.

### 12.2. Primera conexión mediante HTTP

Antes de configurar HTTPS, el backend Spring Boot se expuso en el puerto `8090` y se sustituyó `localhost` por la IP local de la computadora en las direcciones utilizadas por Axios.

Ejemplo de URL durante las primeras pruebas:

```text
http://192.168.1.65:8090
```

La dirección debía actualizarse según la IP vigente de la computadora.

En Android se habilitó temporalmente el tráfico HTTP para las pruebas. La configuración de Capacitor utilizó:

```json
{
  "server": {
    "androidScheme": "http"
  }
}
```

También se agregó el permiso de Internet en `AndroidManifest.xml`:

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

Y, dentro de la etiqueta `application`, se habilitó el tráfico sin cifrar durante esa etapa:

```xml
android:usesCleartextTraffic="true"
```

Esta configuración correspondía a las pruebas iniciales con HTTP; no debe confundirse con la configuración HTTPS posterior.

### 12.3. Reglas del Firewall de Windows

Se crearon reglas de entrada para permitir la comunicación desde el teléfono hacia los servicios ejecutados en la computadora. Las reglas se configuraron para TCP y el perfil de red privado.

| Servicio | Puerto | Uso |
| --- | ---: | --- |
| Spring Boot | `8090` | API del backend |
| Vite | `5173` | Servidor de desarrollo frontend |
| Oracle XE | `1521` | Solo sería necesario abrirlo si se requiriera acceso externo directo |

No fue necesario exponer Oracle al teléfono, ya que Spring Boot y Oracle se comunicaban localmente en la computadora.

### 12.4. Generación de certificados locales con mkcert

Para habilitar HTTPS se utilizaron mkcert y una autoridad certificadora local. Se generó un certificado para el hostname utilizado en las pruebas:

```bash
mkcert 192.168.1.72.nip.io 192.168.1.66 localhost 127.0.0.1
```

El hostname principal fue:

```text
192.168.1.72.nip.io
```

También se instaló la autoridad certificadora local en Windows:

```bash
mkcert -install
```

mkcert generó el certificado y su llave privada con nombres similares a:

```text
192.168.1.72.nip.io+2.pem
192.168.1.72.nip.io+2-key.pem
```

El nombre exacto depende de los nombres alternativos incluidos al generar el certificado. Si cambia la IP o el hostname, debe comprobarse que el certificado incluya la identidad correspondiente en sus SAN.

### 12.5. Conversión del certificado a PKCS12 para Spring Boot

Se utilizó OpenSSL para crear el almacén PKCS12 que consume Spring Boot. El comando empleado como referencia fue:

```bash
openssl pkcs12 -export \
  -in localhost.pem \
  -inkey localhost-key.pem \
  -out localhost-ssl.p12 \
  -name springboot
```

Los nombres `localhost.pem` y `localhost-key.pem` son ilustrativos y deben reemplazarse por los archivos reales generados por mkcert.

Durante la ejecución, OpenSSL solicitó una contraseña mediante los mensajes `Enter Export Password` y `Verifying - Enter Export Password`. Esa contraseña protege el archivo PKCS12 y es la que debe proporcionarse a Spring Boot.

El archivo se colocó en:

```text
src/main/resources/localhost-ssl.p12
```

La configuración correspondiente en `application.properties` fue:

```properties
server.ssl.enabled=true
server.ssl.key-store=classpath:localhost-ssl.p12
server.ssl.key-store-type=PKCS12
server.ssl.key-store-password=${SSL_KEYSTORE_PASSWORD}
server.ssl.key-alias=springboot
```

La variable `SSL_KEYSTORE_PASSWORD` representa la contraseña definida al exportar el archivo PKCS12; se recomienda mantenerla fuera del repositorio.

### 12.6. Confianza del certificado en Android

Se localizó la carpeta de la autoridad certificadora mediante:

```bash
mkcert -CAROOT
```

De esa carpeta se copió únicamente `rootCA.pem` al teléfono y se renombró como `rootCA.crt` para instalarlo desde los ajustes de seguridad de Android como certificado de autoridad certificadora.

**No se debe copiar ni compartir `rootCA-key.pem`**, ya que contiene la llave privada de la autoridad certificadora.

La instalación de la CA en Android no garantiza por sí sola que todas las aplicaciones confíen en ella. Android y WebView pueden aplicar restricciones a las CA instaladas por el usuario; si la aplicación rechaza el certificado, debe revisarse la configuración de confianza de certificados de la aplicación. No se debe desactivar la validación SSL como solución.

### 12.7. Configuración HTTPS en React, Vite y Axios

Se actualizaron las URL utilizadas por Axios para que apuntaran al backend HTTPS:

```javascript
const API_URL = "https://192.168.1.72.nip.io:8090";
```

También se configuró el servidor de desarrollo Vite para utilizar el certificado y la llave privada generados con mkcert. La dirección usada durante las pruebas fue:

```text
https://192.168.1.72.nip.io:5173
```

La configuración de Vite debía escuchar en la interfaz de red y cargar los archivos del certificado. Ejemplo conceptual:

```javascript
import fs from "node:fs";
import { defineConfig } from "vite";

export default defineConfig({
  server: {
    host: "0.0.0.0",
    port: 5173,
    https: {
      key: fs.readFileSync("./certificado-key.pem"),
      cert: fs.readFileSync("./certificado.pem")
    }
  }
});
```

Los nombres de los archivos deben ajustarse a los generados localmente.

### 12.8. CORS, Spring Security y WebAuthn

Al cambiar de HTTP a HTTPS se revisaron los orígenes permitidos por CORS y la configuración de Spring Security para aceptar el origen real del frontend.

Durante las pruebas con el navegador se utilizaron estos valores:

```text
Origen frontend:
https://192.168.1.72.nip.io:5173

RP ID:
192.168.1.72.nip.io

Origin de WebAuthn:
https://192.168.1.72.nip.io:5173
```

El origen debe coincidir exactamente con el contexto desde el que se ejecuta WebAuthn. En la aplicación Android, el origen puede ser diferente según la configuración de Capacitor y WebView; debe validarse contra el origen efectivo de la aplicación.

### 12.9. Verificación de conectividad y certificado

Para probar la comunicación se verificó que ambos dispositivos estuvieran en la misma red Wi-Fi, que el backend estuviera iniciado y que las URL de Axios utilizaran el hostname y puerto correctos.

También se utilizó OpenSSL para inspeccionar la conexión TLS del backend:

```bash
openssl s_client \
  -connect 192.168.1.72.nip.io:8090 \
  -servername 192.168.1.72.nip.io
```

El flujo general de comunicación quedó de la siguiente manera:

```text
Teléfono Android
      |
      | Wi-Fi local
      |
React + Capacitor
      |
      | HTTPS / Axios
      |
      v
Computadora de desarrollo
      |
      v
Spring Boot :8090
      |
      | JDBC local
      |
      v
Oracle XE :1521
```

### Consideraciones de seguridad de red

- No subir el archivo `localhost-ssl.p12`, las llaves privadas ni las contraseñas al repositorio.
- No compartir `rootCA-key.pem`.
- No desactivar la validación de certificados SSL.
- Los certificados generados con mkcert son para desarrollo local, no para producción.
- Mantener las reglas del Firewall limitadas al perfil y la red privada.
- No abrir el puerto de Oracle hacia la red si el teléfono solo necesita comunicarse con Spring Boot.
- En producción, utilizar certificados emitidos por una autoridad certificadora reconocida.

## 13. Pruebas y calidad del código

Se incorporaron pruebas automatizadas para validar el comportamiento de los componentes principales y reducir el riesgo de regresiones durante los cambios del sistema.

### Backend

- JUnit 5 para desarrollar y ejecutar pruebas unitarias.
- Mockito para simular dependencias y aislar los componentes bajo prueba.
- Pruebas de controladores, servicios y lógica de negocio, según el componente.

### Frontend

- Pruebas unitarias para validar componentes y funcionalidades de la interfaz.

### Análisis con SonarQube

Se utilizó SonarQube como herramienta de análisis estático para revisar la calidad del código, identificar posibles problemas y consultar métricas del proyecto.

La cobertura de las pruebas del backend se recopiló mediante JaCoCo para que los resultados pudieran utilizarse en el análisis de calidad. SonarQube permitió revisar, entre otros aspectos, la cobertura reportada, mantenibilidad y posibles incidencias detectadas por el análisis.

La ejecución del análisis depende de la configuración del proyecto y de que los reportes de pruebas y cobertura estén generados antes de enviarlos a SonarQube.

## 14. Manejo de documentos y archivos

El sistema utiliza Oracle para almacenar documentos PDF mediante campos BLOB.

El backend administra la recuperación de estos archivos y su posterior utilización en las funcionalidades de consulta y envío por correo electrónico.

En el frontend se integran las respuestas del backend para presentar o descargar los documentos correspondientes.

## 15. Estructura general del sistema

La organización lógica del proyecto contempla los siguientes componentes:

```text
nomina-backoffice/
│
├── backend/
│   ├── controllers/
│   ├── services/
│   ├── repositories/
│   ├── dto/
│   ├── config/
│   │   └── CryptoUtils
│   ├── security/
│   ├── passkey/
│   ├── batch/
│   └── mail/
│
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   ├── routes/
│   │   └── assets/
│   └── public/
│
├── database/
│   ├── packages/
│   ├── procedures/
│   └── scripts/
│
└── android/
    └── app/
```

*Nota: representa la separación lógica de los componentes y no necesariamente las rutas físicas exactas del repositorio.*

## 16. Ejecución del proyecto

### Requisitos

- Java 21.
- Maven.
- Node.js y npm.
- Oracle Database XE.
- Android Studio, para trabajar con la aplicación Android.

### Backend

1. Configurar la conexión con Oracle Database.
2. Verificar que los paquetes, procedimientos y objetos necesarios existan en la base de datos.
3. Configurar las propiedades de conexión del backend.
4. Ejecutar la aplicación Spring Boot desde el entorno de desarrollo o mediante Maven.

### Frontend

1. Acceder al directorio del frontend.
2. Instalar las dependencias con `npm install`.
3. Configurar la dirección del backend en los servicios correspondientes.
4. Iniciar el entorno de desarrollo con `npm run dev`.

### Android

1. Configurar el proyecto de Capacitor.
2. Sincronizar los recursos del frontend.
3. Abrir el proyecto Android mediante Android Studio.
4. Ejecutar la aplicación en un dispositivo compatible.

## 17. Aprendizajes y evolución técnica

El desarrollo de este sistema ha permitido trabajar con distintas tecnologías y prácticas de desarrollo de software.

Entre los principales aprendizajes se encuentran:

- Migración de una aplicación Angular a React.
- Desarrollo de servicios REST con Spring Boot.
- Integración de Java con Oracle mediante MyBatis.
- Implementación de lógica de negocio con PL/SQL.
- Generación y almacenamiento de documentos PDF.
- Automatización de procesos mediante Spring Batch.
- Integración de servicios de correo electrónico.
- Implementación de seguridad con Spring Security.
- Cifrado AES de información de empleados.
- Implementación de autenticación Passkeys mediante WebAuthn.
- Desarrollo de aplicaciones Android con Capacitor.
- Integración entre aplicaciones web, móviles y servicios backend.
- Configuración de comunicación móvil mediante Wi-Fi, Firewall, CORS y HTTPS.
- Desarrollo de pruebas automatizadas y análisis de calidad con SonarQube y JaCoCo.

## 18. Trabajo futuro

El proyecto puede continuar evolucionando mediante mejoras en su arquitectura, seguridad, mantenibilidad y automatización.

Entre las posibles líneas de evolución se encuentran:

- Mejorar la separación de responsabilidades entre módulos.
- Ampliar las pruebas automatizadas.
- Fortalecer los mecanismos de seguridad.
- Optimizar los procesos de generación y envío de recibos.
- Continuar mejorando la experiencia de usuario en web y Android.
- Evaluar una futura migración hacia una arquitectura de microservicios.