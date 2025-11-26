package aula07;

public class Aula07 {
    public static void main(String[] args) {
        Lutador l[] = new Lutador[5];
        
        l[0] = new Lutador("Pretty Boy", "Franca", 31, 1.75f, 68.9f, 11, 2, 1);
        l[0].apresentar();
        l[1] = new Lutador("Putscript", "Brasil", 29, 1.68f, 57.8f, 14, 2, 3);
        l[1].setPeso(55.7f);
        l[1].apresentar();
        l[2] = new Lutador("Dead Code", "Australia", 28, 1.93f, 81.6f, 13, 0, 2);
        l[3] = new Lutador("Ufocobol", "Brasil", 37, 1.70f, 119.3f, 5, 4, 3);
        l[4] = new Lutador("Nerdaard", "Estados Unidos", 30, 1.79f, 105.7f, 12, 2, 4);
        
        Luta UEC01 = new Luta();
        UEC01.marcarLuta(l[0], l[0]);
        UEC01.lutar();
    }
}
