void main() {
    int total = 0;
    int quantidade = 0;

    int tempo = Integer.parseInt(IO.readln("Informe o tempo (negativo para sair): "));

    while (tempo >= 0) {
        total = total + tempo;
        quantidade = quantidade + 1;

        // lê o próximo, pra decidir se continua ou para
        tempo = Integer.parseInt(IO.readln("Informe o tempo (negativo para sair): "));
    }

    if (quantidade == 0) {
        IO.println("Nenhum cliente registrado.");
    } else {
        double media = (double) total / quantidade;
        IO.println("Media: " + media);

        if (media <= 10) {
            IO.println("Atendimento Agil");
        } else if (media <= 20) {
            IO.println("Atendimento Regular");
        } else {
            IO.println("Atendimento Lento: Reforcar a Equipe");
        }
    }
}