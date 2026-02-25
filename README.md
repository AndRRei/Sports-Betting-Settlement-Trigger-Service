# Sports Betting Settlement Trigger Service (Kafka + Mock RocketMQ)

Implements:
- POST API -> publish EventOutcome to Kafka topic `event-outcomes`
- Kafka consumer -> finds matching OPEN bets in H2
- RocketMQ producer (mocked) -> logs + publishes to in-app bus
- RocketMQ consumer (mocked) -> polls + logs settlement

## Prerequisites
- Java 17
- Maven
- Docker + Docker Compose

## Run Kafka
``bash docker compose up -d`

## H2 Console
- http://localhost:8080/h2


## Publish an event outcome
curl -X POST http://localhost:8080/event-outcomes \
-H "Content-Type: application/json" \
-d '{"eventId":"E1","eventName":"Match 1","eventWinnerId":"W1"}'