//Elabore um programa que efetue a leitura de um numéro inteiro e mostre a mensagem informando se o numéro é par ou ímpar//
void main(){
    int num= Integer.parseInt(IO.readln("Informe um número: "));
    if (num%2==0)
    IO.println ("O número é par");
    else
        IO.println("O número é ímpar");
}
