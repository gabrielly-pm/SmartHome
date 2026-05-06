public class Termostato {
    private double temperatura = -20.0;

    public Termostato(double temperatura){
        this.temperatura = temperatura;
    }

    public void ativarEconomia() {
        System.out.print("Modo econômico ativado");
    }
}