package lista_01.questao05;

public class Main {
    public static void main(String[] args) {
        PetVirtual pet = new PetVirtual();

        pet.nome = "Nicky";
        pet.setFome(50);
        pet.setFelicidade(50);
        pet.setEnergia(50);

        System.out.println("--- Início do dia ---");
        imprimirEstado(pet);

        System.out.println("\n>>> Comer");
        pet.comer();
        imprimirEstado(pet);

        System.out.println("\n>>> Brincar");
        pet.brincar();
        imprimirEstado(pet);

        System.out.println("\n>>> Brincar");
        pet.brincar();
        imprimirEstado(pet);

        System.out.println("\n>>> Brincar (teste de limites)");
        pet.brincar();
        imprimirEstado(pet);

        System.out.println("\n>>> Brincar (teste de limites)");
        pet.brincar();
        imprimirEstado(pet);

        System.out.println("\n>>> Dormir");
        pet.dormir();
        imprimirEstado(pet);

        System.out.println("\n>>> Comer");
        pet.comer();
        imprimirEstado(pet);

        System.out.println("\n>>> Comer (teste de limites)");
        pet.comer();
        pet.comer();
        pet.comer();
        imprimirEstado(pet);
    }

    public static void imprimirEstado(PetVirtual pet) {
        System.out.println("=== " + pet.nome + " ===");
        System.out.println("FOME: " + pet.fome);
        System.out.println("FELICIDADE: " + pet.felicidade);
        System.out.println("ENERGIA: " + pet.energia);
        System.out.println("HUMOR: " + pet.humor());
    }
}
