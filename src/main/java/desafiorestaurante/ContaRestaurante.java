package desafiorestaurante;

public class ContaRestaurante {
    Cliente cliente;
    Pedido[] pedidos;
    
    public ContaRestaurante(Pedido[] pedidos, Cliente cliente){
        this.pedidos = pedidos;
        this.cliente = cliente;
    }
    public double calcularSubTotal(){
        double total = 0;
        
        for (int i = 0; i<pedidos.length; i++){
            total += pedidos[i].calcularTotalItem();
        }
        return total;
    }
    public double calcularTaxaServiço(){
        double subtotal = calcularSubTotal();
        
        if(subtotal > 100){
            return subtotal * 0.10;
        }else{
            return subtotal * 0.05;
        }
    }
    public double calcularTaxaTotal(){
        return calcularTaxaServiço();
    }
    public double calcularDesconto(){
        if(cliente.getprimeiroNome()== null || cliente.getprimeiroNome().isEmpty()){
            return 0;
        }
        String letra = cliente.getprimeiroNome().trim().toUpperCase();
        if(letra.charAt(0)=='A'){
            return 15.0;
        }
        return 0;
    }
    public double calcularValorFinal(){
        double valorFinal = calcularSubTotal() + calcularTaxaTotal() - calcularDesconto();
        return valorFinal;
    }
    public void imprimirPedidos(){
        for(int i = 0; i<pedidos.length; i++){
            System.out.println("Pedido " + (i + 1) + ":");
            System.out.println("Item: " + pedidos[i].getDescricao());
            System.out.println("Preco unitario: " + pedidos[i].getValorUnitario());
            System.out.println("Quantidade: " + pedidos[i].getQuantidade());
            System.out.println("Valor total: " + pedidos[i].calcularTotalItem());
            System.out.println("------------------------");
        }
        System.out.println("\n");
        System.out.println("=========== VALOR DA CONTA ===========");
        System.out.printf("Sub total: %.2f\n", calcularSubTotal());
        System.out.printf("Taxa: %.2f\n", calcularTaxaTotal());
        System.out.printf("Desconto: %.2f\n", calcularDesconto());
        System.out.printf("Valor total: %.2f\n", calcularValorFinal());
    }
}
