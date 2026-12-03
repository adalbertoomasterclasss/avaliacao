void main(){
    int num1 = Integer.parseInt(IO.readln("Informe um número: "));
    int num2 = Integer.parseInt(IO.readln("Outro número agora: "));
    IO.println ("Menu ");
    IO.println ("1 - soma os números digitados");
    IO.println ("2 - subtrai os números digitados");
    int operacao = Integer.parseInt(IO.readln("Qual a sua escolha? "));
switch (operacao) {
    case 1:
          IO.println (num1 + "+" + num2 + "=" +(num1+num2));
    break;
    case 2:
        IO.println (num1 + "-" + num2 + "=" +(num1-num2));
        break;
        default:
        IO.println ("Operação inválida");

}
}