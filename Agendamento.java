public class Agendamento {
    private int codigo;
    private String data, horario, status;
    private Cliente cliente;
    private Barbeiro barbeiro;
    private static int totalAgendamentos = 0;

    public Agendamento(String data, String horario, Cliente cliente, Barbeiro barbeiro) {
        this.codigo = ++totalAgendamentos;
        this.data = data;
        this.horario = horario;
        this.cliente = cliente;
        this.barbeiro = barbeiro;
        this.status = "Agendado";
    }

    public void cancelar() {
        if (status.equals("Finalizado")) System.out.println("Erro: Já finalizado.");
        else status = "Cancelado";
    }

    public void finalizarAtendimento() {
        if (status.equals("Cancelado")) System.out.println("Erro: Está cancelado.");
        else status = "Finalizado";
    }

    public void mostrarDados() {
        System.out.println("#" + codigo + " | " + cliente.getNome() + " com " + barbeiro.getNome() + " | " + data + " " + horario + " | " + status);
    }

    public static int getTotalAgendamentos() {
        return totalAgendamentos;
    }
}