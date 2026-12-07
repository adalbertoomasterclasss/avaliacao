/*Elaborar um programa que efetue a leitura de um número inteiro e informar se o número é par ou ímpar */
void main(){
    int num= Integer.parseInt(IO.readln("Informe o número:"));
    if (num %2==0)
        IO.println(" O número é par.");
else 
    IO.println("O número é ímpar. ");
}