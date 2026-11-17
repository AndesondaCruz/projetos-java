# Exercícios da Faculdade

Exercícios resolvidos durante o curso de Bacharelado em Tecnologia da Informação na UFERSA, organizados por disciplina e linguagem.

Este repositório reúne o histórico de dois repositórios anteriores (`Exerc-cio-de-ED2` e `projetos-java`). Os commits originais foram preservados.

## Estrutura

```
exercicios-faculdade
├── estruturas-de-dados-2   exercícios em C (vetores e laços)
└── java                    exercícios em Java, um pacote por exercício
```

---

## Estruturas de Dados 2 (C)

| Arquivo | Exercício |
| --- | --- |
| `q01.c` | Hello World |
| `q02.c` | Soma de dois números lidos do teclado |
| `q03.c` | Média dos elementos de um vetor |
| `q04.c` | Maior elemento de um vetor |
| `q05.c` | Vetor impresso em ordem inversa |
| `q06.c` | Contagem de números pares em um vetor |
| `q07.c` | Menor elemento de um vetor |

Para compilar e executar um exercício:

```bash
gcc -Wall estruturas-de-dados-2/q03.c -o q03
./q03
```

---

## Java

Cada pasta é um pacote com um ou mais arquivos `.java`.

| Tema | Pacotes |
| --- | --- |
| Entrada, saída e tipos primitivos | `boasvindas`, `tiposprimitivos`, `areaquadrado`, `conversorgraus`, `mediareal`, `cdu`, `angulo`, `horasistema`, `crescimentopopulacional` |
| Operadores e condicionais | `operador`, `funcao`, `estruturascondicionais`, `intervalo`, `menor`, `maioridade`, `mediafrequencia`, `sistemadegestaodemedias`, `calendario`, `naipe`, `loja`, `validacaodecartao`, `planocartesiano` |
| Laços de repetição | `loop`, `main`, `megasena`, `numerosperfeitos`, `numerosdearmstrong` |
| Métodos | `funcoes` |
| Recursão | `fatorialrecursivo`, `fibonacci`, `mdc`, `primorecursivo`, `polinomiorecursivo`, `recursiva`, `sistema` |
| Orientação a objetos | `aulaclass`, `elevador`, `triangulo` |
| Interface gráfica (Swing) | `jframejanela` |

Para compilar e executar um exercício, a partir da pasta `java/`:

```bash
cd java
javac -d out fatorialrecursivo/*.java
java -cp out fatorialrecursivo.FatorialRecursivo
```

A pasta `out/` recebe os arquivos `.class` gerados e não é versionada.

---

## Autor

**Andeson da Cruz de Almeida** · [GitHub](https://github.com/AndesondaCruz) · [LinkedIn](https://www.linkedin.com/in/andeson-almeida-dev/)
