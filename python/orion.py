# ORION - O alerta que chega em alguém.
# Painel da Defesa Civil em console (Global Solution 2026/2 - FIAP)

# ---------------- LISTAS ----------------
# Cada lista é como uma coluna de uma planilha
# A mesma posição em todas as listas é o mesmo morador.
moradores_nome = []
moradores_rua = []
moradores_necessidade = []
moradores_guardiao = []
moradores_situacao = []   # "SEGURO", "PENDENTE", ou "RETIRADO"
alertas_valor = []  # valor do sensor que disparou cada alerta

# ---------------- LIMITES DO SENSOR ----------------
# Valores de exemplo: trocar pelos da calibração da maquete
LIMITE_ATENCAO = 200
LIMITE_ALERTA = 400


def cadastrar_morador():
    print("\n--- Cadastro de morador ---")
    # LGPD: só cadastra se o morador autorizar
    consentimento = input("O morador autoriza o uso dos dados (LGPD)? (S/N): ").upper()

    if consentimento == "S":
        nome = input("Nome do morador: ")
        rua = input("Rua: ")
        necessidade = input("Necessidade (acamado, cadeirante, idoso, criança): ")
        guardiao = input("Nome do guardião (vizinho que vai buscar): ")

        # Cada dado vai para a sua lista, todos na mesma posição
        moradores_nome.append(nome)
        moradores_rua.append(rua)
        moradores_necessidade.append(necessidade)
        moradores_guardiao.append(guardiao)
        moradores_situacao.append("SEGURO")

        print(f"{nome} cadastrado(a)! Guardião: {guardiao}.")
    else: 
        print("Sem autorização, o morador não pode ser cadastrado (LGPD). ")

def listar_moradores():
    print("\n--- Moradores cadastrados ---")
    #Se a lista estiver vazia, avisa e não mostra nada
    if len(moradores_nome) == 0:
        print("Nenhum morador cadastrado ainda.")
    else:
        # i passsa por todas as posições: 0, 1, 2...
        for i in range(len(moradores_nome)):
            print(f"\nMorador {i + 1}: {moradores_nome[i]}")
            print(f" Rua: {moradores_rua[i]}")
            print(f" Necessidade: {moradores_necessidade[i]}")
            print(f" Guardião: {moradores_guardiao[i]}")
            print(f" Situação: {moradores_situacao[i]}")

def menu_cadastros():
    opcao = ""
    # O submenu se repete até o usuário digitar 0 (voltar)
    while opcao != "0":
        print("\n--- Cadastros ---")
        print("1 - Cadastrar morador e guardião")
        print("2 - Listar moradores")
        print("0 - Voltar ao menu principal")
        opcao = input("Escolha uma opção: ").strip()

        match opcao:
            case "1":
                cadastrar_morador()
            case "2":
                listar_moradores()
            case "0":
                print("Voltando ao menu principal...")
            case _:
                print("Opção inválida. Digite 0, 1 ou 2.")        

def classificar_nivel(valor):
    # Recebe o valor do sensor e devolve o nível da água (regra RN03)
    if valor < LIMITE_ATENCAO:
        return "NORMAL"
    elif valor < LIMITE_ALERTA:
        return "ATENCAO"
    else: 
        return "ALERTA"

def disparar_alerta(valor):
    # Guarda o alerta e marca como PENDENTE quem está em casa
    alertas_valor.append(valor)
    print("\n*** ALERTA DE ENCHENTE! ***")
    print("Avisar os guardiões pelo Telegram.")
    for i in range(len(moradores_nome)):
        if moradores_situacao[i] == "SEGURO":
            moradores_situacao[i] = "PENDENTE"
            print(f"- {moradores_guardiao[i]}: buscar {moradores_nome[i]} "
                  f"({moradores_necessidade[i]}) na rua {moradores_rua[i]}")

