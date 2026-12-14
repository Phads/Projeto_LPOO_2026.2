# Sistema de Logística e Controle da Defesa Civil (SEPDEC)

## 1. Integrantes

-   Filipe de Oliveira Mateus
-   Gilmar Gonçalves de faria
-   Marcos Antonio Lima
-   Pedro Henrique Alves da Silva
-   Rebeca Vitória do Nascimento Silva
-   Vinicius Freitas dos Santos


## 2. Nome do Sistema

**Sistema de Logística e Controle da Defesa Civil (SEPDEC).**

## 3. Descrição do Sistema

O Sistema de Logística e Controle da Defesa Civil (SEPDEC) tem como objetivo auxiliar na organização e no gerenciamento dos recursos e das atividades administrativas da Secretaria Executiva de Proteção e Defesa Civil de Pernambuco.

A aplicação foi desenvolvida para centralizar o controle de visitantes, veículos de visitantes, chaves das salas, viaturas oficiais e manutenções da frota, além de permitir o gerenciamento de usuários e suas respectivas permissões de acesso.


## 4. Funcionalidades do Sistema

### 4.1. Gerenciamento de visitantes

Permitir o cadastro e consulta de visitantes que acessam a SEPDEC.

**Informações registradas:**

-   Nome do visitante;
-   CPF ou RG;
-   Informações relacionadas ao registro da visita;
-   Usuário responsável pelo registro.

### 4.2. Gerenciamento de veículos de visitantes

Permitir o registro e o gerenciamento dos veículos pertencentes aos visitantes.

**Informações registradas:**

-   Modelo do veículo;
-   Cor;
-   Placa.

### 4.3. Gerenciamento de viaturas oficiais

Permitir o cadastro, a consulta, a edição e o controle das viaturas pertencentes à instituição.

**Informações registradas:**

-   Identificador da viatura;
-   Modelo do veículo;
-   Placa;
-   Status da viatura.

**Controle de utilização das viaturas:**

-   Registro da saída da viatura;
-   Identificação do motorista responsável;
-   Registro do destino;
-   Registro da data e hora da saída;
-   Registro do retorno da viatura;
-   Atualização do status conforme sua situação.

Os status utilizados são: Na Base, Em rota e Manutenção.

### 4.4. Controle de chaves das salas

Permitir o cadastro e o gerenciamento das chaves utilizadas nos diferentes ambientes da instituição.

**Informações registradas:**

-   Identificação ou nome da chave;
-   Setor;
-   Status da chave.

**Controle de movimentações:**

-   Identificação do usuário responsável;
-   Registro da data e hora da retirada;
-   Controle da devolução;
-   Atualização automática do status da chave;
-   Restrição da devolução ao usuário responsável pela retirada.

Os status das chaves permitem identificar se estão disponíveis, ocupadas ou perdidas.

### 4.5. Gerenciamento de manutenção das viaturas

Permitir o registro e o acompanhamento dos serviços de manutenção realizados nas viaturas da instituição.

**Informações registradas:**

-   Viatura relacionada à manutenção;
-   Tipo de manutenção;
-   Oficina responsável;
-   Descrição do serviço;
-   Data e hora de entrada;
-   Data e hora de conclusão;
-   Status da manutenção.

### 4.6. Gerenciamento de usuários

Permitir o cadastro, a consulta, a edição e a exclusão dos usuários que terão acesso ao sistema.

**Informações registradas:**

-   Nome;
-   Login;
-   Senha;
-   Perfil de acesso;
-   Status do usuário.

### 4.7. Controle de permissões de acesso

Implementar o controle de acesso às funcionalidades de acordo com o perfil de cada usuário, restringindo a visualização e a utilização das telas conforme as responsabilidades atribuídas.

Os perfis de acesso definidos são:

-   **Administrador (Admin):** possui acesso geral às funcionalidades administrativas do sistema.
-   **Servidor geral:** possui acesso ao módulo de controle de chaves.
-   **Motorista:** possui acesso aos módulos de chaves, viaturas e manutenção.
-   **Recepcionista:** possui acesso ao módulo de portaria.

### 4.8. Geração de relatórios em PDF

O sistema permite a geração de relatórios em formato PDF com informações obtidas diretamente do banco de dados.
Os relatórios contemplam:

