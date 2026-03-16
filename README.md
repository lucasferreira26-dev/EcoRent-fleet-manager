# 🏎️ EcoRent - Sistema de Gestão de Frota Compartilhada

O **EcoRent** é um sistema de gerenciamento de locação de veículos sustentáveis (carros elétricos, drones e patinetes). Este projeto foi desenvolvido para consolidar conhecimentos em **Programação Orientada a Objetos (POO)** e tratamento de exceções em Java.

---

## 🚀 Tecnologias Utilizadas

* **Linguagem:** Java 21
* **Paradigma:** Orientação a Objetos
* **Estrutura:** Maven/Standard Java Project

## 🏗️ Arquitetura e Conceitos de POO

O projeto foi desenhado focando na extensibilidade e manutenção, utilizando os seguintes pilares:

* **Abstração:** Classe mãe `Veiculo` definindo o esqueleto comum a todos os transportes.
* **Herança:** Especializações para `CarroEletrico`, `DroneEntrega` e `Patinete`.
* **Polimorfismo:** Sobrescrita de métodos (`realizarViagem` e `calcularValorCorrida`) onde cada veículo aplica sua própria regra de consumo e tarifa.
* **Interfaces:**
    * `Locacao`: Garante que o objeto tenha métodos de disponibilidade e aluguel.
    * `Manutencao`: Define o contrato para verificação de bateria e estado mecânico.
* **Encapsulamento:** Atributos privados com acesso controlado via Getters e Setters, garantindo a integridade dos dados.
* **Tratamento de Exceções:** Implementação de exceções customizadas para erros de negócio, como `BateriaCriticaException` e `CapacidadeExcedidaException`.

---

## 🛠️ Funcionalidades

- [x] **Cadastro de Usuários:** Registro simples de clientes.
- [x] **Gestão de Frota:** Controle de bateria, manutenção e disponibilidade.
- [x] **Cálculo Dinâmico:**
  - **Carros:** Cobrança por KM.
  - **Drones:** Cobrança por peso da carga + distância.
  - **Patinetes:** Cobrança por tempo de uso.
- [x] **Validação de Segurança:** Impede locações de veículos sem bateria ou em manutenção.
