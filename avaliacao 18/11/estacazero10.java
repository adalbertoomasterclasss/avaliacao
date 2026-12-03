//Efetuar a leitura de 3 valores variáveis A,B,C e apresentalos dispostos em valores crescentes//
void main(){
    int aux;
    IO.println("Informe os valores de A,B e C: ");
    int A= Integer.parseInt(IO.readln("Informe o valor de A: "));
    int B= Integer.parseInt(IO.readln("Informe o valor de B: "));
    int C= Integer.parseInt(IO.readln("Informe o valor de C: "));
if (A>B){
    aux=A;
    A=B;
    B=aux;
}
if (A>C){
    aux=A;
    A=C;
    C=aux;
}
if (B>C){
    aux=B;
    B=C;
    C=aux;
}
IO.println("A ordem crescente é: " + A + "-" + B + "-" + C );
}