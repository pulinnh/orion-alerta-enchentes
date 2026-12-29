package br.com.orion.entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Alerta {
    private int idAlerta;
    private String dataHora;
    private boolean enviadoTelegram;
    private String status;
    private List<Confirmacao> confirmacoes;

    public Alerta() {
        this.confirmacoes = new ArrayList<>();
    }

    public Alerta(int idAlerta, String dataHora, boolean enviadoTelegram, String status) {
        this.idAlerta = idAlerta;
        this.dataHora = dataHora;
        this.enviadoTelegram = enviadoTelegram;
        this.status = status;
        this.confirmacoes = new ArrayList<>();
    }

    public boolean confirmarRetirada(Guardiao guardiao, Morador morador) {
        if (!status.equals("ABERTO")) {
            return false;
        }
        boolean ehGuardiaoDoMorador = guardiao == morador.getGuardiaoPrioridade1()
                || guardiao == morador.getGuardiaoPrioridade2();
        if (!ehGuardiaoDoMorador) {
            return false;
        }
        for (Confirmacao confirmacao : confirmacoes) {
            if (confirmacao.getMorador() == morador
                    && confirmacao.getStatus().equals("PENDENTE")) {
                confirmacao.setStatus("RETIRADO");
                confirmacao.setGuardiao(guardiao);
                DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
                confirmacao.setDataHora(LocalDateTime.now().format(formato));
                return true;
            }
        }
        return false;
    }

    public List<Morador> listarPendentes() {
        List<Morador> pendentes = new ArrayList<>();
        if (status.equals("ABERTO")) {
            for (Confirmacao confirmacao : confirmacoes) {
                if (confirmacao.getStatus().equals("PENDENTE")) {
                    pendentes.add(confirmacao.getMorador());
                }
            }
        }
        return pendentes;
    }

    public int getIdAlerta() {
        return idAlerta;
    }

    public void setIdAlerta(int idAlerta) {
        this.idAlerta = idAlerta;
    }

    public String getDataHora() {
        return dataHora;
    }

    public void setDataHora(String dataHora) {
        this.dataHora = dataHora;
    }

    public boolean isEnviadoTelegram() {
        return enviadoTelegram;
    }

    public void setEnviadoTelegram(boolean enviadoTelegram) {
        this.enviadoTelegram = enviadoTelegram;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Confirmacao> getConfirmacoes() {
        return confirmacoes;
    }

    public void setConfirmacoes(List<Confirmacao> confirmacoes) {
        this.confirmacoes = confirmacoes;
    }

    @Override
    public String toString() {
        String enviado = "N";
        if (enviadoTelegram) {
            enviado = "S";
        }
        return "Alerta #" + idAlerta + " | " + dataHora + " | status: " + status
                + " | enviado ao Telegram: " + enviado
                + " | confirmações: " + confirmacoes.size();
    }
}
