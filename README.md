# Java Real Time SSE

Este projeto demonstra um fluxo de notificações em tempo real usando Spring Boot, Server-Sent Events (SSE) e Redis Pub/Sub.

## Desenho da solução

![Diagrama de arquitetura](/readme/arquitetura.gif)

## O que faz

A aplicação possui:

- um canal Redis para publicar mensagens;
- uma rota para publicar mensagens no Redis;
- clientes SSE conectados à rota de notificações que ficam escutando as mensagens publicadas e as enviam em tempo real para o navegador.

## Arquitetura

O fluxo funciona assim:

1. Um cliente envia uma mensagem para a rota de publicação.
2. O backend publica essa mensagem no canal Redis configurado.
3. Um listener Redis escuta esse canal em segundo plano.
4. Os clientes SSE conectados à rota de notificações recebem a mensagem e a enviam ao navegador via SSE.

## Endpoints

### Publicar mensagem no Redis

- Método: POST
- URL: http://localhost:8080/api/publisher/redis

Body JSON:

```json
{
  "mensagem": "Olá, mundo!"
}
```

Exemplo com curl:

```bash
curl -X POST http://localhost:8080/api/publisher/redis \
  -H "Content-Type: application/json" \
  -d '{"mensagem":"Olá, mundo!"}'
```

### Escutar notificações via SSE

- Método: GET
- URL: http://localhost:8080/api/stream/redis
- Produces: text/event-stream

Esse endpoint mantém a conexão SSE aberta e envia as mensagens recebidas do Redis para os clientes conectados.

## Como executar

1. Tenha o Redis rodando localmente.
2. Configure as propriedades do Redis em `src/main/resources/application.properties`.
3. Na raiz do projeto, execute:

No Windows:

```bash
./mvnw.cmd spring-boot:run
```

Ou em ambientes Unix-like:

```bash
./mvnw spring-boot:run
```

A aplicação ficará disponível em:

- http://localhost:8080

## Como testar

1. Inicie a aplicação.
2. Abra a página `index.html` no navegador ou conecte-se ao endpoint SSE.
3. Envie uma mensagem para a rota de publicação.
4. A mensagem deve aparecer no cliente conectado em tempo real.

## Estrutura principal

- `src/main/java/com/stefano/java_real_time_sse/controller/SseController.java` — expõe as rotas de publicação e consumo SSE.
- `src/main/java/com/stefano/java_real_time_sse/config/RedisListener.java` — inicia o listener do canal Redis.
- `src/main/java/com/stefano/java_real_time_sse/config/RedisSubscriber.java` — recebe mensagens do Redis e as repassa aos emitters SSE.
- `src/main/java/com/stefano/java_real_time_sse/service/RedisPublisherService.java` — publica mensagens no canal Redis.
- `src/main/java/com/stefano/java_real_time_sse/config/RedisConfig.java` — configura a conexão com o Redis.
- `index.html` — cliente em navegador que consome o stream SSE.

## Resultado final

![Demostação java real time com SSE](/readme/Demo-projeto-java-real-time-com-SSE.gif)