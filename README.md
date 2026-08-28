# Semáforo — versão simples (2 arquivos, sem pacotes)

- `LogicaSemaforo.java` — array de estados, `estadoAtual()`, `avancar()`, com `main()` de teste.
- `Semaforo.java` — janela (JFrame), painel customizado que desenha os 3 círculos (`paintComponent`), botão "Avançar" e `main()` com `SwingUtilities.invokeLater()`.

## Testar só a lógica (sem abrir janela)

```
javac LogicaSemaforo.java
java LogicaSemaforo
```

Deve imprimir: `VERMELHO`, `AMARELO`, `VERDE`, `VERMELHO`.

## Rodar a aplicação completa

```
javac *.java
java Semaforo
```

Abre a janela com os 3 círculos e o botão "Avançar" embaixo.
