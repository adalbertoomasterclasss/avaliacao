/*Ler o valor correspondente ao salário mensal (variável SM) de um trabalhador
 e também o valor do percentual de reajuste (variável PR) a ser atribuído.
  Apresentar o valor do novo salário (variável NS). */
  void main(){
    float varSM= Float.parseFloat(IO.readln("Insira seu salário: "));
    float varPR= Float.parseFloat(IO.readln("Insira o percentual de aumento: "));
    double resultado= varSM + (varSM *(varPR/100));
    IO.println ("Seu novo salário é: " + resultado);
}