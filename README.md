# Formulário JSON

Aplicativo desktop em Java Swing para cadastrar informações de contato e curso. Cada envio é acrescentado a um arquivo JSON local.

## Requisitos

- Java 17 ou superior
- Maven

## Como executar

1. Importe o projeto no IntelliJ IDEA, Eclipse ou VS Code como um projeto Maven.
2. Aguarde a resolução da dependência Gson.
3. Execute o método `main` da classe `br.com.formulariojson.FormularioFrame`.

Para compilar pelo terminal, execute `mvn compile` na pasta do projeto.

## Uso

Preencha nome e e-mail, selecione um turno e, se quiser, informe telefone, curso e observações. O telefone, quando preenchido, deve conter DDD e 10 ou 11 dígitos. O formulário valida os campos e mostra a orientação na própria janela.

Ao gravar, o aplicativo acrescenta o registro ao arquivo `formulario.json` no diretório de trabalho usado para iniciar o programa. O arquivo é criado no primeiro cadastro, usa UTF-8 e é escrito por substituição atômica para reduzir o risco de corrupção durante uma gravação. Se já houver registros válidos, eles são preservados.

O arquivo `formulario.json` é dado local e está excluído do Git pelo `.gitignore`.

## Estrutura

- `src/main/java/br/com/formulariojson/FormularioFrame.java`: janela e interação com o usuário.
- `src/main/java/br/com/formulariojson/RegistroFormulario.java`: modelo dos dados gravados.
- `src/main/java/br/com/formulariojson/RepositorioRegistros.java`: leitura e gravação do JSON.
- `pom.xml`: configuração Maven e dependência Gson.

## Compilar

```bash
mvn clean compile
```
