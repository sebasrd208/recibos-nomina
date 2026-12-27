# Nómina Backoffice

Sistema de gestión de nómina desarrollado con Java, Spring Boot, Oracle Database y React. Permite administrar usuarios, consultar información de nómina, generar recibos en PDF, gestionar documentos y automatizar el envío de comprobantes por correo electrónico. También cuenta con una aplicación móvil Android integrada mediante Capacitor.

El proyecto evolucionó desde una implementación inicial con Angular hasta una arquitectura basada en React, conservando el backend empresarial y la lógica de negocio implementada mediante procedimientos almacenados de Oracle.

---

## 1. Objetivo del proyecto

Desarrollar un sistema de nómina que integre:

- Administración de usuarios y control de acceso.
- Consulta y gestión de información de nómina.
- Generación y visualización de recibos en PDF.
- Almacenamiento de documentos en Oracle Database.
- Envío individual y masivo de recibos por correo electrónico.
- Automatización de procesos mediante Spring Batch.
- Acceso desde computadoras y dispositivos Android.
- Autenticación tradicional y autenticación mediante Passkeys.

El objetivo también ha sido aplicar tecnologías y prácticas utilizadas en entornos empresariales, manteniendo separadas las responsabilidades del frontend, backend y base de datos.

## 2. Arquitectura general

El sistema utiliza una arquitectura distribuida en tres componentes principales:

```text
                  NÓMINA BACKOFFICE
                         |
             +-----------+-----------+
             |                       |
         FRONTEND                 ANDROID
             |                       |
          React                  Capacitor
          Vite                   Android
             |                       |
             +-----------+-----------+
                         |
                     REST API
                         |
                   SPRING BOOT
                         |
          +--------------+--------------+
          |              |              |
      Security        Services        Batch
          |              |              |
          +--------------+--------------+
                         |
                       MyBatis
                         |
                   ORACLE DATABASE
                         |
                  Paquetes PL/SQL
                         |
                Procedimientos almacenados
```

### Frontend

La interfaz se encarga de la interacción con el usuario, navegación, formularios, consulta de información y consumo de servicios REST.

### Backend

Spring Boot concentra las reglas de negocio, autenticación, autorización, generación de documentos, procesamiento de nómina y comunicación con Oracle.

### Base de datos

Oracle XE almacena la información del sistema. La lógica de negocio y las operaciones de acceso a datos se apoyan en paquetes PL/SQL y procedimientos almacenados.

## 3. Tecnologías utilizadas

### Backend

| Tecnología | Utilización |
|---|---|
| Java 21 | Lenguaje principal del backend. |
| Spring Boot 4.0.2 | Framework principal. |
| Spring Framework | Inyección de dependencias y estructura de la aplicación. |
| Spring Security | Autenticación y autorización. |
| Spring Batch | Procesamiento de tareas y envíos programados. |
| Spring Mail | Integración con el servicio de correo electrónico. |
| MyBatis 4.0.1 | Comunicación entre Java y Oracle. |
| OpenPDF 2.0.3 | Generación de documentos PDF. |
| JUnit 5 | Pruebas unitarias. |
| Mockito | Simulación de dependencias durante las pruebas. |

### Frontend

| Tecnología | Utilización |
|---|---|
| React | Construcción de la interfaz. |
| JavaScript | Lógica de interacción. |
| Vite | Servidor de desarrollo y compilación. |
| React Router | Navegación entre vistas. |
| Axios | Consumo de servicios REST. |
| Tailwind CSS | Diseño y estilos responsivos. |

### Base de datos

- Oracle Database XE.
- SQL.
- PL/SQL.
- Paquetes de base de datos.
- Procedimientos almacenados.
- Cursores `SYS_REFCURSOR`.
- Almacenamiento de documentos mediante BLOB.

### Aplicación móvil

- Capacitor.
- Android.
- Integración con los servicios REST del backend.
- Configuración de permisos de red.
- Protección de pantalla mediante `FLAG_SECURE`.

## 4. Migración de Angular a React

Una de las principales etapas del proyecto fue la migración del frontend original desarrollado en Angular hacia React.

