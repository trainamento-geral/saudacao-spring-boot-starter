# SGUL Saudação — Spring Boot Starter

Biblioteca didáctica independente em Java 21, Spring Boot 3.5.7 e Maven. Disponibiliza o serviço SaudacaoService como bean automático e permite configurar o prefixo no consumidor.

**Coordenadas Maven:** ao.sgul.libs:saudacao-spring-boot-starter:1.0.0

## 1. Executar localmente

Requisitos: JDK 21 e Maven 3.9+. Confirmar java -version e mvn -version. Importar esta pasta como Existing Maven Projects no Eclipse/STS ou Maven no IntelliJ.

```bash
mvn clean install
```

O artefacto JAR normal é gerado em target/saudacao-spring-boot-starter-1.0.0.jar e instalado em ~/.m2/repository. Não executar a biblioteca como aplicação: não tem método main, servidor nem controller.

## 2. Publicar no GitHub com Actions (recomendado)

Criar um repositório vazio, preferencialmente privado, na conta autorizada: saudacao-spring-boot-starter. Colocar o conteúdo desta pasta (incluindo .github) na raiz do repositório.

```bash
git init
git add .
git commit -m "feat: biblioteca de saudacao"
git branch -M main
git remote add origin https://github.com/OWNER/saudacao-spring-boot-starter.git
git push -u origin main
```

Substituir OWNER pelo teu utilizador ou organização. Se já houver remoto, conferir git remote -v antes de alterar. Em GitHub, Actions > Publicar biblioteca Maven > Run workflow. A conta/repositório tem de permitir GitHub Packages e Actions. O workflow existente activa o perfil Maven github, configura destino e usa GITHUB_TOKEN com packages:write.

Consultar a secção Packages e confirmar a versão antes de mudar o consumidor. A versão 1.0.0 não deve ser publicada duas vezes; para uma nova release, incrementar versão no POM e criar a tag correspondente (a tag não altera o POM).

## 3. Publicação manual (alternativa)

Criar PAT classic com write:packages e acesso ao repositório; autorizar SSO se exigido pela organização. Em PowerShell:

```powershell
$env:PACKAGES_REPOSITORY = "owner/saudacao-spring-boot-starter"
$env:GITHUB_USERNAME = "teu-utilizador"
$token = Read-Host "Token GitHub" -AsSecureString
$env:GITHUB_PACKAGES_TOKEN = [System.Net.NetworkCredential]::new("", $token).Password
mvn -s settings.example.xml -Pgithub clean deploy
Remove-Item Env:GITHUB_PACKAGES_TOKEN
```

OWNER deve estar em minúsculas no endpoint Maven. O settings.example.xml contém referências a variáveis, nenhum segredo. Se já tens um settings.xml corporativo, acrescentar apenas o server github ao existente, mantendo mirrors/proxies, e executar sem -s. Não versionar tokens nem ficheiros com credenciais.

## 4. Consumir a biblioteca

No POM de qualquer projecto Spring Boot compatível:

```xml
<dependency>
    <groupId>ao.sgul.libs</groupId>
    <artifactId>saudacao-spring-boot-starter</artifactId>
    <version>1.0.0</version>
</dependency>
```

Se remota, adicionar também o repositório https://maven.pkg.github.com/owner/saudacao-spring-boot-starter, id github, e autenticação de leitura via Maven settings.xml (PAT classic read:packages com acesso ao pacote). O bean SaudacaoService é descoberto por AutoConfiguration.imports. Injectá-lo no construtor e chamar saudar(nome).

O consumidor pode alterar o application.yml:
```yaml
sgul:
  saudacao:
    prefixo: "Bom dia"
```

## 5. Limites

Exemplo didáctico, sem dependência de Spring MVC, JPA ou base de dados. Gestão da versão e credenciais é responsabilidade do operador. Ainda não publicado no GitHub. Não mover configurações obrigatórias de aplicação para dentro da biblioteca.
