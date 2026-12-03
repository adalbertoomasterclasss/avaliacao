/*Efetuar o cálculo da quantidade de litros de combustível gasta em uma viagem,
 utilizando um automóvel que faz 12 Km por litro. Para obter o cálculo, o usuário
  deve fornecer o tempo gasto (TEMPO) e a velocidade média (VELOCIDADE) durante 
  a viagem. Desta forma, será possível obter a distância percorrida com a fórmula
 DISTANCIA ← TEMPO * VELOCIDADE. Possuindo o valor da distância, basta calcular
 a quantidade de litros de combustível utilizada na viagem com a fórmula LITROS
 _USADOS ← DISTANCIA / 12. Ao final, o programa deve apresentar os valores da
 velocidade média (VELOCIDADE), tempo gasto na viagem (TEMPO), a distancia percorrida
(DISTANCIA) e a quantidade de litros (LITROS_USADOS) utilizada na viagem. */
void main(){
    int distancia;
    int tempo= Integer.parseInt(IO.readln("Quanto tempo foi gasto na viagem em horas? "));
    int VM= Integer.parseInt(IO.readln("E a qual velocidade média voçê fez em km? "));
    int DP= (distancia = tempo*VM);
    double lu= distancia/12.0;
    IO.println ("A velocidade média foi: "+ VM);
    IO.println ("O tempo gasto foi: " + tempo);
    IO.println ("A distância percorrida foi: " + DP );
    IO.println ("A quantidade de litros usados foi: " + lu);

}