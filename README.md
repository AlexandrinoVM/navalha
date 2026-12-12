# Navalha

Aplicativo Android de agendamento para barbearia, escrito em **Kotlin** com **Jetpack Compose**.
O cliente escolhe o serviço, o barbeiro, o dia e o horário, confirma o agendamento e depois
acompanha ou cancela seus horários.

## Funcionalidades

- **Boas-vindas:** entrada com "Agendar agora" ou "Entrar". O login é simulado, não há autenticação real.
- **Início:** próximo agendamento em destaque e catálogo de serviços com busca.
- **Agendamento em etapas:** serviço, barbeiro, dia e horário, confirmação.
- **Meus agendamentos:** lista dos horários marcados e cancelamento com confirmação.
- **Persistência local:** os dados ficam num banco SQLite (Room) no próprio aparelho.

### Regras de negócio

- A barbearia funciona de **terça a sábado, das 09:00 às 19:00**. Domingo e segunda ficam fechados.
- Os horários saem de **30 em 30 minutos**, e o serviço precisa caber até o fechamento.
- É possível agendar nos próximos **21 dias**.
- Não é possível marcar horário no passado nem sobrepor outro agendamento do mesmo barbeiro.
- Catálogo inicial: 7 serviços (corte, barba, degradê, combo corte + barba com 20% de desconto e outros) e 3 barbeiros.

## Arquitetura

Projeto multi-módulo Gradle. As dependências apontam sempre para dentro, em direção ao `model`:

| Módulo | Responsabilidade |
| --- | --- |
| `app` | Activity, navegação, tema e injeção de dependências manual (`AppContainer`) |
| `core:model` | Modelos puros: `Appointment`, `Barber`, `BarberService`, `TimeSlot` |
| `core:data` | Contratos de armazenamento, implementações Room e em memória, catálogo inicial |
| `core:domain` | Casos de uso e políticas (`ShopHours`, `SlotPolicy`), com testes unitários |
| `core:designsystem` | Tema, cores, tipografia, componentes e ilustrações desenhadas em Compose |
| `core:auth` | Reservado para autenticação (ainda sem código) |
| `feature:welcome`, `feature:hub`, `feature:booking`, `feature:appointments` | Uma tela por módulo, com `view`, `viewmodel` e `state` |

## Tecnologias

- Kotlin 2.2, Jetpack Compose (Material 3), Coroutines
- Room 2.8 com KSP, com esquema exportado em `core/data/schemas`
- Android Gradle Plugin 9.3 e Gradle 9.5 (via wrapper)
- `minSdk` 26, `targetSdk` 36, `compileSdk` 37

## Como rodar

**Requisitos:** JDK 21 e Android SDK (a plataforma 37 é baixada pelo Android Studio ou pelo `sdkmanager`).
O jeito mais simples é abrir a pasta no **Android Studio** e rodar o módulo `app` em um emulador ou aparelho.

Pela linha de comando (no Windows use `gradlew.bat` no lugar de `./gradlew`):

```bash
./gradlew :app:assembleDebug            # gera app/build/outputs/apk/debug/app-debug.apk
./gradlew :core:domain:testDebugUnitTest  # roda os testes unitários
```

Na primeira compilação o Gradle baixa as dependências, então é preciso ter internet.

O build **debug** cria o usuário "Cliente Teste" com dois agendamentos de exemplo no primeiro uso.
O build release não cria esses dados.

## Banco MySQL (opcional)

A pasta [`database/`](database) traz um MySQL em Docker, independente do app. Ele ainda **não é usado**
pelo aplicativo, que hoje guarda tudo localmente com Room. Veja o [README do banco](database/README.md).
