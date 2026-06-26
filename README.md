# SP-notification-service

Microservicio de notificaciones del proyecto **SportHub**, encargado del envío de correos electrónicos a los usuarios del sistema.

Actualmente este servicio permite enviar notificaciones por correo utilizando SMTP de Gmail y es consumido por otros microservicios mediante peticiones HTTP.

---

# 📖 Tabla de Contenidos

- Descripción
- Responsabilidades
- Tecnologías
- Requisitos Previos
- Configuración
- Variables de Entorno
- Instalación
- Ejecución
- Endpoint
- Flujo de Funcionamiento
- Estructura del Proyecto
- Manejo de Errores
- Buenas Prácticas
- Autor

---

# 📝 Descripción

El microservicio **SP-notification-service** tiene como objetivo centralizar el envío de correos electrónicos dentro del ecosistema SportHub.

Su responsabilidad principal es desacoplar el proceso de envío de notificaciones de la lógica de negocio de los demás microservicios.

Actualmente permite:

- Envío de correos electrónicos.
- Integración mediante HTTP con otros microservicios.
- Configuración mediante variables de entorno.

---

# 📌 Responsabilidades

Este servicio es responsable de:

- Recibir solicitudes de envío de correo.
- Construir el mensaje de correo electrónico.
- Enviar el correo utilizando Gmail SMTP.
- Centralizar la lógica de notificaciones del sistema.

---

# 🚀 Tecnologías

- Java 17
- Spring Boot
- Spring Mail
- Lombok
- Gradle
- Gmail SMTP

---

# 📋 Requisitos Previos

Antes de ejecutar el proyecto debes tener instalado:

- Java JDK 17
- Gradle
- Una cuenta de Gmail
- Contraseña de aplicación (App Password) de Google

---

# ⚙ Configuración

Clonar el repositorio:

```bash
git clone https://github.com/Jhonmario8/SP-notification-service.git

cd SP-notification-service
```

---

# 🔐 Variables de Entorno

El proyecto utiliza las siguientes variables de entorno:

| Variable | Descripción |
|----------|-------------|
| SP_APP_PASSWORD | Contraseña de aplicación generada por Google |
| SP_EMAIL_FROM | Correo electrónico desde el cual se enviarán las notificaciones |

Ejemplo:

```properties
SP_APP_PASSWORD=abcdefghijklmnop
SP_EMAIL_FROM=sporthub.project@gmail.com
```

> **Importante:** La contraseña utilizada corresponde a una **App Password** generada desde la configuración de seguridad de Google, no a la contraseña normal de la cuenta.

---

# ▶️ Ejecución

Ejecutar el proyecto:

```bash
./gradlew bootRun
```

o

```bash
gradlew bootRun
```

También puede ejecutarse directamente desde IntelliJ IDEA ejecutando la clase principal:

```
SpNotificationServiceApplication
```

El servicio estará disponible en:

```
http://localhost:8082
```

---

# 🌐 Endpoint

## Enviar correo electrónico

```
POST /email/send
```

Descripción:

Recibe la información necesaria para enviar un correo electrónico.

Ejemplo de solicitud:

```json
{
    "to": "usuario@gmail.com",
    "subject": "Reserva Confirmada",
    "text": "Tu reserva fue creada correctamente."
}
```

Respuesta:

```
200 OK
```

---

# 📧 Flujo de Funcionamiento

El flujo básico del servicio es el siguiente:

1. Otro microservicio realiza una petición HTTP al endpoint `/email/send`.
2. El controlador recibe la solicitud.
3. Se construye el mensaje utilizando `SimpleMailMessage`.
4. Spring Mail establece conexión con Gmail SMTP.
5. El correo es enviado al destinatario.

---

# 📂 Estructura del Proyecto

```text
src
│
├── main
│   ├── java
│   │
│   └── com.sp.notificationservice
│       ├── EmailController
│       ├── EmailService
│       ├── NotificationConstants
│       └── SpNotificationServiceApplication
│
└── resources
    └── application.yml
```

---

# ❌ Manejo de Errores

Durante el envío de correos pueden presentarse errores relacionados con la autenticación SMTP o problemas de conexión.

Algunos códigos HTTP utilizados por el servicio son:

| Código | Descripción |
|---------|-------------|
| 400 | Bad Request |
| 500 | Internal Server Error |

En caso de credenciales inválidas de Gmail se lanzará una excepción de autenticación (`MailAuthenticationException`).

---

# 🧪 Pruebas

Para ejecutar las pruebas:

```bash
./gradlew test
```

---

# ✅ Buenas Prácticas Implementadas

- Configuración mediante variables de entorno.
- Separación entre controlador y servicio.
- Uso de Spring Mail para el envío de correos.
- No almacenar credenciales sensibles dentro del código.
- Centralización del envío de notificaciones.

---

# 🔗 Integración

Este microservicio está diseñado para ser consumido por otros servicios del ecosistema SportHub, como:

- SP-auth-service
- SP-reservation-service

De esta manera, la lógica de negocio permanece desacoplada del mecanismo de envío de correos.

---

# 👨‍💻 Autor

**Jhon Mario**

GitHub:

https://github.com/Jhonmario8

Repositorio:

https://github.com/Jhonmario8/SP-notification-service