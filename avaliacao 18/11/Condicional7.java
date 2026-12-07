/*Elaborar um programa que efetue a leitura de um número, e efetue a sua apresentação , caso o valor não seja maior que 3 */
void main(){
    int num= Integer.parseInt(IO.readln("Informe um número: "));
    if (num <= 3)
        IO.println("permitido: " + num);
    if(num >3)
        IO.println("Número não permitido. ");
}