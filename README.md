Gerenciamento de Leilões

Este é um minisistema desenvolvido em Java para gerenciar leilões, itens, participantes e lances via terminal. O foco do projeto é demonstrar a lógica de negócios e persistência de dados utilizando manipulação de arquivos `.txt`.

## 🚀 Funcionalidades

O sistema é dividido em quatro módulos principais:

* **Participantes**: Cadastro e listagem de usuários interessados.
* **Leilões**: Registro, agendamento de início e finalização de eventos de leilão.
* **Itens**: Gerenciamento de bens a serem leiloados, vinculação a leilões específicos e processo de arremate.
* **Lances**: Registro de lances em tempo real, vinculando participantes a itens específicos.

## 🛠️ Tecnologias e Conceitos Utilizados

* **Java**: Linguagem base do projeto.
* **IO Streams**: Uso de `BufferedReader` e `BufferedWriter` para salvar e ler dados em arquivos de texto.
* **Java Time API**: Manipulação rigorosa de `LocalDate` e `LocalTime` para agendamentos.
* **POO (Programação Orientada a Objetos)**: Implementação de herança, encapsulamento e associações entre classes (ex: um Lance possui um Participante e um Item).

## 📂 Estrutura de Arquivos

O sistema persiste os dados nos seguintes arquivos locais:
* `participantes.txt`: Dados dos usuários cadastrados.
* `leilao.txt`: Registro de eventos de leilão e seus status.
* `itens_leilao.txt`: Lista de bens vinculados aos leilões.
* `lances.txt`: Histórico de todos os lances efetuados.

## 🏁 Como Executar

1.  Certifique-se de ter o **JDK 11 ou superior** instalado.
2.  Compile o projeto:
    ```bash
    javac *.java
    ```
3.  Execute a classe principal:
    ```bash
    java App
    ```

## 📝 Exemplo de Uso

Ao iniciar o sistema, você encontrará o menu principal:
1. Cadastre um Participante (Menu 1).
2. Registre um Leilão (Menu 2).
3. Adicione Itens a esse Leilão (Menu 3).
4. Inicie o Leilão para começar a registrar Lances (Menu 4).
