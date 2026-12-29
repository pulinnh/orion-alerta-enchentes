package br.com.orion.entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Sentinela {
    private int idSentinela;
    private String local;
    private int limiteAtencao;
    private int limiteAlerta;
    private String status;
    private List<Morador> moradores;
    private List<Leitura> leituras;
    private List<Alerta> alertas;

    public Sentinela(int idSentinela, String local, int limiteAtencao, int limiteAlerta, String status) {
        if (limiteAlerta <= limiteAtencao) {
            throw new IllegalArgumentException(
                    "RN03: limiteAlerta precisa ser maior que limiteAtencao.");
        }
        this.idSentinela = idSentinela;
        this.local = local;
        this.limiteAtencao = limiteAtencao;
        this.limiteAlerta = limiteAlerta;
        this.status = status;
        this.moradores = new ArrayList<>();
        this.leituras = new ArrayList<>();
        this.alertas = new ArrayList<>();
    }

    public String classificarNivel(int valor) {
        if (valor < limiteAtencao) {
            return "NORMAL";
        } else if (valor < limiteAlerta) {
            return "ATENCAO";
        } else {
            return "ALERTA";
        }
    }

    public Leitura registrarLeitura(int valor) {
        int novoId = leituras.size() + 1;
        String nivel = classificarNivel(valor);
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String agora = LocalDateTime.now().format(formato);
        Leitura leitura = new Leitura(novoId, valor, nivel, agora);
        leituras.add(leitura);
        return leitura;
    }

    public Alerta dispararAlerta(Leitura leitura) {
        if (!leitura.getNivel().equals("ALERTA")) {
            return null;
        }
        for (Alerta alerta : alertas) {
            if (alerta.getStatus().equals("ABERTO")) {
                return null;
            }
        }
        int novoId = alertas.size() + 1;
        Alerta novoAlerta = new Alerta(novoId, leitura.getDataHora(), false, "ABERTO");

        List<Confirmacao> confirmacoes = new ArrayList<>();
        int idConfirmacao = 1;
        for (Morador morador : moradores) {
            Confirmacao confirmacao = new Confirmacao(idConfirmacao,
                    novoAlerta.getDataHora(), "PENDENTE");
            confirmacao.setMorador(morador);
            confirmacoes.add(confirmacao);
            idConfirmacao++;
        }
        novoAlerta.setConfirmacoes(confirmacoes);
        alertas.add(novoAlerta);
        return novoAlerta;
    }

    public int getIdSentinela() {
        return idSentinela;
    }

    public void setIdSentinela(int idSentinela) {
        this.idSentinela = idSentinela;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public int getLimiteAtencao() {
        return limiteAtencao;
    }

    public void setLimiteAtencao(int limiteAtencao) {
        this.limiteAtencao = limiteAtencao;
    }

    public int getLimiteAlerta() {
        return limiteAlerta;
    }

    public void setLimiteAlerta(int limiteAlerta) {
        this.limiteAlerta = limiteAlerta;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Morador> getMoradores() {
        return moradores;
    }

    public void setMoradores(List<Morador> moradores) {
        this.moradores = moradores;
    }

    public List<Leitura> getLeituras() {
        return leituras;
    }

    public void setLeituras(List<Leitura> leituras) {
        this.leituras = leituras;
    }

    public List<Alerta> getAlertas() {
        return alertas;
    }

    public void setAlertas(List<Alerta> alertas) {
        this.alertas = alertas;
    }

    @Override
    public String toString() {
        return "Sentinela #" + idSentinela + " - " + local
                + " | limites: atenção " + limiteAtencao + ", alerta " + limiteAlerta
                + " | status: " + status
                + " | moradores: " + moradores.size() + " | leituras: " + leituras.size()
                + " | alertas: " + alertas.size();
    }
}
