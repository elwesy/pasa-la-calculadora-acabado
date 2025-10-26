import java.util.Scanner;

public class Program {
    //Realizamos una funcion para la fila
    public static int rowOf(int n) {
        return 3 - ((n - 1) / 3);
    }
    //Realizamos funcion para la columna
    public static int colOf(int n) {
        return ((n - 1) % 3) + 1;
    }

    public static boolean isvalidMove(int last, int chosen, boolean firstmove) {
        if (firstmove) return true;//aqui hago que el primer movimiento sea siempre valido
        if (chosen == last) return true;
        int rNew = rowOf(chosen);
        int cNew = colOf(chosen);
        int rLast = rowOf(last);
        int cLast = colOf(last);
        return (rNew == rLast || cNew == cLast);//misma fila o columna

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("==================================");
        System.out.println("        PASS THE CALCULATOR");
        System.out.println("==================================");
        System.out.println("Game for 2 or 3 players");
        System.out.println("You have to choose the game limit (10 to 99)");
        System.out.println("Each player will choose a number from 1 to 9");
        System.out.println("Must be in the same row or column as the previous one (calculator layout)");
        System.out.println("Whoever equals or exceeds the game goal loses");
        System.out.println(" Layout");
        System.out.println("7  8  9");
        System.out.println("4  5  6");
        System.out.println("1  2  3");
        Player player1;
        Player player2;
        Player player3 = null;//si dejo esto sin el null y no juegan tres me da error despues
        int numPlayers = 0;//para entrar en el bucle
        do {//aqui las dos opciones que tenia eran o bien hacerlo sin do y obligar a entrar en el bucle desde fuera o simplemente usar el do que se que al menos la primnera vez lo hace
            System.out.println("\nHow many players are going to play?");
            numPlayers = sc.nextInt();
        } while (numPlayers < 2 || numPlayers > 3);
        //Pedir nombre del primer jugador usare la clase player
        System.out.println("Introduce player 1 name");
        String player1Name = sc.next();
        player1 = new Player (player1Name);
        //pedimos nombre del segundo jugaor
        System.out.println("Introduce player 2 name");
        String player2Name = sc.next();
        player2 = new Player(player2Name);
        //Como pueden jugar hasta 3 compruebo
        if (numPlayers == 3) {
            System.out.println("Introduce player 3 name");
            String player3Name = sc.next();
            player3 = new Player(player3Name);//creo el objeto solo cuando se que juegan 3
        }
        //mostramos jugadores
        System.out.println(player1.getName() + " " + player2.getName());
        if (numPlayers == 3) {
            System.out.println(player3.getName());
        }
        int goal = 0;//creo goal para delimitar el objetivo del juego
        do {
            System.out.println("Introduce the goal number");
            goal = sc.nextInt();
            if (goal == -1) {
                goal = (int) (Math.random() * 90) + 10;
                System.out.println("The goal number is " + goal);
                break;
            }
            if (goal < 10 || goal > 99) {
                System.out.println("Invalid goal");
            }
        } while (goal < 10 || goal > 99);
        System.out.println("The goal of the game is: " + goal);
        //logica de la calculadora
        int total = 0;//iniciamos todas las variables que vayamos a necesitar
        int lastNumber = 0;
        boolean firstMove = true;
        int currentTurn = 1;
        while (true) {
            Player current;
            if (currentTurn == 1) {
                current = player1;
            } else if (currentTurn == 2) {
                current = player2;
            } else {
                current = player3;
            }
            int chosen = 0;
            do {
                System.out.println(current.getName()+"\nlast number: "+lastNumber+" choose a number 1-9");
                chosen = sc.nextInt();
                if (chosen < 1 || chosen > 9) {
                    System.out.println("Invalid choice");

                }
            } while (chosen < 1 || chosen > 9);
            //Validamos la jugada
            boolean valid = isvalidMove(lastNumber, chosen, firstMove);
            if (!valid) {
                System.out.println("Invalid move");
                System.out.println("Try again");
                continue;//repiet el mismo jugador (si no es valido imprime un aviso y salta al siguiente ciclo SIN cambiar de jugador)
            }
            //actualizamos el total
            total += chosen;
            lastNumber = chosen;
            firstMove = false;
            System.out.println("current total: " + total + "\n Last number: " + lastNumber);

            //Comprobamos si alguien pierde
            if (total >= goal) {
                System.out.println(current.getName() + " game over ==> " + total);
                break;
            }
            //cambio turno
            if (numPlayers==2){
                if (currentTurn == 1){
                    currentTurn = 2;
                }else{
                    currentTurn = 1;
                }
            }else{
                if (currentTurn == 1){
                    currentTurn = 2;
                }else if(currentTurn == 2){
                    currentTurn = 3;
                }else{
                    currentTurn = 1;
                }

            }


        }

    }
}



