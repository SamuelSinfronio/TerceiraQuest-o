package desafio3;

public class BinarioParaDecimal {

    
    public static int converterBinarioParaDecimal(String binario) {
        ConversorBinarioDecimal conversor = new ConversorBinarioDecimal();
        return conversor.calcularDecimal(binario, binario.length() - 1);
    }
}