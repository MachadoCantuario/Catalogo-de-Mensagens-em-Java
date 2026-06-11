import java.util.Scanner;

public class Catalogo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int reiniciar;
        int qtd_frase = 3;
        // vetores mensagens Periodicas:
        String msg_Matutino[] = {
                "Bom dia! Que o seu dia seja repleto de energia positiva, sorrisos sinceros e conquistas. Vá firme na direção dos seus sonhos!",
                "Bom dia! Passando para desejar que o seu dia seja leve, produtivo e cheio de boas surpresas. Sorria, hoje vai ser um dia incrível!",
                "Bom dia! Cada amanhecer é uma nova chance de recomeçar e fazer o nosso melhor. Que o seu dia seja ricamente abençoado!" };
        String msg_Vespertino[] = {
                "Boa tarde! Metade do dia já passou, mas ainda dá tempo de focar nos seus objetivos e terminar o dia com a sensaçao de dever cumprido. Força!",
                "Boa tarde! Passando para desejar que o restante do seu dia seja tranquilo, produtivo e cheio de boas energias. Pausa para um café e vamos em frente!",
                "Boa tarde! Que a pressa da rotina nao te impeça de ver a beleza das pequenas coisas. Que o seu restinho de dia seja abençoado e muito produtivo!" };
        String msg_Noturna[] = {
                "Boa noite! Hora de desligar o celular, desacelerar a mente e agradecer por tudo o que aconteceu hoje. Que o seu descanso seja profundo e restaurador.",
                "Boa noite! Passando para desejar que o seu sono seja leve, que os seus sonhos sejam bonitos e que você acorde com as energias totalmente renovadas. Fica bem!",
                "Boa noite! Feche os olhos com a certeza de que você deu o seu melhor hoje. Deixe as preocupações de lado e confie que o amanhã trará novas oportunidades. Durma bem!" };
        // Vetores mensagem de aaniversario:
        String msg_aniver_nome[] = {
                "Parabéns, [Nome]! Que seu novo ciclo seja cheio de saúde, conquistas e sorrisos. Feliz aniversário!",
                "Feliz aniversário, [Nome]! Tudo de melhor hoje e sempre. Aproveite muito o seu dia!",
                "Parabéns, [Nome]! Que Deus te abençoe com muita paz, amor e saúde. Um grande abraço!" };
        String msg_aniver_comum[] = { "Feliz aniversário! Felicidades sempre!",
                "Parabéns pelo seu dia! Que Deus te abençoe com muita paz, amor, saúde e prosperidade. Um grande abraço!",
                "Parabéns por hoje! Que este novo ciclo traga ainda mais motivos para sorrir, caminhos abertos e muita saúde para desfrutar de cada conquista. Feliz aniversário!" };
        // Vetores Datas comemorativas:
        // Vetores trimestres:
        String datas_primeiro_tri[] = { "1.Confraternizaçao Universal (01 de Janeiro) ",
                "2.Carnaval (16 e 17 de Fevereiro)", "3.Quarta-feira de Cinzas (18 de Fevereiro)",
                "4.Dia das Mulheres (8 de Março)", "5.Dia do Consumidor (15 de Março)" };
        String datas_segundo_tri[] = { "1.Dia da mentira (01 de Abril)", "2.Sexta-feira santa (03 de Abril)",
                "3.Páscoa (05 de Abril)", "4.Tiradentes (21 de abril)", "5.Dia Mundial do Trabalho (01 de Maio)",
                "6.Dia das Mães (10 de Maio)", "7.Corpus Christi (04 de junho)", "8.Dia dos namorados (12 de junho)",
                "9.Dia do Orgulho Lgbt (28 de junho)" };
        String datas_terceiro_tri[] = { "1.Dia do Amigo (20 de Julho)", "2.Dia dos Pais (09 de Agosto)",
                "3.Independência do Brasil (07 de Setembro)", "4.Dia do Cliente (15 de Setembro)" };
        String datas_quarto_tri[] = { "1.Dia das Crianças (12 de Outubro)", "2.Halloween (31 de Outubro)",
                "3.Proclamação da República (15 de Novembro)", "4.Consciência Negra (20 de Novembro)",
                "5.Black Friday (27 de Novembro)", "6.Natal (25 de Dezembro)",
                "7.Véspera de Ano Novo (31 de Dezembro" };

        // Vetores pimeiro trimestre:
        String confratUni[] = {
                "Passando para desejar um ótimo feriado de Confraternizaçao Universal. Que este dia 1 de janeiro traga paz, uniao e energias renovadas para todos no grupo. Um excelente ano novo.",
                "Desejo uma ótima Confraternizaçao Universal a todos do grupo. Que este dia 1 de janeiro marque o início de um ciclo de muito respeito, empatia e grandes realizaçoes para nós.",
                "Que a uniao e a paz da Confraternização Universal guiem nosso ano. Um excelente dia 1 de janeiro e um ótimo feriado para todo mundo." };
        String carnaval[] = {
                "O Carnaval chegou para colorir o nosso caminho e trazer leveza para a nossa rotina. Que esses dias preencham o nosso coração de alegria!",
                "Que o feriado renove as nossas forças e cuide da nossa paz, seja na folia ou no aconchego do nosso descanso.",
                "Tempo de celebrar a nossa liberdade e espalhar sorrisos. Que a energia do Carnaval contagie o nosso ano inteiro e desperte o nosso melhor lado!" };
        String quarta_cinzas[] = {
                "A Quarta-feira de Cinzas nos convida a olhar para dentro. Que este dia silencie a mente e desperte o desejo de renovação e reflexão.",
                "Momento de desacelerar o ritmo, agradecer e pedir sabedoria para a jornada. Que a paz guie o nosso recomeço hoje.",
                "Que a reflexão deste dia toque o coração e transforme atitudes, fortalecendo a nossa fé para tudo o que está por vir." };
        String dia_das_mulheres[] = {
                "Dia de celebrar a força da mulher! A coragem e a resiliência que transformam o mundo todos os dias. Parabéns pelo seu dia! Feliz dia da Mulher.",
                "Que a nossa admiração e respeito por todas as mulheres não fiquem restritos a hoje, mas se fortaleçam a cada amanhecer. Parabéns!",
                "Uma homenagem a quem, com sensibilidade e firmeza, inspira e lidera caminhos. Feliz Dia da Mulher!" };
        String consumidor[] = {
                "A sua confiança é o combustível que nos move a entregar sempre o melhor. Obrigado por caminhar com a gente neste Dia do Consumidor!",
                "Mais do que clientes, parceiros de jornada. Hoje o nosso agradecimento especial vai para você, que faz toda a diferença no nosso dia a dia. Feliz dia do consumidor!",
                "Neste Dia do Consumidor, reafirmamos o compromisso de oferecer qualidade, respeito e dedicação em cada detalhe. Obrigado pela preferência!" };
        // Vetores segundo Trimeste
        String dia_da_mentira[] = {
                "O Dia da Mentira chegou para nos lembrar de levar a vida com mais leveza e bom humor. Cuidado para não cair em nenhuma pegadinha hoje!",
                "Que neste 1º de Abril os sorrisos sejam verdadeiros e as mentiras sirvam apenas para arrancar boas risadas de quem amamos.",
                "Dia de brincadeiras, risadas e histórias mirabolantes. Que o Dia da Mentira traga muita diversão e descontração para o nosso dia!" };

        String sexta_santa[] = {
                "A Sexta-feira Santa nos convida a refletir sobre o maior sacrifício de amor da história. Que este dia seja de profunda gratidão e respeito.",
                "Momento de silenciar o coração, agradecer pela nossa redenção e renovar a fé na promessa de dias melhores. Uma abençoada Sexta-feira Santa.",
                "Que a paz e a luz deste dia sagrado entrem em nossos lares, trazendo harmonia, união e reflexão para toda a família." };

        String pascoa[] = {
                "A Páscoa celebra a ressurreição, a renovação da vida e a vitória da esperança. Que o seu domingo seja repleto de paz, amor e renascimento!",
                "Desejo uma feliz e abençoada Páscoa a todos! Que o verdadeiro significado desta data traga união, fé e muitos momentos doces em família.",
                "Que a alegria da ressurreição preencha nossos corações de gratidão e transforme nossa rotina com energias renovadas. Feliz Páscoa!" };

        String tiradentes[] = {
                "Hoje relembramos a coragem de Tiradentes, que lutou pela liberdade e pelos ideais de uma nação. Que seu legado inspire nossa cidadania.",
                "O feriado de Tiradentes nos recorda a importância de defender nossos direitos e valorizar a história do nosso país com orgulho e respeito.",
                "Que o espírito de união e a busca por um Brasil melhor e mais justo guiem as nossas atitudes neste dia de Tiradentes." };

        String dia_do_trabalho[] = {
                "Neste Dia Mundial do Trabalho, prestamos nossa homenagem a todos que, com dedicação e esforço diário, constroem um futuro melhor.",
                "Parabéns pelo seu dia! Que o seu trabalho seja sempre valorizado, reconhecido e fonte de orgulho, crescimento e grandes realizações.",
                "Que o Dia do Trabalhador traga o merecido descanso e renove as energias para que continuemos a trilhar caminhos de sucesso e prosperidade." };

        String dia_das_maes[] = {
                "Dia de celebrar o amor mais puro, incondicional e protetor que existe: o amor de mãe. Obrigado por ser nossa rocha, guia e porto seguro.",
                "Às mães que com dedicação, carinho e força moldam o nosso mundo, desejamos um dia maravilhoso e repleto do reconhecimento que merecem.",
                "Uma homenagem especial a todas as mães que inspiram nossas vidas com sua sensibilidade e dedicação sem limites. Feliz Dia das Mães!" };

        String corpus_christi[] = {
                "O dia de Corpus Christi nos convida a celebrar o mistério da Eucaristia e a fortalecer nossa comunhão com o próximo através da fé.",
                "Que a solenidade de Corpus Christi traga paz aos nossos corações e nos lembre da importância da partilha, do amor e do respeito mútuo.",
                "Momento de expressar nossa devoção profunda e pedir que as bênçãos deste dia iluminem e protejam nossas famílias com muita harmonia." };

        String dia_dos_namorados[] = {
                "Feliz Dia dos Namorados! Que o amor, a cumplicidade e o respeito que unem vocês se fortaleçam e cresçam a cada novo amanhecer.",
                "Hoje celebramos o carinho, as risadas compartilhadas e a beleza de ter alguém especial ao lado para caminhar pela vida. Viva o amor!",
                "Que o Dia dos Namorados seja repleto de gestos sinceros, abraços apertados e a certeza de que o amor verdadeiro supera qualquer desafio." };

        String orgulho_lgbt[] = {
                "O Dia do Orgulho LGBT nos lembra que o amor, o respeito e a igualdade devem prevalecer sempre, acima de qualquer preconceito.",
                "Celebrar o orgulho é defender o direito de cada pessoa ser livre e autêntica. Que o respeito e a diversidade coloram o nosso mundo.",
                "Neste Dia do Orgulho, reafirmamos o compromisso com uma sociedade mais inclusiva, acolhedora e justa para todas as identidades." };
        // Vetores terceiro trimestre:
        String dia_do_amigo[] = {
                "Um brinde aos amigos que tornam os dias mais leves e a vida muito mais feliz. Obrigado por fazer parte da minha jornada!",
                "Amizade verdadeira é aquela que o tempo não apaga e a distância não afasta. Feliz Dia do Amigo a todos os parceiros de vida!",
                "Ter amigos é ter um porto seguro para compartilhar risadas, segredos e momentos inesquecíveis. Um feliz Dia do Amigo!" };

        String dia_dos_pais[] = {
                "Feliz Dia dos Pais! Que este dia seja repleto de amor, carinho e reconhecimento por toda a dedicação, força e cuidado dedicados à família.",
                "Ao meu pai, que é meu exemplo de vida, porto seguro e grande inspiração: muito obrigado por tudo. Um abençoado Dia dos Pais!",
                "Dia de celebrar aquele que protege, ensina com paciência e ama incondicionalmente. Uma homenagem especial a todos os pais!" };

        String independencia_brasil[] = {
                "Neste 7 de Setembro, celebramos a nossa história e o orgulho de sermos brasileiros. Que possamos construir juntos um país cada vez melhor.",
                "O Dia da Independência do Brasil nos convida a refletir sobre a nossa liberdade e o compromisso diário com a cidadania e o progresso.",
                "Que o espírito de união, garra e esperança do povo brasileiro continue a guiar nossa nação rumo a um futuro brilhante. Viva o Brasil!" };
        // Vetores quarto Trimestre:
        String dia_das_criancas[] = {
                "Que o Dia das Crianças nos lembre da beleza de olhar o mundo com pureza, curiosidade e alegria. Parabéns a todos os pequenos!",
                "Dia de celebrar a imaginação sem limites, os sorrisos sinceros e a energia contagiante que as crianças trazem para as nossas vidas.",
                "Que a doçura e a vivacidade da infância permaneçam vivas no coração de cada um de nós hoje e sempre. Feliz Dia das Crianças!" };

        String halloween[] = {
                "O Halloween chegou trazendo muitas gostosuras, travessuras e uma dose de diversão misteriosa. Prepare a sua fantasia!",
                "Que a noite de hoje seja cheia de feitiços de alegria, poções de gargalhadas e sustos que terminam em boas risadas. Feliz Halloween!",
                "Dia de liberar a imaginação, contar histórias assustadoras e curtir o clima mágico e divertido do Dia das Bruxas!" };

        String proclamacao_republica[] = {
                "Neste 15 de Novembro, relembramos o marco histórico que moldou a nossa nação. Que a democracia e a cidadania guiem nosso futuro.",
                "A Proclamação da República nos convida a exercer o nosso papel ativo na construção de um país mais justo, livre e igualitário para todos.",
                "Dia de valorizar nossa história e renovar o compromisso com os valores republicanos e o progresso do nosso Brasil. Viva a República!" };

        String consciencia_negra[] = {
                "O Dia da Consciência Negra é um momento de reflexão, valorização da cultura afro-brasileira e fortalecimento da luta contra o racismo.",
                "Celebrar esta data é reconhecer a importância histórica, a resistência e a contribuição fundamental do povo negro na construção do país.",
                "Que o respeito, a igualdade de direitos e a justiça prevaleçam todos os dias, tornando nossa sociedade verdadeiramente inclusiva." };

        String black_friday[] = {
                "A Black Friday começou! Aproveite as melhores oportunidades e descontos imperdíveis para garantir aquilo que você tanto deseja.",
                "Dia de conferir as ofertas exclusivas e fazer suas compras com planejamento e ótimas vantagens. Excelentes compras a todos!",
                "As promoções mais esperadas do ano chegaram para renovar o estoque com economia. Não perca os super descontos desta Black Friday!" };

        String natal[] = {
                "Que a magia e o verdadeiro espírito do Natal preencham o seu lar de amor, paz e união. Desejo um Feliz Natal abençoado a todos!",
                "Momento de confraternizar, renovar a esperança e agradecer pelo carinho de quem amamos. Que o seu Natal seja iluminado e muito feliz!",
                "Que o nascimento de Jesus traga luz para os nossos caminhos, harmonia nas famílias e um coração cheio de gratidão. Feliz Natal!" };

        String vespera_ano_novo[] = {
                "Nesta Véspera de Ano Novo, olhamos para trás com gratidão por tudo o que vivemos e abrimos o coração para as promessas de um novo ciclo.",
                "Contagem regressiva para recomeços, novas chances e muitos sonhos a realizar. Que a virada de ano seja repleta de alegria e boas energias!",
                "Que os últimos momentos deste ano sejam celebrados com quem amamos, brindando à chegada de um ano novo próspero e cheio de paz!" };
        do {
            // Menu inicial:
            System.out.println("--------Menu--------");
            System.out.println("<1> Mensagens Diarias");
            System.out.println("<2> Mensagens Parabenizatórias");
            System.out.println("<3> Mensagens Datas Comemorativas");
            System.out.printf("--------> Opçao: ");

            int op_menu = sc.nextInt();
            sc.nextLine();
            while (op_menu > 3 || op_menu < 1) {
                System.out.printf("%nErro opçao inválida, Digite novamente: ");
                op_menu = sc.nextInt();
                sc.nextLine();
            }
            switch (op_menu) {
                // Mensagem Diaria:
                case 1:
                    System.out.printf("Escolha um Periodo do dia: %n<1> Matutino %n<2> Vespertino %n<3> Noturno ");
                    System.out.printf("%n--------> Opçao: ");
                    int op_turno = sc.nextInt();
                    sc.nextLine();
                    while (op_turno > 3 || op_turno < 1) {
                        System.out.printf("%nErro opçao inválida, Digite novamente: ");
                        op_turno = sc.nextInt();
                        sc.nextLine();
                    }
                    switch (op_turno) {
                        case 1:
                            for (int i = 0; i < msg_Matutino.length; i++) {
                                System.out.printf("%n%s", msg_Matutino[i]);
                            }
                            break;
                        case 2:
                            for (int i = 0; i < msg_Vespertino.length; i++) {
                                System.out.printf("%n%s", msg_Vespertino[i]);

                            }
                            break;
                        case 3:
                            for (int i = 0; i < msg_Noturna.length; i++) {
                                System.out.printf("%n%s", msg_Noturna[i]);
                            }
                            break;

                    }
                    break;
                // Mensagem parabenizatoria:
                case 2:
                    System.out.printf(
                            "%n------>Escolha uma opçao: %n<1> Mensagem com o nome do aniversariante %n<2> Mensgem parabenizatória comum");
                    System.out.printf("%n------>Opçao: ");
                    int op_aniversario = sc.nextInt();
                    sc.nextLine();
                    while (op_aniversario > 2 || op_aniversario < 1) {
                        System.out.printf("%nErro opçao inválida, Digite novamente: ");
                        op_aniversario = sc.nextInt();
                    }
                    switch (op_aniversario) {
                        case 1:
                            System.out.printf("------>Digite o nome do aniversariante:");
                            String nome_aniversariante = sc.nextLine();
                            System.out.printf("%n");
                            for (int i = 0; i < msg_aniver_nome.length; i++) {
                                String msg_aniver_formada = msg_aniver_nome[i].replace("[Nome]", nome_aniversariante);
                                System.out.printf("%d.%s%n", (i + 1), msg_aniver_formada);
                            }
                            break;
                        case 2:
                            for (int i = 0; i < msg_aniver_comum.length; i++) {
                                System.out.printf("%d.%s%n", (i + 1), msg_aniver_comum[i]);
                            }
                            break;
                    }
                    break;

                case 3:
                    System.out.printf(
                            "%n------>Escolha um trimestre do ano: %n<1> 1ºTrimestre (Janeiro,Feveriro,Março)%n<2> 2ºTrimestre (Abril,Maio,Junho)%n<3> 3ºTrimestre (julho,Agosto,Setembro)%n<4> 4ºTrimeste (Outubro,Novembro,Dezembro) ");
                    System.out.printf("%n------>Opçao: ");
                    int op_trimestre = sc.nextInt();
                    sc.nextLine();
                    while (op_trimestre > 4 || op_trimestre < 1) {
                        System.out.printf("%nErro opçao inválida, Digite novamente: ");
                        op_aniversario = sc.nextInt();
                        sc.nextLine();
                    }
                    switch (op_trimestre) {
                        case 1:
                            System.out.println(" -------Escolha o Feriado desejado------- ");
                            System.out.println("\n");

                            for (int i = 0; i < datas_primeiro_tri.length; i++) {
                                System.out.println(datas_primeiro_tri[i]);
                            }
                            // entrada de dados
                            System.out.printf("%n-------> Numero da Data desejada:  ");
                            int feriado_primeiro_tri = sc.nextInt();
                            sc.nextLine();

                            while (feriado_primeiro_tri > 5 || feriado_primeiro_tri < 1) {
                                System.out.println("Erro, Número invalido, digite novamente:");
                                feriado_primeiro_tri = sc.nextInt();
                                sc.nextLine();
                            }
                            // Feriados Primeiro trimestre:
                            switch (feriado_primeiro_tri) {
                                case 1:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_primeiro_tri[0]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), confratUni[i]);
                                        System.out.println("\n");
                                    }
                                    break;

                                case 2:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_primeiro_tri[1]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), carnaval[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                                case 3:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_primeiro_tri[2]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), quarta_cinzas[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                                case 4:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_primeiro_tri[3]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), dia_das_mulheres[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                                case 5:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_primeiro_tri[4]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), consumidor[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                            }
                            break;
                        // Feriados segundo trimestre
                        case 2:
                            System.out.println(" -------Escolha o Feriado desejado------- ");
                            System.out.printf("%n");

                            for (int i = 0; i < datas_segundo_tri.length; i++) {
                                System.out.println(datas_segundo_tri[i]);
                            }
                            // Entradada de dados
                            System.out.printf("%n-------> Numero da data desejada:  ");
                            int feriado_segundo_tri = sc.nextInt();
                            sc.nextLine();

                            while (feriado_segundo_tri > 9 || feriado_segundo_tri < 1) {
                                System.out.println("Erro, Número invalido, digite novamente:");
                                feriado_segundo_tri = sc.nextInt();
                                sc.nextLine();
                            }
                            // Feriados Segundo trimestre (data por data):
                            switch (feriado_segundo_tri) {
                                case 1:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_segundo_tri[0]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), dia_da_mentira[i]);
                                        System.out.println("\n");
                                    }
                                    break;

                                case 2:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_segundo_tri[1]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), sexta_santa[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                                case 3:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_segundo_tri[2]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), pascoa[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                                case 4:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_segundo_tri[3]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), tiradentes[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                                case 5:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_segundo_tri[4]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), dia_do_trabalho[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                                case 6:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_segundo_tri[5]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), dia_das_maes[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                                case 7:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_segundo_tri[6]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), corpus_christi[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                                case 8:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_segundo_tri[7]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), dia_dos_namorados[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                                case 9:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_segundo_tri[8]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), orgulho_lgbt[i]);
                                        System.out.println("\n");
                                    }
                                    break;

                            }
                            break;
                        // Feriados terceiro trimeste:
                        case 3:
                            System.out.println(" -------Escolha o Feriado desejado------- ");
                            System.out.println("\n");

                            for (int i = 0; i < datas_terceiro_tri.length; i++) {
                                System.out.println(datas_terceiro_tri[i]);
                            }
                            // Entradada de dados
                            System.out.printf("%n-------> Numero da data desejada:  ");
                            int feriado_terceiro_tri = sc.nextInt();
                            sc.nextLine();

                            while (feriado_terceiro_tri > 5 || feriado_terceiro_tri < 1) {
                                System.out.println("Erro, Número invalido, digite novamente:");
                                feriado_terceiro_tri = sc.nextInt();
                                sc.nextLine();
                            }
                            // Feriados terceiro trimestre (data por data):
                            switch (feriado_terceiro_tri) {
                                case 1:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_terceiro_tri[0]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), dia_do_amigo[i]);
                                        System.out.println("\n");
                                    }
                                    break;

                                case 2:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_terceiro_tri[1]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), dia_dos_pais[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                                case 3:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_terceiro_tri[2]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), independencia_brasil[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                            }
                            break;
                        // Feriados quarto trimestre(data por data):
                        case 4:
                            System.out.println(" -------Escolha o Feriado desejado------- ");
                            System.out.println("\n");

                            for (int i = 0; i < datas_quarto_tri.length; i++) {
                                System.out.println(datas_quarto_tri[i]);
                            }
                            // Entradada de dados
                            System.out.printf("%n-------> Numero da data desejada:  ");
                            int feriado_quarto_tri = sc.nextInt();
                            sc.nextLine();

                            while (feriado_quarto_tri > 7 || feriado_quarto_tri < 1) {
                                System.out.println("Erro, Número invalido, digite novamente:");
                                feriado_terceiro_tri = sc.nextInt();
                                sc.nextLine();
                            }
                            // Feriados quarto trimestre(data por data):
                            switch (feriado_quarto_tri) {
                                case 1:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_quarto_tri[0]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), dia_das_criancas[i]);
                                        System.out.println("\n");
                                    }
                                    break;

                                case 2:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_quarto_tri[1]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), halloween[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                                case 3:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_quarto_tri[2]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), proclamacao_republica[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                                case 4:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_quarto_tri[3]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), consciencia_negra[i]);
                                        System.out.println("\n");
                                    }
                                    break;

                                case 5:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_quarto_tri[4]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), black_friday[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                                case 6:
                                    System.out.printf("%n");
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_quarto_tri[5]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), natal[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                                case 7:
                                    System.out.printf("----- Opçoes de frase para: %s-----", datas_quarto_tri[6]);
                                    System.out.printf("%n");
                                    for (int i = 0; i < qtd_frase; i++) {
                                        System.out.printf("%d.%s", (i + 1), vespera_ano_novo[i]);
                                        System.out.println("\n");
                                    }
                                    break;
                            }
                            break;

                    }
                default:
                    break;
            }

            System.out.printf("%n----- Deseja reiniciar o Catalogo? ----- %n<1> Sim %n<2> Nao");
            System.out.printf("%n--------> Opçao: ");
            reiniciar = sc.nextInt();
        } while (reiniciar == 1);
        System.out.println("-----Fim de programa-----");
        sc.close();
    }

}
