# Sistema Bancário em Java

Projeto didático desenvolvido em Java demonstrando conceitos fundamentais de **Programação Orientada a Objetos (POO)**, com foco em **encapsulamento**, **modificadores de acesso** e aplicação de **regras de negócio**.

---

## 🎯 Objetivo

Simular um sistema bancário simples capaz de:
- Cadastrar e manter dados de contas bancárias (titular e número da conta);
- Consultar dados e saldo atual;
- Realizar operações de depósito e saque com proteção contra estados inconsistentes;
- Realizar transferências entre contas (desafio extra);
- Proteger o saldo de manipulações externas indevidas via encapsulamento estrito.

---

## 🧱 Conceitos de POO Aplicados

### 1. Encapsulamento e Modificadores de Acesso
- Todos os atributos da classe `ContaBancaria` (`titular`, `numeroConta`, `saldo`) são declarados como `private`.
- O acesso de leitura aos atributos é feito exclusivamente por métodos `get` (`getTitular()`, `getNumeroConta()`, `getSaldo()`).
- O acesso de escrita controlado é feito via `setTitular()` e `setNumeroConta()`.

### 2. Por que o saldo não possui um `setSaldo()` público?
O saldo de uma conta bancária representa um estado financeiro crítico. Se existisse um `setSaldo(double saldo)`, qualquer parte externa do código poderia alterar o saldo arbitrariamente para qualquer valor (incluindo valores negativos ou sem lastro financeiro), violando o histórico e a consistência contábil.

Por essa razão, o saldo só é modificado por meio de operações de negócio autorizadas:
- `depositar(double valor)`
- `sacar(double valor)`
- `transferir(ContaBancaria destino, double valor)`

---

## 📋 Regras de Negócio Implementadas

| Operação | Regras e Validações |
| :--- | :--- |
| **Titular** | Não pode ser nulo, vazio ou composto apenas por espaços em branco (`isBlank()`). |
| **Número da Conta** | Deve ser estritamente maior que zero (`> 0`). |
| **Depósito** | Valor deve ser positivo e finito (`Double.isFinite(valor) && valor > 0`). Valores `<= 0`, `NaN` ou infinitos são rejeitados. |
| **Saque** | Valor deve ser positivo, finito e não pode ultrapassar o saldo disponível na conta. |
| **Transferência** | Conta de destino não pode ser nula (`null`) nem a própria conta de origem; valor deve ser positivo e finito; conta de origem deve possuir saldo suficiente. |

---

## 📁 Estrutura do Projeto

```text
sistema-bancario/
├── src/
│   ├── dominio/
│   │   └── ContaBancaria.java       # Classe com atributos privados, regras de negócio e validações
│   └── test/
│       └── ContaBancariaTest01.java # Classe executável com testes de fluxo padrão e validações
├── .gitignore
└── README.md
```

---

## 🚀 Como Executar

### Pré-requisitos
- **Java JDK 17** ou superior instalado e configurado no `PATH`.

### Compilação e Execução via Terminal

Abra o terminal na raiz do projeto (`sistema-bancario`):

1. **Compilar os arquivos:**
   ```bash
   javac -encoding UTF-8 -d out src/dominio/ContaBancaria.java src/test/ContaBancariaTest01.java
   ```

2. **Executar a classe de teste:**
   ```bash
   java -Dfile.encoding=UTF-8 -cp out test.ContaBancariaTest01
   ```

---

## 🖥️ Exemplo de Saída

```text
========== CONTA 01 ==========
Titular: Gustavo
Número da conta: 1001
Saldo: R$ 650,00

========== CONTA 02 ==========
Titular: Julia
Número da conta: 1002
Saldo: R$ 500,00

========== TESTES DE VALIDAÇÃO ==========
Erro: valor de depósito inválido. Informe um valor positivo e finito.
Erro: saldo insuficiente para realizar o saque.
Erro: valor de depósito inválido. Informe um valor positivo e finito.
Erro: valor de saque inválido. Informe um valor positivo e finito.
Erro: valor de depósito inválido. Informe um valor positivo e finito.
Erro: valor de depósito inválido. Informe um valor positivo e finito.
Erro: valor de saque inválido. Informe um valor positivo e finito.
Erro: o titular não pode ser nulo, vazio ou conter apenas espaços.
Erro: o número da conta deve ser maior que zero.

========== SALDOS APÓS TESTES INVÁLIDOS ==========
Gustavo: R$ 650,00
Julia: R$ 500,00

========== DESAFIO EXTRA: TRANSFERÊNCIA ==========
Erro: a conta de destino não pode ser nula.
Erro: valor de transferência inválido. Informe um valor positivo e finito.
Erro: valor de transferência inválido. Informe um valor positivo e finito.
Erro: saldo insuficiente para realizar a transferência.
Gustavo: R$ 500,00
Julia: R$ 650,00
```
