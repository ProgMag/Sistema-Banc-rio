Sistema Bancário em Java
Este é um projeto simples em Java que simula o funcionamento de um terminal bancário. O programa permite que o usuário gerencie seu saldo por meio de um menu interativo no console.

Funcionalidades
O sistema oferece quatro opções principais:

Consultar Saldo: Exibe o valor atual disponível na conta.

Valor de Transferência: Permite retirar um valor da conta, desde que haja saldo suficiente.

Receber Valor: Adiciona um novo montante ao saldo atual.

Sair: Encerra a execução do programa.

Tecnologias Utilizadas
Java 17+ (ou versões superiores)

Scanner: Classe do pacote utilizada para a entrada de dados via teclado.java.util

Como executar
Certifique-se de ter o JDK (Java Development Kit) instalado em sua máquina.

Copie o código para um arquivo chamado .Main.java

Abra o terminal na pasta do arquivo e compile o código:

Bash
javac Main.java
Execute o programa:

Bash
java Main
Estrutura do Código
O código utiliza uma estrutura de repetição para manter o menu ativo até que o usuário escolha a opção de saída (4). O controle do saldo é feito em tempo real através de variáveis do tipo , garantindo precisão para valores decimais.whiledouble

Exemplo de Uso:
Entrada: "Digite seu nome: João"

Entrada: "Qual o seu saldo atualmente? 1000"

Operação: Escolher "2" (Transferir) e digitar "200".

Resultado: "Saldo atualizado: 800".