La migración buscó conservar la funcionalidad existente y adaptar la organización de la aplicación al nuevo framework.

Entre los elementos migrados se encuentran:

- Servicios de comunicación con el backend.
- Autenticación de usuarios.
- Navegación entre módulos.
- Consumo de endpoints mediante Axios.
- Formularios y componentes de interfaz.
- Consulta y visualización de documentos.
- Integración con el sistema de nómina.

También se incorporó Tailwind CSS para mejorar la presentación de la interfaz y facilitar su adaptación a diferentes tamaños de pantalla.

La navegación cuenta con un menú lateral adaptable y un menú hamburguesa para dispositivos con pantallas pequeñas.

## 5. Funcionalidades principales

### 5.1 Administración de usuarios

El sistema contempla usuarios con diferentes niveles de acceso.

Roles utilizados:

- `USER`
- `ADMIN`

La administración de usuarios se integra con Spring Security y las operaciones correspondientes en Oracle.

### 5.2 Gestión de nómina

El backend centraliza las operaciones relacionadas con la consulta y procesamiento de información de nómina.

La comunicación con Oracle se realiza mediante MyBatis, utilizando procedimientos almacenados para ejecutar las operaciones correspondientes.

Entre las operaciones contempladas se encuentran:

- Consulta de información de empleados.
- Consulta de información de compañías.
- Recuperación de información para los documentos de nómina.
- Obtención de información necesaria para calcular los importes correspondientes.
- Recuperación de datos para generar los recibos.

La lógica de negocio relacionada con los cálculos se encuentra implementada en PL/SQL.

### 5.3 Gestión de documentos

El sistema permite consultar y administrar documentos relacionados con los empleados.

Se utilizan procedimientos almacenados para realizar operaciones como:

- Consultar documentos.
- Consultar el estado de los documentos.
- Obtener documentos asociados a un empleado.
- Registrar documentos.
- Actualizar información y estados.

Los estados de los documentos utilizan valores numéricos para representar las diferentes etapas del proceso.

### 5.4 Generación de recibos PDF

La generación de documentos se implementa en el backend mediante OpenPDF.

Los documentos generados se pueden almacenar en Oracle mediante columnas BLOB.

Para facilitar su transferencia entre el backend y el frontend, se utiliza la representación Base64 de los archivos cuando corresponde.

El sistema contempla:

- Generación de recibos PDF.
- Consulta de documentos almacenados.
- Recuperación de archivos.
- Visualización de documentos desde la computadora.
- Visualización de documentos desde Android.

### 5.5 Envío de recibos por correo electrónico

Se incorporó Spring Mail para permitir el envío de recibos mediante correo electrónico.

El sistema contempla dos modalidades:

**Envío individual**

Permite procesar el envío de un documento correspondiente a un empleado.

**Envío masivo**

Permite procesar varios envíos como parte de una operación automatizada.

El backend administra el procesamiento y la comunicación con el servicio de correo.

### 5.6 Procesamiento programado con Spring Batch

Se incorporó Spring Batch para trabajar con procesos de envío que no necesitan ejecutarse directamente durante una interacción individual del usuario.

Se contemplan operaciones para:

- Programar el envío de un recibo.
- Programar envíos masivos.
- Procesar tareas pendientes.
- Consultar y actualizar estados de procesamiento.

Entre las rutas utilizadas se encuentran:

- `/programar-envio`
- `/programar-masivo`

También se incorporó programación de tareas para automatizar la ejecución de los procesos.

## 6. Aplicación Android mediante Capacitor

El sistema se adaptó para ejecutarse como aplicación Android utilizando Capacitor.

Esto permite reutilizar el frontend desarrollado con React y conectarlo con el backend existente.

La aplicación móvil consume los mismos servicios REST que utiliza la versión web.

### Integración de red

Durante la integración se trabajó en:

- Configuración de Capacitor.
- Comunicación entre Android y Spring Boot.
- Conexión mediante la dirección IP de la computadora dentro de la red local.
- Configuración de CORS.
- Permisos de acceso a Internet.
- Configuración del tráfico de red para el entorno de desarrollo.
- Comunicación con el backend mediante el puerto configurado.

