public class ControleRemoto implements Controlador{
    private Integer volume;
    private Boolean ligado;
    private Boolean tocando;


public ControleRemoto() {
    this.volume = 50;
    this.ligado = false;
    this.tocando = false;
}

private int getVolume() {
    return this.volume;
}

private void setVolume(int volume) {
    this.volume = volume;
}

private boolean getLigado() {
    return this.ligado;
}

private void setLigado(boolean ligado) {
    this.ligado = ligado;
}

private boolean getTocando() {
    return this.tocando;
}

private boolean setTocando(boolean tocando) {
    this.tocando = tocando;
    return tocando;
}

@Override
public void ligar() {
    this.setLigado(true);
    System.out.println("Ligando...");
}

@Override
public void desligar() {
    this.setLigado(false);
    System.out.println("Desligando...");
}

@Override
public void abrirMenu() {
    System.out.println("Está ligado? " + this.getLigado());
    System.out.println("Está tocando? " + this.getTocando());
    System.out.print("Volume: " + this.getVolume() + " ");
    for (int i = 0; i <= this.getVolume(); i += 10) {
        System.out.print("|");
    }
}

@Override
public void fecharMenu() {
   System.out.println("Fechando menu...");
}

@Override
public void maisVolume() {
    if (this.getLigado()) {
        this.setVolume(this.getVolume() + 5);
    }
    System.out.println("|" + " " + this.getVolume());
    
}

@Override
public void menosVolume() {
    if (this.getLigado()) {
        this.setVolume(getVolume() - 5);
    }
   System.out.println("");
}

@Override
public void ligarMudo() {
   if (this.getLigado() && this.getVolume() > 0) {
        this.setVolume(0);
   }
   System.out.println("Mudo ligado");
}

@Override
public void desligarMudo() {
   if (this.getLigado() && this.getVolume() == 0) {
    this.setVolume(15);
   }
   System.out.println("Mudo desligado");
}

@Override
public void play() {
    if (this.getLigado() && !(this.getTocando()) ) {
        this.setTocando(true);
    }
}

@Override
public void pause() {
    if (this.getLigado() && this.getTocando()){
        this.setTocando(false);
    }
}
}