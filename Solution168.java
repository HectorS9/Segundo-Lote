class Solution168 {
    public String convertToTitle(int columnNumber) {
    
    StringBuilder resultado = new StringBuilder();

    while (columnNumber>0){
        columnNumber--;
        int residuo = columnNumber % 26;
        char letra = (char) ('A'+residuo);
        resultado.append(letra);
        columnNumber/=26;
    }
    return resultado.reverse().toString();
    }
}