### Protección de pantalla

Se incorporó `FLAG_SECURE` en Android para impedir las capturas de pantalla y la grabación de pantalla en las vistas protegidas.

Esta medida agrega una capa de protección para la información que se visualiza desde el dispositivo móvil.

## 7. Autenticación mediante Passkeys

Se incorporó un mecanismo de autenticación mediante Passkeys utilizando WebAuthn y Spring Security.

La finalidad es permitir que los usuarios puedan autenticarse mediante credenciales criptográficas asociadas a sus dispositivos, además del mecanismo tradicional de usuario y contraseña.

### Tecnologías y componentes

- WebAuthn.
- Spring Security.
- React.
- JavaScript.
- API de credenciales del navegador (`navigator.credentials`).
- Oracle Database.
- Credenciales de plataforma como Windows Hello y Google Password Manager.

### Registro de Passkeys

El proceso contempla:

1. Solicitar al backend las opciones de registro.
2. Preparar los datos binarios requeridos por WebAuthn.
3. Invocar `navigator.credentials.create()`.
4. Obtener la credencial generada por el autenticador.
5. Preparar la información de registro.
6. Enviar la credencial al backend.
7. Persistir la información necesaria en Oracle.

### Autenticación con Passkeys

El proceso de autenticación contempla:

1. Solicitar las opciones de autenticación al backend.
2. Recuperar las credenciales asociadas al usuario.
3. Preparar el desafío y las credenciales permitidas.
4. Invocar `navigator.credentials.get()`.
5. Obtener la respuesta criptográfica del autenticador.
6. Enviar la respuesta al backend.
7. Validar la autenticación mediante Spring Security.

### Almacenamiento

Se utilizan tablas específicas para administrar las identidades y credenciales Passkey:

- `TA_PASSKEY_USUARIOS`
- `TA_PASSKEY_CREDENCIALES`

La clave privada permanece bajo el control del autenticador. El sistema conserva en Oracle los datos públicos y de identificación necesarios para verificar las autenticaciones.

También se implementaron operaciones para consultar, registrar, actualizar y eliminar credenciales.

### Compatibilidad entre dispositivos

Se trabajó con dos escenarios:

- Windows Hello para registrar y utilizar una credencial desde la computadora.
- Google Password Manager para registrar y utilizar una credencial desde Android y otros dispositivos compatibles.

Se comprobó que un mismo usuario puede conservar varias credenciales y que estas pueden utilizarse desde los dispositivos correspondientes.

## 8. Acceso a Oracle mediante MyBatis

La comunicación con Oracle se realiza mediante MyBatis.

Se utiliza una capa de mapeo que permite ejecutar procedimientos almacenados y recuperar los resultados mediante parámetros de entrada y salida.

Entre los elementos utilizados se encuentran:

- Parámetros `IN`.
- Cursores `SYS_REFCURSOR`.
- Mapeo de resultados hacia DTO.
- Procedimientos almacenados.
- Paquetes PL/SQL.

Esta implementación permite mantener separada la lógica de acceso a datos de los servicios de negocio desarrollados en Java.

También facilita centralizar operaciones y validaciones directamente en Oracle.

## 9. Pruebas

El proyecto contempla pruebas utilizando JUnit 5 y Mockito.

Se trabaja con pruebas para verificar:

- Comportamiento de servicios.
- Lógica de negocio.
- Validaciones.
- Respuestas de las operaciones.
- Comportamiento de componentes del backend.

También se han realizado verificaciones de los servicios REST y pruebas funcionales de los flujos de autenticación, documentos y Passkeys.

## 10. Organización lógica del sistema

El proyecto separa sus responsabilidades de la siguiente manera:

