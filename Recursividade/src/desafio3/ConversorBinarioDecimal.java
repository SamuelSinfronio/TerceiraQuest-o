package desafio3;

public class ConversorBinarioDecimal {

    
    public int calcularDecimal(String binario, int index) {
        if (index < 0) {
            return 0; 
        }

        
        int topo = Character.getNumericValue(binario.charAt(index));

        
        return topo * (int)Math.pow(2, binario.length() - 1 - index) + calcularDecimal(binario, index - 1);
    }
}