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

### 9.1. Cifrado de datos de empleados con CryptoUtils

Se creó una configuración denominada `CryptoUtils`, encargada de realizar el cifrado de los datos de los empleados mediante el algoritmo **AES (Advanced Encryption Standard)**.

Esta funcionalidad agrega una capa de protección a la información personal administrada por el sistema.

**Funcionamiento:**

- `CryptoUtils` centraliza la funcionalidad de cifrado.
- Se utiliza AES para cifrar los datos de los empleados.
- Al realizar consultas a los endpoints desde Postman, la información protegida se devuelve cifrada en las respuestas JSON.
- Se realizaron pruebas mediante Postman para verificar que los datos de los empleados se reciben cifrados.

Con esta implementación, las consultas realizadas al backend no muestran en texto legible los datos que se encuentran protegidos mediante el mecanismo de cifrado.

### 9.2. Autenticación mediante Passkeys (WebAuthn)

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

## 12. Pruebas y calidad del código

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

## 13. Manejo de documentos y archivos

El sistema utiliza Oracle para almacenar documentos PDF mediante campos BLOB.

El backend administra la recuperación de estos archivos y su posterior utilización en las funcionalidades de consulta y envío por correo electrónico.

En el frontend se integran las respuestas del backend para presentar o descargar los documentos correspondientes.

## 14. Estructura general del sistema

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

## 15. Ejecución del proyecto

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

## 16. Aprendizajes y evolución técnica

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

## 17. Trabajo futuro

El proyecto puede continuar evolucionando mediante mejoras en su arquitectura, seguridad, mantenibilidad y automatización.

Entre las posibles líneas de evolución se encuentran:

- Mejorar la separación de responsabilidades entre módulos.
- Ampliar las pruebas automatizadas.
- Fortalecer los mecanismos de seguridad.
- Optimizar los procesos de generación y envío de recibos.
- Continuar mejorando la experiencia de usuario en web y Android.
- Evaluar una futura migración hacia una arquitectura de microservicios.