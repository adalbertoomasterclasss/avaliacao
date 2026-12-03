void main(){
    int varA = Integer.parseInt(IO.readln("Insira o 1° valor aqui: "));
    int varB = Integer.parseInt(IO.readln("Insira o 2° valor aqui: ")); 
    int diferenca = varA - varB;
    int quadrado = diferenca*diferenca; 
    IO.println ( "Esse é o resultado do quadrado da diferença: " + quadrado);
}