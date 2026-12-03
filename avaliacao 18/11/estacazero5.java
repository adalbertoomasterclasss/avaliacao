/*Elaborar um programa que leia 3 valores (a,b,c) e apresente como resultado final o quadrado da soma dos 3 valores lidos */
void main (){
    int A= Integer.parseInt(IO.readln("Insira o valor de A: "));
    int B= Integer.parseInt(IO.readln("Insira o valor de B: "));
    int C= Integer.parseInt(IO.readln("Insira o valor de C: "));
    IO.println ("A soma dos valores lidos tem como quadrado final: " + Math.pow ((A+B+C), 2));
}