# 🎮 Sudoku — DIO (Terminal)

Projeto desenvolvido como parte do desafio da **Digital Innovation One (DIO)**.  
Jogo de Sudoku completo rodando no **terminal**, com arquitetura orientada a objetos.

---

## 🗂️ Estrutura do Projeto

```
src/
├── Main.java                        ← Ponto de entrada
├── interfaces/
│   ├── Validatable.java             ← Contrato de validação
│   └── Printable.java               ← Contrato de exibição no terminal
├── model/
│   ├── Cell.java                    ← Célula individual (Encapsulamento)
│   ├── Board.java                   ← Tabuleiro 9x9 (implements Validatable)
│   ├── GameStatus.java              ← Enum de estados do jogo
│   └── SudokuNumber.java            ← Enum de valores válidos (1-9)
├── view/
│   ├── BoardView.java               ← Renderização do tabuleiro (implements Printable)
│   └── MenuView.java                ← Renderização dos menus (implements Printable)
└── controller/
    ├── GameController.java          ← Loop principal e ações do jogador
    └── InputParser.java             ← Parser dos argumentos de linha de comando
```

---

## 🧩 Conceitos de POO aplicados

| Conceito            | Onde é usado                                               |
|---------------------|------------------------------------------------------------|
| **Herança**         | Subclasses de `Difficulty` (Easy, Medium, Hard)            |
| **Polimorfismo**    | `GameStatus` enum, `Validatable.isComplete()`              |
| **Classes Abstratas** | `Difficulty` — define contrato de níveis               |
| **Interfaces**      | `Validatable` (Board), `Printable` (BoardView, MenuView)   |
| **Encapsulamento**  | `Cell`, `Board`, `InputParser`, `GameController`           |
| **Enum**            | `GameStatus`, `SudokuNumber`                               |

---

## ▶️ Como compilar e executar

### 1. Compilar
```bash
mkdir -p out
javac -d out -sourcepath src $(find src -name "*.java")
```

### 2. Executar com os argumentos da DIO
```bash
java -cp out Main \
  0,0;4,false 1,0;7,false 2,0;9,true 3,0;5,false 4,0;8,true 5,0;6,true 6,0;2,true 7,0;3,false 8,0;1,false \
  0,1;1,false 1,1;3,true 2,1;5,false 3,1;4,false 4,1;7,true 5,1;2,false 6,1;8,false 7,1;9,true 8,1;6,true \
  0,2;2,false 1,2;6,true 2,2;8,false 3,2;9,false 4,2;1,true 5,2;3,false 6,2;7,false 7,2;4,false 8,2;5,true \
  0,3;5,true 1,3;1,false 2,3;3,true 3,3;7,false 4,3;6,false 5,3;4,false 6,3;9,false 7,3;8,true 8,3;2,false \
  0,4;8,false 1,4;9,true 2,4;7,false 3,4;1,true 4,4;2,true 5,4;5,true 6,4;3,false 7,4;6,true 8,4;4,false \
  0,5;6,false 1,5;4,true 2,5;2,false 3,5;3,false 4,5;9,false 5,5;8,false 6,5;1,true 7,5;5,false 8,5;7,true \
  0,6;7,true 1,6;5,false 2,6;4,false 3,6;2,false 4,6;3,true 5,6;9,false 6,6;6,false 7,6;1,true 8,6;8,false \
  0,7;9,true 1,7;8,true 2,7;1,false 3,7;6,false 4,7;4,true 5,7;7,false 6,7;5,false 7,7;2,true 8,7;3,false \
  0,8;3,false 1,8;2,false 2,8;6,true 3,8;8,true 4,8;5,true 5,8;1,false 6,8;4,true 7,8;7,false 8,8;9,false
```

---

## 🕹️ Opções do Menu

| Opção | Ação                        |
|-------|-----------------------------|
| `1`   | Iniciar novo jogo           |
| `2`   | Inserir número              |
| `3`   | Remover número              |
| `4`   | Verificar status            |
| `5`   | Visualizar tabuleiro        |
| `6`   | Limpar tabuleiro            |
| `7`   | Finalizar jogo              |
| `0`   | Sair                        |

---

## 🎨 Legenda de cores no terminal

| Cor        | Significado                      |
|------------|----------------------------------|
| 🟡 Amarelo | Célula fixa (dada pelo puzzle)   |
| 🟢 Verde   | Número correto inserido          |
| 🔵 Ciano   | Número inserido (pendente check) |

---

## 📌 Formato dos argumentos

Cada argumento segue o padrão:
```
col,row;value,fixed
```
- `col` — coluna (0 a 8)
- `row` — linha (0 a 8)
- `value` — valor da célula (1 a 9)
- `fixed` — `true` se a célula é fixa (não editável)

---

## 🔗 Referências

- Repositório original DIO: https://github.com/digitalinnovationone/sudoku
- Branch com interface gráfica: https://github.com/digitalinnovationone/sudoku/tree/ui
# sudoku
