# bradesco-hbtn-mockito

Exercício com **Mockito** e **JUnit 5**.

## Estrutura
- `0/src/main/java/mockito/ServicoMatematico.java` — interface
- `0/src/main/java/mockito/ServicoMatematicoImpl.java` — implementação simples de soma
- `0/src/main/java/mockito/Calculadora.java` — usa `ServicoMatematico`
- `0/src/test/java/mockito/CalculadoraTest.java` — teste com Mockito (mock de serviço)
- `0/pom.xml` — dependências: mockito-core, mockito-junit-jupiter, junit-jupiter-api/engine

## Rodar testes
```bash
mvn -q -f 0/pom.xml test
