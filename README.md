# DevStore — Sistema de Gestão de Estoque e Vendas

**Aluno:** Leisson Withar Souza e Silva
**Matrícula:** 18357
**Disciplina:** Programação Orientada a Objetos I — Projeto Integrador N2

E-commerce fictícia de eletroeletrônicos e vestuário. O sistema gerencia estoque,
mapeia o galpão, ordena produtos, aplica regras de preço e promoção, valida
operações com exceções próprias e guarda os dados em arquivo de texto.

## Como executar

Requisito: JDK 11 ou superior.

No VS Code: instale a extensão "Extension Pack for Java", abra o arquivo
`PrincipalDevStore.java` e clique em **Run** acima do método `main`.

Pelo terminal (PowerShell), na raiz do projeto:

```
mkdir out
javac -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
java -cp out br.com.devstore.main.PrincipalDevStore
```

Execute sempre a partir da raiz do projeto, para que o arquivo
`dados/estoque_devstore.txt` seja criado no lugar certo.

## Estrutura de pacotes

```
src/br/com/devstore/
├── model/        Produto (abstrata), Eletronico, Vestuario
├── interfaces/   Vendavel, Promocional
├── service/      GerenciadorEstoque, GerenciadorEstoqueVetor, GalpaoEstoque, OrdenadorEstoque
├── repository/   PersistenciaArquivo
├── exception/    EstoqueEsgotadoException, CodigoInvalidoException
└── main/         PrincipalDevStore
dados/estoque_devstore.txt   (gerado automaticamente)
```

## Progresso dos módulos

| Módulo | Tema | Onde está |
| --- | --- | --- |
| 01 | Vestuario e busca linear em vetor | Vestuario, GerenciadorEstoqueVetor |
| 02 | Matriz 2D do galpão | GalpaoEstoque |
| 03 | Bubble Sort e Selection Sort | OrdenadorEstoque |
| 04 | Polimorfismo e instanceof | calcularPrecoFinal(), opção 11 do menu |
| 05 | Classe abstrata e interfaces | Produto, Vendavel, Promocional |
| 06 | ArrayList | GerenciadorEstoque |
| 07 | Exceções personalizadas | pacote exception e try-catch no menu |
| 08 | Persistência com Java I/O | PersistenciaArquivo |
| 09 | Integração final | PrincipalDevStore e este README |

## Regras de negócio

- **Eletrônico:** preço final = base + 15% de imposto + 1% da base por mês de garantia acima de 12. Cupom máximo de 20%. Voltagem 110 ou 220.
- **Vestuário:** preço final = base menos o desconto promocional. Tamanho P, M ou G. Cupom máximo de 50%.
- **Validações:** código positivo, nome não vazio, preço e quantidade não negativos.
- **Persistência:** o estoque é salvo a cada alteração e lido ao iniciar o programa.

## Capturas de tela

### Menu principal
![Menu principal](prints/menu.png)

### Cadastro de produto
![Cadastro](prints/cadastro.png)

### Listagem do estoque
![Listagem](prints/listagem.png)

### Ordenação por preço (Bubble Sort)
![Ordenação](prints/ordenacao.png)

### Mapa do galpão
![Galpão](prints/galpao.png)

### Erro tratado (código duplicado)
![Erro tratado](prints/erro.png)