# ⚔️ RPG Battle System

Jogo de batalha para console em **Java puro**, que estou construindo para praticar Programação Orientada a Objetos.

> **Em desenvolvimento:** o combate por turnos ainda não está ligado ao fluxo do jogo.

## O que funciona hoje

- Escolha do idioma: português ou inglês
- Entrada do nome e da classe do jogador
- Sorteio aleatório de um oponente
- Criação do jogador e do oponente com vida e arma próprias de cada classe

A lógica de ataque, dano e defesa já está escrita, mas o programa ainda não a executa.

## Classes

| Classe    | Vida | Arma    | Dano    |
|-----------|------|---------|---------|
| Guerreiro | 150  | Sword   | 30 a 50 |
| Mago      | 110  | Staff   | 25 a 70 |
| Assassino | 90   | Dagger  | 25 a 40 |
| Caçador   | 130  | Handaxe | 40 a 60 |

## O que pratiquei aqui

- **Herança e classes abstratas:** `Character` e `Weapon`
- **Composição:** cada `Character` tem uma `Weapon`
- **Enum:** `CharacterClass`
- **Factory estática:** `PlayerFactory` e `EnemyFactory`
- **Internacionalização:** `ResourceBundle` e `Locale`

## Próximos passos

- [ ] Mostrar nome, classe e vida dos personagens na tela
- [ ] Validar as entradas do jogador
- [ ] Implementar o combate por turnos
- [ ] Dar um comportamento próprio a cada classe (polimorfismo)

## Como executar

Requer **JDK 25 ou superior**.

1. Clone o repositório.
2. Abra a pasta no IntelliJ IDEA.
3. Marque `src/main/resources` como *Resources Root*.
4. Execute a classe `CombatEngine`, no pacote `engine`.