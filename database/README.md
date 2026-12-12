# Banco MySQL do Navalha

MySQL 8.4 em container, com a tabela `users` criada na primeira subida
(`init/01-schema.sql`).

> **Status:** este banco é opcional e **não é usado pelo app** hoje. O app guarda serviços, barbeiros
> e agendamentos localmente com Room (`core:data`, arquivo `navalha.db`). O schema abaixo ainda
> não cobre agendamentos.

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
Quando houver API, dá para criar uma implementação HTTP dos contratos `IAppointmentStore` e
`ICatalogStore` (em `core:data`) no lugar das versões Room (`RoomAppointmentStore` e
`RoomCatalogStore`), e o restante do app não muda.
