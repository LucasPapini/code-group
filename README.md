# Projeto Group

## Descrição
Este é um projeto Spring Boot para gerenciamento de projetos, membros e alocações. Permite criar, atualizar, listar e gerenciar projetos, membros da equipe e suas alocações em projetos específicos.

## Tecnologias Utilizadas
- **Java 17**
- **Spring Boot 3.5.12**
- **Spring Data JPA** para persistência de dados
- **Spring Web** para APIs REST
- **H2 Database** como banco de dados em memória (para testes)
- **Jakarta Validation** para validação de dados
- **Hibernate Validator** para validação
- **SpringDoc OpenAPI** para documentação da API
- **Maven** para gerenciamento de dependências

## Estrutura do Projeto
O projeto segue a arquitetura em camadas típica de aplicações Spring Boot:

```
src/main/java/br/com/code/group/
├── Startup.java                    # Classe principal da aplicação
├── client/                         # Clientes para integrações externas
│   └── MembroClient.java
├── config/                         # Configurações da aplicação
│   ├── OpenApiConfig.java          # Configuração do OpenAPI/Swagger
│   └── RestTemplateConfig.java     # Configuração do RestTemplate
├── controller/                     # Controladores REST
│   ├── AlocacaoProjetoMembroController.java
│   ├── MembroController.java
│   ├── ProjetoController.java
│   ├── docs/                       # Documentação dos endpoints
│   └── handlers/                   # Tratamento de exceções
│       └── ControllerExceptionHandler.java
├── dto/                            # Data Transfer Objects
│   ├── AlocacaoCreateRequestDTO.java
│   ├── AlocacaoEncerrarRequestDTO.java
│   ├── AlocacaoResponseDTO.java
│   ├── CustomError.java
│   ├── FieldMessage.java
│   ├── MembroCreateRequestDTO.java
│   ├── MembroResponseDTO.java
│   ├── ProjetoCreateRequestDTO.java
│   ├── ProjetoListResponseDTO.java
│   ├── ProjetoResponseDTO.java
│   ├── ProjetoStatusUpdateRequestDTO.java
│   ├── ProjetoUpdateRequestDTO.java
│   ├── ValidationError.java
│   └── ...
├── entity/                         # Entidades JPA
│   ├── AlocacaoProjetoMembro.java
│   ├── Membro.java
│   ├── Projeto.java
│   └── enums/                      # Enums utilizados
│       ├── AtribuicaoMembro.java
│       ├── ClassificacaoRisco.java
│       └── StatusProjeto.java
├── repository/                     # Repositórios JPA
│   ├── AlocacaoProjetoMembroRepository.java
│   ├── MembroRepository.java
│   └── ProjetoRepository.java
└── service/                        # Camada de serviço (lógica de negócio)
    ├── AlocacaoProjetoMembroService.java
    ├── MembroService.java
    ├── ProjetoService.java
    └── exceptions/                  # Exceções customizadas
        └── BusinessException.java
```

## Modelo de Dados

### Projeto
- **id**: Identificador único
- **nome**: Nome do projeto
- **dataInicio**: Data de início
- **previsaoTermino**: Previsão de término
- **dataRealTermino**: Data real de término
- **orcamentoTotal**: Orçamento total (BigDecimal)
- **descricao**: Descrição do projeto
- **status**: Status do projeto (enum: EM_ANALISE, ANALISE_REALIZADA, ANALISE_APROVADA, INICIADO, PLANEJADO, EM_ANDAMENTO, ENCERRADO, CANCELADO)
- **gerenteResponsavel**: Membro responsável (relacionamento Many-to-One)
- **alocacoes**: Lista de alocações (relacionamento One-to-Many)

### Membro
- **id**: Identificador único
- **nome**: Nome do membro
- **atribuicao**: Atribuição do membro (enum)

### AlocacaoProjetoMembro
- Liga membros a projetos com datas de início e fim

## Fluxos de Negócio

### Gerenciamento de Projetos
1. **Criação**: Novos projetos são criados com informações básicas e gerente responsável
2. **Atualização**: Projetos podem ser atualizados (nome, datas, orçamento, descrição)
3. **Mudança de Status**: Status do projeto pode ser alterado via endpoint PATCH
4. **Exclusão**: Projetos só podem ser excluídos se não estiverem em status INICIADO, EM_ANDAMENTO ou ENCERRADO

### Gerenciamento de Membros
1. **Cadastro**: Novos membros são cadastrados com nome e atribuição

### Alocações
1. **Criação**: Membros são alocados em projetos específicos
2. **Encerramento**: Alocações podem ser encerradas com data de fim

## Como Executar

### Pré-requisitos
- Java 17 instalado
- Maven instalado

### Execução
1. Clone o repositório
2. Navegue até o diretório do projeto
3. Execute: `mvn spring-boot:run`
4. A aplicação estará rodando em `http://localhost:8080`

### Perfil Ativo
Por padrão, o perfil `test` está ativo, utilizando H2 como banco de dados em memória.

## Endpoints da API

### Projetos
- `GET /projetos` - Lista todos os projetos (paginado)
- `GET /projetos/{id}` - Busca projeto por ID
- `POST /projetos` - Cria novo projeto
- `PUT /projetos/{id}` - Atualiza projeto
- `DELETE /projetos/{id}` - Exclui projeto
- `PATCH /projetos/{id}/status` - Atualiza status do projeto

### Membros
- `POST /membros` - Cria novo membro

### Alocações
- `GET /projetos/{projetoId}/alocacoes` - Lista alocações do projeto
- `GET /projetos/{projetoId}/alocacoes/{id}` - Busca alocação por ID
- `POST /projetos/{projetoId}/alocacoes` - Cria nova alocação
- `PATCH /projetos/{projetoId}/alocacoes/{id}/encerrar` - Encerra alocação

## Documentação da API
A documentação completa da API está disponível via Swagger UI em:
`http://localhost:8080/swagger-ui.html`

## Testes
Execute os testes com: `mvn test`

## Configurações
As configurações estão no arquivo `application.properties`:
- Nome da aplicação: `group`
- Perfil ativo: `test`
- JPA: open-in-view desabilitado
- Configurações de segurança (client-id, client-secret, JWT duration)
- CORS origins

## Tratamento de Erros
A aplicação possui tratamento global de exceções via `ControllerExceptionHandler`, retornando respostas padronizadas para validações e erros de negócio.

## Logs
A aplicação utiliza SLF4J com Logback para logging, com logs informativos nos controllers.</content>
<parameter name="filePath">c:/Users/Papini/Desktop/group/README.md