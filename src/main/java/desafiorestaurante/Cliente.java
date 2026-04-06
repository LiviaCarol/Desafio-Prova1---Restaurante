package desafiorestaurante;

public class Cliente {
    String nomeCompleto;
    int mesa;
    
    public Cliente(String nomeCompleto, int mesa){
        this.nomeCompleto = nomeCompleto;
        this.mesa = mesa;
    }

    public int getMesa() {
        return mesa;
    }

    public String getprimeiroNome() {
        if(nomeCompleto == null || nomeCompleto.isEmpty()){
            return "";
        }
        String[] partes = nomeCompleto.split(" ");
        return partes[0];
    }
    public String nomeMaiusculo(){
        if(nomeCompleto == null){
            return "";
        }
        return nomeCompleto.toUpperCase();
    }
}
