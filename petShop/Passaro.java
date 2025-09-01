package petShop;

public class Passaro extends Animal {

    public Passaro(String nome){
        super(nome);
    }
    
    @Override
    public void emitirSom() {
          System.out.println("Pássaro está cantando: PIU PIU!");
    }

    @Override
    public void alimentar() {
            System.out.println("Pássaro está comendo sementes.");
    }
    
}
