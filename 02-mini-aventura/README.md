# Mini aventura 2D em Java

Mini jogo de ação 2D feito em **Java puro** (AWT/Swing, sem motores de jogo): um herói anda por uma arena, dispara projéteis e é perseguido por um inimigo.

![Captura do jogo](screenshot.png)

## Controlos

| Tecla | Ação |
|---|---|
| Setas | Mover o herói |
| Z | Disparar |

## O que o projeto mostra

- **Game loop** a ~60 FPS numa `Thread` própria (`tick()` para a lógica, `render()` para desenhar), com *triple buffering* (`BufferStrategy`).
- **Programação orientada a objetos**: `Player`, `Enemie`, `Bullet` e `Blocks` estendem `Rectangle` e reaproveitam a deteção de colisões.
- **Colisões com o cenário**: `World.isFree()` verifica se a próxima posição interseta alguma parede antes de mover.
- **Animação por sprites**: frames recortados de uma *spritesheet* com `getSubimage()` e trocados a cada 15 ticks.
- **IA simples**: o inimigo persegue o jogador com um fator aleatório, para não ser perfeito.
- **Input** com `KeyListener`.

## Estrutura

```
src/zeldaminiclone/
  Game.java         janela, game loop e teclado
  Player.java       movimento, animação e disparos do herói
  Enemie.java       inimigo que persegue o jogador
  Bullet.java       projétil com tempo de vida
  World.java        paredes da arena e colisões
  Blocks.java       bloco de parede
  Spritesheet.java  carrega e recorta os sprites
res/
  Male.png          herói (5×5 frames de 32×32)
  MaleEnime.png     inimigo
  stone.png         parede
  green.png         relva
```

## Como executar

**Eclipse:** File → Import → Existing Projects into Workspace → escolher esta pasta → executar `Game.java`.

**Linha de comandos (Java 21):**

```bash
javac -d out src/zeldaminiclone/*.java
cp res/*.png out/
java -cp out zeldaminiclone.Game
```

## Gráficos

Todos os sprites são pixel art **desenhada por mim no [Piskel](https://www.piskelapp.com/)**: o herói, o inimigo e os tiles de pedra e relva. Cada folha tem frames de 32×32 organizados em linhas por direção, e o jogo usa a primeira linha (a andar de frente) para a animação.

A primeira versão do jogo usava sprites de um jogo comercial clássico. Troquei-os pelos meus, para o projeto ser 100% original.

## Melhorias que faria a seguir

- Fazer as balas atingirem e eliminarem o inimigo (ainda não há colisão bala–inimigo).
- Adicionar vida, dano e um ecrã de fim de jogo.
- Disparar também para cima e para baixo, e usar as outras linhas das spritesheets para animar o herói em todas as direções.
- Corrigir o nome `Enemie` para `Enemy`.
- Não criar um `Random` novo a cada movimento do inimigo.
