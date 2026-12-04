import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // ===== 1) CABEÇALHO =====
        Cabecalho cabecalho = new Cabecalho();
        cabecalho.faculdade = "UNIFAN";
        cabecalho.aluno = "Pedro Paulo Xavier Aguiar Teles";
        cabecalho.professor = "Brenno Pimenta da Costa";
        cabecalho.tema = "Animais";
        cabecalho.escrevaCabecalho();

        // ===== 2) LISTA COM AS 15 QUESTÕES =====
        ArrayList<Questao> questoes = criarQuestoes();

        // ===== 3) APLICAÇÃO DO QUIZ =====
        int acertos = 0;

        for (int i = 0; i < questoes.size(); i++) {
            Questao questao = questoes.get(i);

            System.out.println("---------- QUESTÃO " + (i + 1) + " DE " + questoes.size() + " ----------");
            questao.escrevaQuestao();

            String resposta = questao.leiaResposta();

            // isCorreta() mostra se acertou ou errou e retorna true/false
            if (questao.isCorreta(resposta)) {
                acertos++;
            }
        }

        // ===== 4) RESULTADO FINAL =====
        // 100.0 (e não 100) para a divisão ser feita com casas decimais
        double mediaAcerto = (acertos * 100.0) / questoes.size();

        System.out.println("==================================================");
        System.out.println("                RESULTADO FINAL");
        System.out.println("==================================================");
        System.out.println("Questões acertadas: " + acertos + " de " + questoes.size());
        System.out.printf("Média de acerto: %.2f%%%n", mediaAcerto);
        System.out.println();
        System.out.println("Obrigado por participar do Quiz! Até a próxima!");
        System.out.println("==================================================");
    }

    // Cria as 15 questões do Quiz e devolve todas dentro de uma lista
    public static ArrayList<Questao> criarQuestoes() {
        ArrayList<Questao> questoes = new ArrayList<>();

        Questao q1 = new Questao();
        q1.pergunta = "Qual é o maior animal do mundo?";
        q1.opcaoA = "A) Elefante";
        q1.opcaoB = "B) Baleia-azul";
        q1.opcaoC = "C) Girafa";
        q1.opcaoD = "D) Tubarão-branco";
        q1.opcaoE = "E) Hipopótamo";
        q1.correta = "B";
        questoes.add(q1);

        Questao q2 = new Questao();
        q2.pergunta = "Qual animal é conhecido como o \"rei da selva\"?";
        q2.opcaoA = "A) Tigre";
        q2.opcaoB = "B) Elefante";
        q2.opcaoC = "C) Leão";
        q2.opcaoD = "D) Gorila";
        q2.opcaoE = "E) Urso";
        q2.correta = "C";
        questoes.add(q2);

        Questao q3 = new Questao();
        q3.pergunta = "Quantas patas tem uma aranha?";
        q3.opcaoA = "A) 8";
        q3.opcaoB = "B) 6";
        q3.opcaoC = "C) 4";
        q3.opcaoD = "D) 10";
        q3.opcaoE = "E) 12";
        q3.correta = "A";
        questoes.add(q3);

        Questao q4 = new Questao();
        q4.pergunta = "Qual inseto produz o mel que consumimos?";
        q4.opcaoA = "A) Formiga";
        q4.opcaoB = "B) Mosca";
        q4.opcaoC = "C) Borboleta";
        q4.opcaoD = "D) Abelha";
        q4.opcaoE = "E) Joaninha";
        q4.correta = "D";
        questoes.add(q4);

        Questao q5 = new Questao();
        q5.pergunta = "Qual é o animal terrestre mais rápido do mundo?";
        q5.opcaoA = "A) Leão";
        q5.opcaoB = "B) Cavalo";
        q5.opcaoC = "C) Zebra";
        q5.opcaoD = "D) Lobo";
        q5.opcaoE = "E) Guepardo";
        q5.correta = "E";
        questoes.add(q5);

        Questao q6 = new Questao();
        q6.pergunta = "Qual animal tem o pescoço mais comprido?";
        q6.opcaoA = "A) Camelo";
        q6.opcaoB = "B) Girafa";
        q6.opcaoC = "C) Avestruz";
        q6.opcaoD = "D) Cavalo";
        q6.opcaoE = "E) Lhama";
        q6.correta = "B";
        questoes.add(q6);

        Questao q7 = new Questao();
        q7.pergunta = "Qual destes animais é um mamífero?";
        q7.opcaoA = "A) Golfinho";
        q7.opcaoB = "B) Tubarão";
        q7.opcaoC = "C) Sardinha";
        q7.opcaoD = "D) Polvo";
        q7.opcaoE = "E) Camarão";
        q7.correta = "A";
        questoes.add(q7);

        Questao q8 = new Questao();
        q8.pergunta = "Qual animal é famoso por mudar de cor para se camuflar?";
        q8.opcaoA = "A) Sapo";
        q8.opcaoB = "B) Tartaruga";
        q8.opcaoC = "C) Coelho";
        q8.opcaoD = "D) Camaleão";
        q8.opcaoE = "E) Pato";
        q8.correta = "D";
        questoes.add(q8);

        Questao q9 = new Questao();
        q9.pergunta = "Como se chama o filhote da vaca?";
        q9.opcaoA = "A) Potro";
        q9.opcaoB = "B) Cordeiro";
        q9.opcaoC = "C) Bezerro";
        q9.opcaoD = "D) Leitão";
        q9.opcaoE = "E) Cabrito";
        q9.correta = "C";
        questoes.add(q9);

        Questao q10 = new Questao();
        q10.pergunta = "Qual ave é conhecida como símbolo da paz?";
        q10.opcaoA = "A) Águia";
        q10.opcaoB = "B) Corvo";
        q10.opcaoC = "C) Papagaio";
        q10.opcaoD = "D) Coruja";
        q10.opcaoE = "E) Pomba";
        q10.correta = "E";
        questoes.add(q10);

        Questao q11 = new Questao();
        q11.pergunta = "Qual animal dorme de cabeça para baixo?";
        q11.opcaoA = "A) Morcego";
        q11.opcaoB = "B) Coruja";
        q11.opcaoC = "C) Gato";
        q11.opcaoD = "D) Macaco";
        q11.opcaoE = "E) Cachorro";
        q11.correta = "A";
        questoes.add(q11);

        Questao q12 = new Questao();
        q12.pergunta = "Qual animal carrega a sua casa nas costas?";
        q12.opcaoA = "A) Lagarta";
        q12.opcaoB = "B) Minhoca";
        q12.opcaoC = "C) Caracol";
        q12.opcaoD = "D) Formiga";
        q12.opcaoE = "E) Grilo";
        q12.correta = "C";
        questoes.add(q12);

        Questao q13 = new Questao();
        q13.pergunta = "Qual destes animais respira por brânquias?";
        q13.opcaoA = "A) Baleia";
        q13.opcaoB = "B) Golfinho";
        q13.opcaoC = "C) Pinguim";
        q13.opcaoD = "D) Foca";
        q13.opcaoE = "E) Peixe";
        q13.correta = "E";
        questoes.add(q13);

        Questao q14 = new Questao();
        q14.pergunta = "Quantas patas tem um inseto?";
        q14.opcaoA = "A) 4";
        q14.opcaoB = "B) 6";
        q14.opcaoC = "C) 8";
        q14.opcaoD = "D) 10";
        q14.opcaoE = "E) 2";
        q14.correta = "B";
        questoes.add(q14);

        Questao q15 = new Questao();
        q15.pergunta = "Qual animal é famoso por ser muito lento?";
        q15.opcaoA = "A) Coelho";
        q15.opcaoB = "B) Cavalo";
        q15.opcaoC = "C) Guepardo";
        q15.opcaoD = "D) Bicho-preguiça";
        q15.opcaoE = "E) Macaco";
        q15.correta = "D";
        questoes.add(q15);

        return questoes;
    }
}
