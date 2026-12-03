/*Lêr três valores para os lados de um triângulo, considerando
lados como: A, B e C. Verificar se os lados fornecidos
formam realmente um triângulo, e se for esta condição
verdadeira, deverá ser indicado qual o tipo de triângulo foi
formado: isóceles, escaleno ou equilátero.
 Considere:
 Triângulo é uma forma geométrica composta por 3 lados onde cada
lado é sempre menor que a soma dos outros dois;
 Triângulo isóceles: possui 2 lados iguais e um diferente;
 Triângulo escaleno: possui todos os lados diferentes;
 Triângulo equilátero: possui todos os lados iguais. . */
void main(){
   
    IO.println("Informe os 3 lados do triângulo: ");
    int ladoA= Integer.parseInt(IO.readln("Informe o tamanho do lado A: "));
    int ladoB= Integer.parseInt(IO.readln("Informe o tamanho do lado B: "));
    int ladoC= Integer.parseInt(IO.readln("Informe o tamanho do lado C: "));
    if ((ladoA<ladoB+ladoC) && (ladoB<ladoA+ladoC)&& (ladoC<ladoB+ladoA))
    if ((ladoA==ladoB) && (ladoB==ladoC))
    IO.println ("Triângulo equlátero. ");
    else 
        if (( ladoA==ladoB)|| (ladoA==ladoC)|| (ladoC==ladoB))
            IO.println("Triângulo isósceles");
        else
            IO.println("Triângulo escaleno");
        else
            IO.println("Dados digitados não formam um triângulo");
}