package entities;

public class Reserva {

    private final int numeroQuarto;
    private String nomeHospede;
    private int diasReserva;

    public Reserva(int numeroQuarto, String nomeHospede, int diasReserva) {

        this.numeroQuarto = numeroQuarto;
        this.nomeHospede = nomeHospede;
        this.diasReserva = diasReserva;
    }

    public int getNumeroQuarto() {
        return numeroQuarto;
    }

    public String getNomeHospede() {
        return nomeHospede;
    }

    public void setNomeHospede(String nomeHospede) {
        this.nomeHospede = nomeHospede;
    }

    public int getDiasReserva() {
        return diasReserva;
    }

    public void extensaoReserva(int diasExtras) {
        diasReserva += diasExtras;

    }

    public void cancelReservation(){
        diasReserva = 0;
    }

    @Override
    public String toString() {
        return "Dados da reserva: numero do quarto - "
                + numeroQuarto
                + ", nome do hóspede - "
                + nomeHospede
                + ", dias reservados - "
                + diasReserva;
    }
}



