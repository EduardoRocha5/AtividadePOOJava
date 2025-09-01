package petShop;

public class Gato extends Animal{


    public Gato(String nome){
        super(nome);
    }

    @Override
    public void emitirSom() {
       System.out.println("Gato está miando: MIAU!");
    }

    @Override
    public void alimentar() {
        System.out.println("Gato está comendo peixe.");

    }
    
}
