# Banco MySQL do Navalha

MySQL 8.4 em container, com a tabela `users` criada na primeira subida
(`init/01-schema.sql`, mesmo formato do modelo `User` do app).

## Subir

```bash
cd database
cp .env.example .env      # no Windows: copy .env.example .env
# edite as senhas no .env
docker compose up -d --build
docker compose ps         # espere o status "healthy"
```

## Acessar

```bash
docker exec -it navalha-mysql mysql -u navalha -p navalha
```

De fora do container: `localhost:3306`, usuário/senha do `.env`.

## Parar / apagar

```bash
docker compose down        # para, mantém os dados (volume navalha-mysql-data)
docker compose down -v     # para e APAGA os dados
```

Os scripts de `init/` só rodam com o volume vazio. Mudou o schema? `down -v` e suba de novo.

## Observação

O app Android não conecta direto no MySQL: o caminho certo é app → API → banco.
Quando houver API, troque o `InMemoryUserStore` (core:data) por um `HttpUserStore`
que implementa o mesmo `IUserStore`; o resto do app não muda.