```text
NOMINA-BACKOFFICE
│
├── FRONTEND
│   ├── React
│   ├── Vite
│   ├── Components
│   ├── Pages
│   ├── Services
│   ├── Routes
│   └── Styles
│
├── BACKEND
│   ├── Controllers
│   ├── Services
│   ├── DTO
│   ├── Security
│   ├── Repositories / Mappers
│   ├── Batch
│   └── Configuration
│
├── DATABASE
│   ├── Tables
│   ├── Packages
│   └── Stored Procedures
│
└── ANDROID
    ├── Capacitor
    └── Android Native Configuration
```

La estructura representa la separación funcional de los componentes, no necesariamente los nombres exactos de todos los directorios del repositorio.

## 11. Ejecución del proyecto

### Requisitos

- Java 21.
- Maven.
- Node.js y npm.
- Oracle Database XE.
- Android Studio, para trabajar con la aplicación Android.
- Configuración de correo electrónico para habilitar los envíos.

### Backend

Desde el directorio del backend:

```bash
mvn clean install
```

Posteriormente, iniciar la aplicación Spring Boot desde el entorno de desarrollo o mediante Maven:

```bash
mvn spring-boot:run
```

Es necesario configurar previamente la conexión a Oracle y los parámetros de los servicios externos utilizados por el sistema.

### Frontend

Desde el directorio del frontend:

```bash
npm install
```

Iniciar el servidor de desarrollo:

```bash
npm run dev
```

El frontend debe apuntar a la dirección del backend correspondiente al entorno de ejecución.

### Android

La aplicación móvil utiliza Capacitor para integrar el frontend con el proyecto Android.

La configuración y compilación se realizan desde el proyecto móvil mediante las herramientas de Android y Capacitor.

## 12. Consideraciones de seguridad

El sistema incorpora diferentes medidas para proteger la información:

- Autenticación y autorización mediante Spring Security.
- Separación de roles `USER` y `ADMIN`.
- Validación de autenticaciones mediante Passkeys.
- Uso de credenciales criptográficas WebAuthn.
- Control de acceso a servicios REST.
- Protección de pantalla mediante `FLAG_SECURE` en Android.
- Configuración de comunicación entre frontend y backend.
- Almacenamiento de información de credenciales en Oracle.

Las configuraciones de red y los certificados utilizados durante el desarrollo deben adecuarse antes de cualquier despliegue en producción.

## 13. Evolución del proyecto

Nómina Backoffice ha evolucionado mediante distintas etapas:

1. Desarrollo inicial del sistema utilizando Angular.
2. Implementación del backend con Spring Boot.
3. Integración con Oracle XE y procedimientos almacenados PL/SQL.
4. Incorporación de MyBatis para el acceso a datos.
5. Implementación de autenticación y control de roles.
6. Desarrollo de generación y consulta de recibos PDF.
7. Integración del envío de documentos por correo electrónico.
8. Incorporación de procesamiento programado mediante Spring Batch.
9. Migración del frontend de Angular a React.
10. Adaptación de la interfaz para dispositivos móviles.
11. Integración de Capacitor para generar la aplicación Android.
12. Implementación de protección contra capturas de pantalla.
13. Incorporación de autenticación mediante Passkeys y WebAuthn.
14. Pruebas de registro y autenticación con Windows Hello y Google Password Manager.

## 14. Estado y alcance

El proyecto cuenta con una implementación funcional de sus principales componentes y ha evolucionado mediante pruebas e integración de tecnologías adicionales.

La ejecución en producción requiere completar y verificar las configuraciones específicas del entorno de despliegue, certificados HTTPS, credenciales externas, disponibilidad de Oracle, correo electrónico y demás servicios necesarios.

---

## Autoría y propósito

Nómina Backoffice es un proyecto de desarrollo orientado a integrar tecnologías del ecosistema Java y JavaScript en una solución de gestión de nómina.

Su desarrollo ha permitido trabajar con arquitectura backend, integración de bases de datos empresariales, procedimientos almacenados, procesamiento automatizado, generación documental, aplicaciones móviles y mecanismos modernos de autenticación.

**Tecnologías principales:** Java, Spring Boot, Spring Security, Spring Batch, MyBatis, Oracle PL/SQL, React, Vite, Axios, Tailwind CSS, Capacitor y Android.