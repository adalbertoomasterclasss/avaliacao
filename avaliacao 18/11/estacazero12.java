/*c) Em uma eleição sindical concorreram ao cargo de presidente três candidatos (A, B e C). 
Durante a apuração dos votos foram computados votos nulos e votos em branco, além dos votos
 válidos para cada candidato. Deve ser criado um programa de computador que efetue a leitura 
 da quantidade de votos válidos para cada candidato, além de efetuar também a leitura da quantidade
de votos nulos e votos em branco. Ao final o programa deve apresentar o número total de eleitores, 
 considerando votos válidos, nulos e em branco; o percentual correspondente de votos válidos em relação
à quantidade de eleitores; o percentual correspondente de votos válidos do candidato A em relação
 à quantidade de eleitores; o percentual correspondente de votos válidos do candidato B em relação
 à quantidade de eleitores; o percentual correspondente de votos válidos do candidato C em relação
 à quantidade de eleitores; o percentual correspondente de votos nulos em relação à quantidade de
 eleitores; e por último o percentual correspondente de votos em branco em relação à quantidade de eleitores.
 */
void main(){
    int A =Integer.parseInt(IO.readln("Informe a quantidade de votos do candidato A: "));
    int B =Integer.parseInt(IO.readln("Informe a quantidade de votos do candidato B: "));
    int C =Integer.parseInt(IO.readln("Informe a quantidade de votos do candidato C: "));
    int nul =Integer.parseInt(IO.readln("Informe a quantidade de votos nulos: "));
    int branco =Integer.parseInt(IO.readln("Informe a quantidade de votos em branco: "));
    int total= A+B+C +nul+branco;
    IO.println ("O número total de eleitores é: " + total);
    IO.println ("O percentual de votos válidos em relação aos eleitores é: " + (((A+B+C) * 100.0)/total  ));
    IO.println ("O percentual de votos válidos do candidato A  em relação aos eleitores é: " + (( A * 100.0)/total  ));
    IO.println ("O percentual de votos válidos do candidato B  em relação aos eleitores é: " + (( B * 100.0)/total  ));
    IO.println ("O percentual de votos válidos do candidato C  em relação aos eleitores é: " + (( C * 100.0)/total  ));

}