# Orion

**O alerta que chega em alguém.**

🏆 **1º lugar na Global Solution 2026/2 da FIAP** · Tema: CitizenTech

O alerta de enchente já chega ao celular, mas muita gente não consegue sair de casa sozinha. O Orion avisa quem pode ajudar: os vizinhos guardiões de idosos, pessoas acamadas, pessoas com deficiência e crianças sozinhas.

🎥 [Assista ao vídeo do projeto](https://www.youtube.com/watch?v=As6H8yiqOpU)

![Protótipo da sentinela com sensor de nível e Arduino](docs/imagens/prototipo-sentinela.jpeg)

## O problema

Nas enchentes do Rio Grande do Sul, em 2024, 51,4% das vítimas com idade confirmada tinham 60 anos ou mais, segundo levantamento do GZH com dados da Defesa Civil. O alerta oficial não avisa quem pode buscar essas pessoas nem confirma se elas saíram de casa.

## Como funciona

1. **Sentinela:** um sensor mede o nível do córrego e aciona luzes e sirene na rua, mesmo sem internet.
2. **Rede de guardiões:** até dois vizinhos de cada morador recebem no Telegram, por texto e áudio, quem buscar e para onde levar.
3. **Confirmação:** o guardião toca em **Retirei**, e o sistema registra quem já saiu e quem ainda está em casa.

O texto do alerta é montado com os dados do cadastro, **nunca escrito pela IA**. A IA é usada no assistente, que tira dúvidas, indica o abrigo mais próximo e explica o que levar.

![Webchat do assistente Orion](docs/imagens/webchat-orion.jpeg)

## Tecnologias

| Parte | Tecnologias | Pasta |
|---|---|---|
| Chatbot e alertas | Node-RED, Telegram, Groq (LLM e Whisper), Gemini (voz) | [`chatbot`](chatbot) |
| Painel da Defesa Civil | Python | [`python`](python) |
| Regras de negócio | Java, orientação a objetos | [`java`](java) |
| Site | HTML, CSS e JavaScript puros | [`site`](site) |
| Banco de dados | Modelagem no Oracle SQL Developer Data Modeler | [`docs`](docs/modelagem-de-dados.pdf) |
| Sentinela | Arduino e sensor de nível | [foto](docs/imagens/prototipo-sentinela.jpeg) |

## Como executar

**Painel em Python** (3.10 ou superior)
```bash
python python/orion.py
```

**Demonstração em Java** (11 ou superior)
```bash
cd java
javac -encoding UTF-8 -d out src/br/com/orion/entities/*.java src/br/com/orion/main/Main.java
java -cp out br.com.orion.main.Main
```

**Site:** abra `site/index.html` no navegador.

**Chatbot:** siga o passo a passo em [`chatbot/README.md`](chatbot/README.md).

## Modelagem

<details>
<summary>Ver o modelo relacional do banco</summary>

![Modelo lógico relacional com oito tabelas](docs/imagens/modelo-relacional.png)
</details>

<details>
<summary>Ver o diagrama de classes</summary>

![Diagrama de classes do projeto em Java](docs/imagens/diagrama-de-classes.png)
</details>

Documentação: [funcional](docs/documento-funcional.pdf) · [banco de dados](docs/modelagem-de-dados.pdf) · [Java](docs/documentacao-java.pdf) · [Python](docs/documentacao-python.pdf)

## Limitações do protótipo

- As partes em Python e Java demonstram as regras e guardam os dados só enquanto o programa está aberto.
- O banco de dados foi modelado, mas ainda não está conectado às aplicações.
- Os formulários do site ainda não enviam dados.
- Os moradores, ruas e abrigos usados na demonstração são fictícios.

## Equipe Ctrl S

| Integrante | GitHub |
|---|---|
| Anna Júlia de Albuquerque Martins | [@jumartinz](https://github.com/jumartinz) |
| Gabriel Cunha dos Santos | [@BielFiap](https://github.com/BielFiap) |
| Laura Fagundes Pereira | [@Laur3ty](https://github.com/Laur3ty) |
| Paulo Guilherme Sobreira Althaus | [@pulinnh](https://github.com/pulinnh) |

**Minha participação (Paulo):** liderei a equipe, propus a ideia, defini as etapas do desenvolvimento e fiz o chatbot e a parte em Python.

O site também está no [repositório da Laura](https://github.com/Laur3ty/Orion).

## O nome

Orion foi um rottweiler que salvou 37 pessoas em uma única noite, nas enchentes de 1999 na Venezuela.

---

Projeto acadêmico do curso de Análise e Desenvolvimento de Sistemas da FIAP, turma 1TDSPR.
