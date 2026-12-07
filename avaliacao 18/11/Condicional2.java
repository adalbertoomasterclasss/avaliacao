/*Efetuar a leitura valores (Variaveis A,B e C) e efetuar o cálculo da equação completa do segundo grau,
apresentando as duas raizes, se para os valores informados for possível efetuar o referido cálculo. 
lemre-se que a váriavel A é diferente de zero*/
void main(){

double varA= Double.parseDouble(IO.readln("Informe a váriavel A: "));
double varB= Double.parseDouble(IO.readln("Informe a váriavel B: "));
double varC= Double.parseDouble(IO.readln("Informe a váriavel C: "));
if (varA!=0){
double delta= Math.pow (varB,2) - 4 * varA * varC;
if (delta >=0) {
double x1= (-varB + Math.sqrt (delta))/ (2*varA);
double x2= (-varB - Math.sqrt (delta))/ (2*varA);
System.out.printf ("x' = %.2f && x''= %.2f\n", x1, x2);
}
else 
    System.out.printf ("valor de delta %.2f negativo. Não existem raizes reais. \n", delta);
}

else
IO.println("Termo varA é obrigatório para equação do 2º grau");
}