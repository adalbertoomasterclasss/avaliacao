/*Efetuar a leitura de 4 valores inteiros e apresentar os números que são divisiveis por 2 e 3 */
void main(){

    int num1= Integer.parseInt(IO.readln("Informe o valor de num1: "));
    int num2= Integer.parseInt(IO.readln("Informe o valor de num2: "));
    int num3= Integer.parseInt(IO.readln("Informe o valor de num3: "));
    int num4= Integer.parseInt(IO.readln("Informe o valor de num4: "));
if (( num1 %2==0) && (num1%3==0))
IO.println ( num1 +", Esse número é divisivel por 2 e 3");
if(( num2 %2==0) && (num2%3==0))
IO.println ( num2 +", Esse número é divisivel por 2 e 3");
if(( num3%2==0) && (num3%3==0))
IO.println (num3 + ", Esse número é divisivel por 2 e 3");
if (( num4 %2==0) && (num4%3==0))
IO.println (num4 +", Esse número é divisivel por 2 e 3");
}