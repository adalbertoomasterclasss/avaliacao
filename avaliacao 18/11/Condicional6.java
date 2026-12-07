/*Elaborar um programa que indica a leitura de um valor que esteja entre a faixa de 1 a 9 
após a leitura o programa deve indicar duas mensagens.o valor esta na faixa permitida ou nao. */
void main(){
    int valor= Integer.parseInt(IO.readln("Insira um valor: "));
    if (valor >=1)
    if (valor<=9)
        IO.println("O valor está na faixa permitida. ");
    else
        IO.println("O valor não está na faixa permitida.");

}