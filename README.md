# RabbitMQ Demo - Spring Boot

## 🐳 Levantar RabbitMQ con Docker

```bash
docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management
```

* `5672` → conexión de las aplicaciones (producer/consumer)
* `15672` → consola web RabbitMQ
  URL: [http://localhost:15672](http://localhost:15672)
  Usuario / Password: guest / guest

---

## 🚀 Microservicios

* `rabbitmq-producer-service` → publica mensajes en RabbitMQ
* `rabbitmq-consumer-service` → recibe mensajes de RabbitMQ

---

## 🔹 Configuración básica (`application.yml`)

```yaml
spring:
  rabbitmq:
    host: localhost
    port: 5672
    username: guest
    password: guest
```

---

## 🔹 Flujo end-to-end

1️⃣ Levantar **consumer-service**

```bash
cd rabbitmq-consumer-service
./mvnw spring-boot:run
```

2️⃣ Levantar **producer-service**

```bash
cd rabbitmq-producer-service
./mvnw spring-boot:run
```

3️⃣ Enviar un mensaje (Postman / curl)

```bash
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: text/plain" \
  -d "Pedido123"
```

---

## 🔹 Resultado esperado

En la consola de `rabbitmq-consumer-service`:

```
Mensaje recibido de RabbitMQ: Pedido123
```

Esto confirma que RabbitMQ está funcionando correctamente y el flujo end-to-end está completo.

---

## 🔹 Concepto clave

```
Producer → Exchange → Queue → Consumer
```

* **Producer** → envía mensaje
* **Exchange** → decide qué colas reciben el mensaje
* **Queue** → almacena mensajes
* **Consumer** → procesa mensajes

---

## 🔹 Detener RabbitMQ

```bash
docker stop rabbitmq && docker rm rabbitmq
```

---

## 🧠 Nota de aprendizaje

* RabbitMQ es excelente para work queues y microservicios desacoplados.
* Diferencia clave con Kafka: los mensajes desaparecen al ser consumidos.
* Este ejemplo sirve para aprender mensajería simple antes de pasar a flujos más complejos o eventos con Kafka.
