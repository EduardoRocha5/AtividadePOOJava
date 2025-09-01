package petShop;

public class Cachorro extends Animal {
    

    public Cachorro(String nome){
        super(nome);

    }

    @Override
    public void emitirSom() {
        System.out.println("Cachorro está latindo: AU AU!");
    }

    @Override
    public void alimentar() {
        System.out.println("Cachorro está comendo ração.");
    }
}
