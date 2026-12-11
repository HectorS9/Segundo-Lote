class Solution118 {
    public List<List<Integer>> generate(int numRows) {
        
    List<List<Integer>> resultado = new ArrayList<>();
    for (int i=0; i<numRows;i++){
        List<Integer> fila=new ArrayList<>();
        for (int j=0; j<=i;j++){
            if (j==0 || j== i) {
                fila.add(1);
            }else{
                int suma= resultado.get(i-1).get(j-1)+resultado.get(i-1).get(j);
                
                fila.add(suma);

            }
        }
        resultado.add(fila);
    }
    return resultado;
    }
}