void main(){
    int prestacao= Integer.parseInt(IO.readln("qual valor da prestação? "));
    int tempo= Integer.parseInt(IO.readln("e a quantos meses está atrasada? "));
    int taxa= Integer.parseInt(IO.readln("a qual taxa de juros ao mês? "));
    int valorjuros= prestacao +(prestacao* taxa/100) * tempo;
    IO.println ("o valor da sua parcela atual é:"  + valorjuros);

}