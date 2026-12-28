# Validação do laboratório (segunda entrega)

- Java runtime 21; compilação ECJ 3.40.0 com alvo Java 21.
- Spring Boot 3.5.7, Spring Framework 6.2.12, Tomcat 10.1.48.
- A biblioteca foi compilada isoladamente e empacotada como JAR convencional com o seu AutoConfiguration.imports.
- O consumidor foi compilado contra esse JAR, sem acesso às classes-fonte da biblioteca.
- JUnit 5.12.2: **5 testes executados, 5 aprovados, 0 falhas.**
- Os testes integrados iniciaram Spring Boot e Tomcat real numa porta aleatória e realizaram pedidos HTTP.

| Teste | Resultado |
|---|---|
| SaudacaoServiceTest.saudaNome | Aprovado |
| SaudacaoServiceTest.saudaNomeAusente | Aprovado |
| SaudacaoServiceTest.prefixoPersonalizado | Aprovado |
| SaudacaoIntegrationTest.aplicaBibliotecaExternaEConfiguracaoDoConsumidor | Aprovado |
| SaudacaoIntegrationTest.saudaSemNome | Aprovado |

Os POMs e settings XML foram verificados sintacticamente; as coordenadas coincidem e ambos os ZIPs individuais são independentes. O ambiente não dispõe de Maven/javac: a compilação ECJ e a execução JUnit foram reais, mas o ciclo Maven completo e a geração de metadados pelo annotation processor não foram executados. O workflow de publicação e a resolução remota do GitHub Packages precisam ser testados na conta do utilizador. Nenhum pacote foi publicado.

A entrega é código-fonte completo, sem dependências binárias nem credenciais incluídas. Para construir, usar JDK 21 e Maven 3.9+.
