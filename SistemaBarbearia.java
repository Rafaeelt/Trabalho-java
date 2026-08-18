public class SistemaBarbearia {
    public static void main(String[] args) {
        // Criando objetos
        Cliente c1 = new Cliente("Carlos", "9999-1111");
        Barbeiro b1 = new Barbeiro("Seu Zé", "Corte Masculino");

        // Agendamentos
        Agendamento ag1 = new Agendamento("22/11/2026", "14:00", c1, b1);
        Agendamento ag2 = new Agendamento("22/11/2026", "15:30", c1, b1);

        // Testando status
        ag1.finalizarAtendimento();
        ag2.cancelar();

        // Exibindo dados
        ag1.mostrarDados();
        ag2.mostrarDados();

        // Total
        System.out.println("Total de agendamentos: " + Agendamento.getTotalAgendamentos());
    }
}