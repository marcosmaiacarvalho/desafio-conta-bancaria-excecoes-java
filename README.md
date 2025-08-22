# 🛡️ Desafio - Simulação de Conta Bancária com Tratamento de Exceções

Uma aplicação de console em Java que simula as operações básicas de uma conta bancária (depósito e saque), com um foco intenso na robustez e no tratamento de erros para proteger as regras de negócio.

Este projeto foi desenvolvido para praticar a criação e o tratamento de exceções personalizadas, um pilar fundamental para a construção de software seguro e confiável.

## 📌 Conceitos Aplicados

-   **Tratamento de Exceções (`try-catch`):** A aplicação captura e trata de forma elegante os erros de negócio (ex: saldo insuficiente) que podem ocorrer durante uma operação de saque.
-   **Exceções Personalizadas:** Foi criada uma exceção `BusinessException` (herdando de `RuntimeException`) para representar violações das regras de negócio de forma semântica.
-   **Programação Defensiva:** O método `withdraw()` utiliza validações no seu início para garantir que as operações só sejam executadas se todas as condições forem satisfeitas.
-   **Encapsulamento e Gestão de Estado:** A classe `Account` é mutável (o seu saldo muda), mas essa mutação é controlada através de métodos (`deposit`, `withdraw`), e não de `setters` públicos, protegendo a integridade do objeto.
-   **Clean Code:** O método `main` foi refatorado, extraindo-se a lógica de criação da conta para um método auxiliar (`createAccount`) para aumentar a legibilidade.

## 🤖 Metodologia e Ferramentas de Apoio

Este projeto foi desenvolvido com um foco intenso em boas práticas. Para potencializar os estudos, a IA Gemini (Google) foi utilizada como uma mentora para:

-   **Revisão de Código:** Discutir e refinar a lógica e o design das classes.
-   **Geração de Documentação:** Auxiliar na criação de um `README.md` claro e profissional.
-   **Sugestão de Boas Práticas:** Fornecer ideias para mensagens de commit e comentários de código.