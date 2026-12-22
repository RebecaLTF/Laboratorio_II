package lista_01.questao06;

public class Main {
    static void tentarMover(Nave nave, double dx, double dy) {
        System.out.println(">>> mover(" + dx + ", " + dy + ")");
        if (!nave.mover(dx, dy)) {
            System.out.println("Sem combustivel para mover a nave!");
        }
        System.out.println(nave.relatorio());
    }

    public static void main(String[] args) {
        Nave nave = new Nave();

        nave.nome = "abc";
        nave.combustivel = 50;
        nave.x = 0;
        nave.y = 0;

        System.out.println(nave.relatorio());

        tentarMover(nave, 3, 4);    // gasta 5
        tentarMover(nave, 12, 5);   // gasta 13
        tentarMover(nave, -6, 8);   // gasta 10
        tentarMover(nave, 20, 15);  // precisaria de 25, restam 22: recusado

        System.out.println("A nave está longe da base e sem combustível suficiente!\n");

        System.out.println(">>> abastecer(30)");
        nave.abastecer(30);
        System.out.println(nave.relatorio());

        tentarMover(nave, -9, -17); // volta para a base
    }
}
