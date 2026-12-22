package lista_01.questao10;

public class Main {
    // imprime um item da comanda, evitando repetir o mesmo código para cada pizza
    static void imprimirItem(int numero, Pizza p) {
        System.out.println("ITEM " + numero);
        System.out.println("Sabor: " + p.sabor);
        System.out.println("Tamanho: " + p.tamanho);
        System.out.println(p.bordaRecheada ? "Com borda recheada" : "Sem borda");
        System.out.printf("Valor: R$ %.2f%n%n", p.calcularPreco());
    }

    public static void main(String[] args) {
        // uma pizza de cada construtor
        Pizza p1 = new Pizza();                          // construtor 1: pizza do dia
        Pizza p2 = new Pizza("Frango com Catupiry");     // construtor 2: só o sabor
        Pizza p3 = new Pizza("Calabresa", 'G', true);    // construtor 3: todos os valores

        Pizza[] pedido = {p1, p2, p3};

        System.out.println("===== COMANDA - MESA 7 =====\n");
        double total = 0;
        for (int i = 0; i < pedido.length; i++) {
            imprimirItem(i + 1, pedido[i]);
            total += pedido[i].calcularPreco();
        }
        System.out.printf("TOTAL DO PEDIDO: R$ %.2f%n", total);
    }
}
