# Assistente Orion (chatbot)

Fluxo em **Node-RED** que conversa por texto e voz no Telegram, atende por uma página de chat e avisa os guardiões quando o nível da água chega em ALERTA.

## Arquivos

| Arquivo | O que é |
|---|---|
| `fluxo-orion.json` | Fluxo principal: Telegram, webchat, IA, voz e alerta aos guardiões |
| `fluxo-sentinela-arduino.json` | Leitura do sensor pela porta USB (opcional) |
| `prompt-orion.txt` | Prompt do assistente: 5 intenções, 5 entidades e regras de resposta |

## Como executar

1. Instale o [Node-RED](https://nodered.org) e o pacote `node-red-contrib-telegrambot`.
2. Importe o `fluxo-orion.json`.
3. Dê dois cliques na aba **Orion** e preencha em **Variáveis de ambiente**:
   - `GROQ_API_KEY`: chave criada em [console.groq.com](https://console.groq.com)
   - `GEMINI_API_KEY`: chave criada em [aistudio.google.com](https://aistudio.google.com)
4. No nó **Telegram (entrada)**, informe o token do seu bot, criado com o @BotFather.
5. Clique em **Deploy** e abra `http://localhost:1880/orion` para usar o webchat.

As chaves não estão neste repositório. Use as suas e nunca as publique.

## Como testar o alerta sem o Arduino

1. No Telegram, envie "Quero ser guardião", "Moro na Rua dos Ipês" e "Aceito".
2. No Node-RED, clique em **Simula Arduino: ALERTA**.
3. O guardião recebe o aviso em texto e áudio, com o botão **Retirei**.
4. Ao tocar no botão, a retirada é registrada.

## Como ligar o Arduino

1. Instale o pacote `node-red-node-serialport` e importe o `fluxo-sentinela-arduino.json`.
2. Ajuste a porta COM.
3. Ligue o nó da sentinela aos nós **Guarda a leitura (arduino)** e **Alerta da sentinela (RN04 e RN05)**.

O Arduino envia uma linha por leitura, no formato `valor,NIVEL`. Exemplo: `412,ALERTA`.
