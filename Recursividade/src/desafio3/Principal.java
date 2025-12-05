package desafio3;

public class Principal {
    public static void main(String[] args) {
        String numeroBinario = "1101"; 
        int numeroDecimal = BinarioParaDecimal.converterBinarioParaDecimal(numeroBinario);
        
        System.out.println("Número binário: " + numeroBinario);
        System.out.println("Número decimal: " + numeroDecimal);
    }
}
