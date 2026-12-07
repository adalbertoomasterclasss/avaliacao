/*Efetuar a leitura de 5 números inteiros e identificar o maior e o menor entre os valores */
void main(){
    
int num1 = Integer.parseInt(IO.readln("Informe o valor do 1° número: "));
int maior= num1;
int menor= num1;
int num2 = Integer.parseInt(IO.readln("Informe o valor do 2° número: "));
if (num2>maior)
    maior= num2;
if (num2<menor)
    menor= num2;
int num3 = Integer.parseInt(IO.readln("Informe o valor do 3° número: "));
if (num3>maior)
    maior= num3;
if (num3<menor)
    menor= num3;
int num4 = Integer.parseInt(IO.readln("Informe o valor do 4° número: "));
if (num4>maior)
    maior= num4;
if (num4<menor)
    menor= num4;
int num5 = Integer.parseInt(IO.readln("Informe o valor do 5° número: "));
if (num5>maior)
    maior= num5;
if (num5<menor)
    menor= num5;
IO.println ("O número maior é: " + maior);
IO.println("O número menor é: " + menor);

}