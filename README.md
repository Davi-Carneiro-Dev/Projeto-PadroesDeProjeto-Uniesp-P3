# RachaConta

Projeto da segunda unidade de Padrões de Projeto • UNIESP

O RachaConta divide uma despesa entre 2 e 100 pessoas. Ao concluir, mostra quanto cada pessoa deve pagar e salva um comprovante de rateio em `comprovantes/`. O arquivo registra a divisão da conta e não confirma pagamentos.

## Como executar

Use o JDK 21. No IntelliJ IDEA, abra a pasta do projeto, selecione o JDK 21, marque `src` como **Sources Root** e execute o método `main` de [Main.java](src/rachaconta/Main.java).

No terminal, a partir da raiz do projeto, com o JDK 21 no PATH, execute

```sh
javac -encoding UTF-8 -d out src/rachaconta/*.java
java -cp out rachaconta.Main
```

Informe a descrição, o total em reais sem separador de milhar, a quantidade de pessoas e o tipo de divisão. Depois, informe os nomes. Na opção 2, informe também o peso inteiro de cada pessoa, entre 1 e 1000. Um peso 2 representa o dobro da participação de um peso 1.

## Exemplo de uso

Ana e Bia dividiram um jantar de R$ 100,00. Ana consumiu uma porção e Bia consumiu duas. Com os pesos 1 e 2, Ana deve R$ 33,33 e Bia deve R$ 66,67.

Para reproduzir esse exemplo no PowerShell após compilar, execute

```powershell
Get-Content exemplo.txt | java -cp out rachaconta.Main
```

Cada execução cria um arquivo de texto com nome único e mostra o caminho no terminal. Os comprovantes ficam fora do Git para preservar os dados das despesas.

## Padrões GoF no código

| Padrão | Implementação | Motivo |
| --- | --- | --- |
| [Strategy](https://refactoring.guru/pt-br/design-patterns/strategy) | [RegraDivisao](src/rachaconta/RegraDivisao.java) define o contrato. [DivisaoIgual](src/rachaconta/DivisaoIgual.java) e [DivisaoPorPeso](src/rachaconta/DivisaoPorPeso.java) implementam os cálculos. | O menu escolhe a estratégia e a passa a `RachaConta.calcular`. O serviço usa a mesma chamada para as duas regras. |
| [Observer](https://refactoring.guru/pt-br/design-patterns/observer) | [RachaConta](src/rachaconta/RachaConta.java) avisa cada [ObservadorRateio](src/rachaconta/ObservadorRateio.java) inscrito. O método `main` registra uma função para o terminal e um [ComprovanteArquivo](src/rachaconta/ComprovanteArquivo.java). | As duas saídas recebem o mesmo [Rateio](src/rachaconta/Rateio.java). É possível adicionar outra saída sem alterar o cálculo. |

## Como os centavos são distribuídos

O programa calcula em centavos inteiros. Na divisão igual, os primeiros participantes recebem um centavo extra até esgotar a sobra. Assim, R$ 100,00 divididos por três resultam em R$ 33,34, R$ 33,33 e R$ 33,33.

Na divisão por peso, cada parcela começa com a parte inteira da sua cota em centavos. Os centavos restantes vão para as maiores partes fracionárias, com desempate pela ordem de cadastro.

## Testes

O [teste automatizado](test/rachaconta/Teste.java) verifica as parcelas, as notificações, a rejeição de total zero e a soma das parcelas para 1000 valores em cada estratégia.

```sh
javac -encoding UTF-8 -d out src/rachaconta/*.java test/rachaconta/*.java
java -cp out rachaconta.Teste
```
