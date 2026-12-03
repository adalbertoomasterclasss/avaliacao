/*Elaborar um programa de computador que efetue a leitura de quatro valores inteiros(váriaveis A,B,C e D).
Ao final o programa deve apresentar o resultado do produto(variável P) do primeiro com o terceiro valor, 
e o resultado da soma (variável S) do segundo com o quarto valor */
void main(){
    int A=Integer.parseInt(IO.readln("Informe o valor de A: "));
    int B=Integer.parseInt(IO.readln("Informe o valor de B: "));
    int C=Integer.parseInt(IO.readln("Informe o valor de C: "));
    int D=Integer.parseInt(IO.readln("Informe o valor de D: "));
    int prod= (A*C);
    int soma= (B+D);
    IO.println ("O resultado da soma de B com D é: " + soma);
    IO.println ("O resultado do produto de A com C é: " + prod);
} 