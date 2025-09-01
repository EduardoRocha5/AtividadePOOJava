package petShop;
public class PetShop {
    
    public static void main(String[] args) {
        
        Cachorro c1 = new Cachorro("Plinio");
        Gato g1 = new Gato("Mice");
        Passaro p1 = new Passaro("Junin");

    System.out.println("\n");

        System.out.println("O nome do cachorro é: " + c1.getNome());
        c1.emitirSom();
        c1.alimentar();


        System.out.println("\nO nome do Gato é: " + g1.getNome());
        g1.emitirSom();
        g1.alimentar();

        System.out.println("\nO nome do Passaro é: " + p1.getNome());
        p1.emitirSom();
        p1.alimentar();

    System.out.println("\n");

    

        

        
        
    }
}
