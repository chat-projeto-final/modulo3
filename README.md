# 🧮 Calculadora de Operações Matemáticas com Kafka

Aplicação Spring Boot que processa operações matemáticas consumindo mensagens de um tópico Kafka. O projeto utiliza Spring Cloud Stream e GraalVM Native Image para criar uma aplicação leve e eficiente.

## 🚀 Tecnologias Utilizadas

### Backend
- **Java 21** - Linguagem de programação
- **Spring Boot 3.5.8** - Framework principal
- **Spring Cloud Stream 2025.0.0** - Abstração para sistemas de mensageria
- **Spring Cloud Function** - Modelo de programação funcional
- **Spring Kafka** - Integração com Apache Kafka
- **Maven** - Gerenciador de dependências

### Infraestrutura
- **Apache Kafka 7.5.0** - Sistema de mensageria distribuída
- **Apache Zookeeper 7.5.0** - Coordenação de serviços do Kafka
- **Kafbat UI** - Interface web para gerenciar e monitorar o Kafka
- **Docker & Docker Compose** - Containerização e orquestração
- **GraalVM Native Image 23** - Compilação nativa da aplicação

## 📊 Modelo de Mensagens

### Entrada (Input)

As mensagens consumidas do tópico `math-topic` devem seguir o formato JSON abaixo:

**DTO: `MathInputDto`**

```json
{
  "number1": 10.5,
  "number2": 5.2,
  "operation": "+"
}
```

**Campos:**
- `number1` (double): Primeiro número da operação
- `number2` (double): Segundo número da operação
- `operation` (String): Operador matemático

**Operações suportadas:**
- `+` - Adição
- `-` - Subtração
- `*` - Multiplicação
- `/` - Divisão

### Saída (Output)

O resultado é exibido no console da aplicação no seguinte formato:

```
=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
RESULT: 10.500000 + 5.200000 = 15.70000
=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
```

### Exemplos de Mensagens

**Adição:**
```json
{
  "number1": 100,
  "number2": 50,
  "operation": "+"
}
```

**Subtração:**
```json
{
  "number1": 75.5,
  "number2": 25.5,
  "operation": "-"
}
```

**Multiplicação:**
```json
{
  "number1": 12,
  "number2": 8,
  "operation": "*"
}
```

**Divisão:**
```json
{
  "number1": 100,
  "number2": 4,
  "operation": "/"
}
```

## 📦 Pré-requisitos

Antes de começar, certifique-se de ter instalado:

- **Git** - Para clonar o repositório
- **Docker** - Para executar os containers
- **Docker Compose** - Para orquestrar os serviços

## 🔧 Como Rodar o Projeto

### Passo 1: Clonar o Repositório

```bash
git clone https://github.com/chat-projeto-final/modulo3
cd modulo3
```

### Passo 2: Iniciar os Serviços com Docker Compose

O projeto utiliza Docker Compose para orquestrar todos os serviços necessários:

```bash
docker compose up --build
```

Este comando irá:

1. **Construir a imagem da aplicação Lambda**
   - Utiliza multi-stage build com GraalVM
   - Compila a aplicação como Native Image
   - Cria uma imagem otimizada com Distroless

2. **Iniciar o Zookeeper** (porta 2181)
   - Gerenciador de configuração do Kafka

3. **Iniciar o Kafka** (porta 9092)
   - Broker de mensagens
   - Criará automaticamente o tópico `math-topic`

4. **Iniciar a aplicação Lambda**
   - Consumidor que processa as operações matemáticas
   - Conecta-se ao Kafka na porta interna 29092

5. **Iniciar o Kafbat-UI** (porta 8080)
   - Interface web para gerenciar o Kafka
   - Acesse em: http://localhost:8080

### Passo 3: Verificar se os Serviços Estão Rodando

Verifique os logs para confirmar que todos os serviços estão funcionando:

```bash
docker compose logs -f
```

Você deverá ver mensagens indicando que:
- O Kafka está pronto para aceitar conexões
- A aplicação Lambda conectou-se ao Kafka
- O tópico `math-topic` foi criado automaticamente

## 🧪 Como Testar

### Usando o Kafka-UI

O Kafka-UI (Kafbat) é a forma mais fácil de testar a aplicação:

1. **Acesse o Kafka-UI** no navegador:
   ```
   http://localhost:8080
   ```

2. **Navegue até o cluster `math-cluster`**

3. **Acesse a seção "Topics"** e selecione `math-topic`

4. **Clique em "Produce Message"**

5. **Envie uma mensagem JSON** com o seguinte formato:
   ```json
   {
     "number1": 50,
     "number2": 10,
     "operation": "+"
   }
   ```

6. **Acompanhe os logs da aplicação** para ver o resultado:
   ```bash
   docker compose logs -f lambda
   ```
