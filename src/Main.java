public class Main {
    public static void main(String[] args) {
        Pedido p1 = new Pedido("Hamburguer", 25, 2);
        Pedido p2 = new Pedido("Batata-Frita", 14, 1);
        Pedido p3 = new Pedido("Refrigerante", 10, 1);
        ContaRestaurante conta1 = new ContaRestaurante();
        Cliente c1 = new Cliente("Jonas Silva", 5);
        conta1.cliente = c1;
        conta1.pedido1 = p1;
        conta1.pedido2 = p2;
        conta1.pedido3 = p3;
        conta1.informacoesConta();
    }
}