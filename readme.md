
## Como testar:

1. Inicie o Kafka (se ainda não estiver rodando):
   ```bash
   docker-compose up -d
   ```

2. Inicie a aplicação:
   ```bash
   ./mvnw spring-boot:run
   ```

3. Acesse o Swagger UI no navegador:
   ```
   http://localhost:8000/swagger-ui.html
   ```

Após iniciar a aplicação, acesse:

### Swagger UI (Interface Gráfica)
```
http://localhost:8000/swagger-ui.html
```
ou
```
http://localhost:8000/swagger-ui/index.html
```

### API Docs (JSON)
```
http://localhost:8000/api-docs
```



