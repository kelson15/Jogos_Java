# Primeiro jogo em Java (2020): em desenvolvimento

O meu primeiro projeto de jogo, feito em 2020 com Java puro (AWT/Swing). Ficou por terminar, mas a base está lá: game loop, sistema de entidades e uma personagem animada com sprites desenhados por mim.

![Captura](screenshot.png)

## O que já funciona

- **Game loop com delta time**: corre a 60 ticks por segundo, independentemente da velocidade do computador, e mostra os FPS na consola.
- **Renderização em duas fases**: o jogo é desenhado numa imagem de 480×320 e depois ampliado 3× para a janela, o que mantém o pixel art nítido.
- **Arquitetura com entidades**: uma classe base `Entity` (posição, tamanho, sprite, `tick()` e `render()`) e uma lista de entidades que o jogo atualiza e desenha. O `Player` estende `Entity`.
- **Movimento com setas ou WASD**, com animação de 5 frames para a direita e 5 para a esquerda.
- **Spritesheet própria** (`Malepaint.png`), desenhada no Piskel: 4 linhas de animação da personagem e uma linha com relva, pedra, munições, escudo e kit médico.

## Estrutura

```
src/com/kcraftstudios/
  main/Game.java              janela, game loop, teclado
  entities/Entity.java        classe base das entidades
  entities/Player.java        movimento e animação do jogador
  graficos/Spritesheet.java   carrega a folha e recorta sprites
res/Malepaint.png
```

## Correções feitas ao publicar

- Os arrays de animação tinham 5 posições, mas o ciclo preenchia 6. O jogo rebentava ao arrancar com `ArrayIndexOutOfBoundsException`.
- A animação para a esquerda começava em x = 32 e saía fora da imagem. Passou a começar em x = 0.
- O chão verde liso foi trocado pelo tile de relva da própria spritesheet.

## O que faltava fazer

- Usar as linhas 3 e 4 da spritesheet para animar a personagem de costas (a andar para cima).
- Colisões com paredes de pedra e um mapa.
- Itens apanháveis (munições, escudo, kit médico) e inimigos.

A continuação destas ideias está no projeto [02-mini-aventura](../02-mini-aventura), que já tem colisões, inimigo e disparos.

## Como executar

```bash
javac -d out $(find src -name "*.java")
cp res/*.png out/
java -cp out com.kcraftstudios.main.Game
```
