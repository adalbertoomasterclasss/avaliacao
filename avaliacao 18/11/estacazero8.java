//Ler dois valores númericos inteiros e apresentar o resultado da diferença do maior para o menor.//
void main (){
    int valorA=Integer.parseInt(IO.readln("Insira o 1° valor: "));
    int valorB=Integer.parseInt(IO.readln("Insira o 2° valor: "));
    if (valorA>=valorB)
    IO.println("O resultado da diferença de A para B é: " +( valorA - valorB));
    else 
        IO.println("O resultado da diferença de B para A é: " + (valorB - valorA));

            
        }

