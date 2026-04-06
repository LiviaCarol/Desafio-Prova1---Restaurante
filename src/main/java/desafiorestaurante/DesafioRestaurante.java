package desafiorestaurante;

public class DesafioRestaurante {

    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Ana Beatriz", 4);
        System.out.println("=========== CONTA RESTAURANTE ===========");
        System.out.println("Cliente: " + cliente1.nomeMaiusculo());
        System.out.println("Primeiro nome: " + cliente1.getprimeiroNome());
        System.out.println("Mesa: " + cliente1.getMesa() + "\n");
        
        Pedido p[] = new Pedido[3];
        p [0] = new Pedido ("Parmegiana", 25.00, 2);
        p [1] = new Pedido ("Coca-Cola 2L", 12.00, 1);
        p [2] = new Pedido ("Ketchup", 4.00, 3);
        
        Pedido[] pedidos = {p[0], p[1], p[2]};
        
        ContaRestaurante conta = new ContaRestaurante(pedidos, cliente1);
        conta.imprimirPedidos();
    }
}