def registrar_leitura():
    print("\n--- Registrar leitura do sensor ---")
    texto = input("Valor medido pelo sensor (só números): ").strip()
    # Se não for número, avisa e volta ao menu em vez de travar o programa
    if not texto.isdigit():
        print("Valor inválido. Digite apenas números, por exemplo 350.")
        return
    valor = int(texto)
    nivel = classificar_nivel(valor)
    print(f"Leitura {valor} registrada. Nível da água: {nivel}")
    if nivel == "ALERTA":
        disparar_alerta(valor) 

def ver_alertas():
    print("\n--- Alertas registrados ---")
    # Se ainda não houver alerta, avisa e não mostra nada
    if len(alertas_valor) == 0:
        print("Nenhum alerta registrado até agora.")
    else:
        for i in range(len(alertas_valor)):
            print(f"Alerta {i + 1}: o sensor marcou {alertas_valor[i]}")
        print(f"Total de alertas: {len(alertas_valor)}")

def confirmar_retirada():
    print("\n--- Confirmar retirada ---")
    # Mostra só os moradores que ainda estão em casa e conta quantos são
    pendentes = 0
    for i in range(len(moradores_nome)):
        if moradores_situacao[i] == "PENDENTE":
            print(f"{i + 1} - {moradores_nome[i]} (guardião: {moradores_guardiao[i]})")
            pendentes = pendentes + 1

    if pendentes == 0:
        print("Nenhum morador pendente. Todos estão em segurança!")
    else:
        texto = input("Número do morador retirado: ").strip()
        # Se não for número, avisa e volta ao menu em vez de travar o programa
        if not texto.isdigit():
            print("Número inválido. Digite o número que aparece antes do nome.")
            return
        numero = int(texto)
        posicao = numero - 1   # o usuário vê a partir do 1; a lista começa do 0

        if posicao < 0 or posicao >= len(moradores_nome):
            print("Número inválido. Escolha um número da lista acima.")
        elif moradores_situacao[posicao] != "PENDENTE":
            print("Esse morador não está pendente.")
        else:
            moradores_situacao[posicao] = "RETIRADO"
            print(f"{moradores_guardiao[posicao]} confirmou: "
                  f"{moradores_nome[posicao]} está fora de casa!")

def painel_pendencias():
    print("\n--- Painel de pendências ---")
    # Mostra quem ainda está em casa e conta pendentes e retirados (regra RN07)
    pendentes = 0
    retirados = 0
    for i in range(len(moradores_nome)):
        if moradores_situacao[i] == "PENDENTE":
            print(f"- {moradores_nome[i]} ({moradores_necessidade[i]}), "
                  f"rua {moradores_rua[i]} | guardião: {moradores_guardiao[i]}")
            pendentes = pendentes + 1
        elif moradores_situacao[i] == "RETIRADO":
            retirados = retirados + 1

    if pendentes == 0:
        print("Ninguém está em casa esperando ajuda.")
    print(f"\nAinda em casa: {pendentes} | Já retirados: {retirados}")

def menu_principal():
    opcao = ""
    # O menu se repete até o usuário digitar 0
    while opcao != "0":
        print("\n===== ORION - Painel da Defesa Civil =====")
        print("1 - Cadastros")
        print("2 - Registrar leitura")
        print("3 - Ver alertas")
        print("4 - Confirmar retirada")
        print("5 - Painel de pendências")
        print("0 - Sair")
        opcao = input("Escolha uma opção: ").strip()

        # if/elif/else: testa as opções uma por uma, de cima para baixo
        if opcao == "1":
            menu_cadastros()
        elif opcao == "2":
            registrar_leitura()
        elif opcao == "3":
            ver_alertas()
        elif opcao == "4":
            confirmar_retirada()
        elif opcao == "5":
            painel_pendencias()
        elif opcao == "0":
            print("Encerrando o Orion. Até logo!")
        else: 
            print("Opção inválida. Digite um número de 0 a 5.")

menu_principal()