-   **Relatório de usuários:** apresenta informações cadastrais, login, perfil de acesso e status dos usuários.
-   **Relatório de chaves:** apresenta a identificação das chaves, setor, status, responsável atual e horário da retirada.
-   **Relatório de viaturas:** apresenta identificação, modelo, placa, motorista responsável, destino e horário de saída.
-   **Relatório de manutenção:** apresenta informações das viaturas,tipo de manutenção, oficina, descrição, datas de entrada e conclusão e status do serviço.

## 5. Tecnologias e Bibliotecas utilizadas

-   **Java:** linguagem utilizada no desenvolvimento da aplicação.
-   **Java Swing:** desenvolvimento das interfaces gráficas.
-   **MySQL:** gerenciamento e armazenamento dos dados.
-   **JDBC:** comunicação entre a aplicação Java e o banco de dados.
-   **OpenPDF:** geração dos relatórios em PDF.
-   **jbcrypt:** criptografia das senhas.
-   **Git e GitHub:** controle de versão e integração do código desenvolvido pela equipe.
-   **Figma:** elaboração do protótipo de baixa fidelidade.

## 6. Organização do Sistema

A aplicação foi estruturada utilizando arquitetura em camadas, separando
as responsabilidades de acordo com suas funções:

-   **Model:** representação das entidades e dos dados do sistema.
-   **View:** desenvolvimento das interfaces gráficas e interação com os usuários.
-   **Controller:** tratamento das operações e aplicação das regras de negócio.
-   **Repository:** comunicação com o banco de dados e execução das operações de persistência.
-   **Exception:** tratamento e apresentação de exceções relacionadas às operações do sistema.
-   **Relatório:** geração e formatação dos documentos PDF.

## 7. Protótipo de Baixa Fidelidade

O protótipo de baixa fidelidade foi elaborado no Figma para representar a estrutura inicial das telas e a organização das funcionalidades do sistema.

Link: [Protótipo de baixa fidelidade --- Projeto de LPOO](https://www.figma.com/design/s2nWixlL8aNHrJUJeKrdex/Prot%C3%B3tipo-de-baixa-fidelidade---Projeto-de-LPOO?node-id=1-250&t=msKzWOsqiJ5kdDAi-1)

## 8. Slide de Apresentação
Link: [SEPDEC - slides (LPOO)](https://docs.google.com/presentation/d/1q4LVrGp_1M2rLHqtSNX6_zOVLKjyHjeZJZodteWMNfg/edit?usp=sharing)

# Como Executar o Sistema (Deploy) — SEPDEC

## 1. Requisitos

* **Java 21** (ou superior) instalado.

* **MySQL** (ex.: XAMPP) rodando na porta padrão `3306` (`usuário: root`, sem senha).

## 2. Configurar o Banco de Dados

1. Inicie o serviço do **MySQL** (pelo painel do XAMPP ou serviço do Windows).

2. **Criar a conexão no gerenciador (MySQL Workbench / DBeaver):**

   * Clique em **Nova Conexão** (`+`).

   * **Nome da Conexão:** `SEPDEC Local` (opcional).

   * **Hostname / Host:** `localhost` (ou `127.0.0.1`).

   * **Porta:** `3306`.

   * **Usuário (Username):** `root`.

   * **Senha (Password):** *(deixe em branco)*.

   * Clique em **Testar Conexão** e depois em **OK / Salvar**.

3. **Importar o banco:**

   * Abra a conexão criada

   * Vá na opção de **Importar / Executar Script SQL**, selecione o arquivo **`sepdec_base.sql`** (incluso nesta pasta) e execute.
     *(O script já cria o banco `sepdec_base`, as tabelas, o usuário do sistema.).*

## 3. Executar o Sistema

1. Extraia todos os arquivos deste `.zip` na mesma pasta (mantenha a pasta **`tessdata`** ao lado do arquivo `.jar` para a leitura de câmera/OCR funcionar).

2. Dê um duplo clique no arquivo **`Executar_Sistema.bat`** (ou rode no terminal: `java -jar projeto-lpoo-0.0.1-SNAPSHOT.jar`).

## 4. Login Inicial

* **Usuário:** *(admin)*

* **Senha:** *(12345678)*
