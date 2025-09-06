import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class TicTacToeGame {

    public Deque<Player> players;
    public Board gameBoard;


    TicTacToeGame() {
        initializeGame();
    }

    public void initializeGame() {

        //creating 2 player

        players = new LinkedList<>();
        PlayingPeiceX crossPiece = new PlayingPeiceX();
        Player player1 = new Player("Player1",crossPiece);

        PlayingPieceO nullPiece = new PlayingPieceO();
        Player player2 = new Player("Player2", nullPiece);

        players.add(player1);
        players.add(player2);

        gameBoard = new Board(3);
    }

    public String startGame() {

        boolean noWinner = true;
        while (noWinner) {

            //take out the player whose turn is and remove the fron of deque and put in back

            Player playerTurn = players.removeFirst();
            gameBoard.printBoard();
            //get free space from the board

            List<Pair<Integer,Integer>> freeSpaces = gameBoard.getFreeCells();

            if(freeSpaces.isEmpty()) {
                noWinner = false;
                continue;
            }

            //read the user input

            System.out.println("Player:"+playerTurn.name+"Enter row and col");
            Scanner inputScanner = new Scanner(System.in);
            String s = inputScanner.nextLine();
            String[] values = s.split(",");

            int inputRow = Integer.valueOf(values[0]);
            int inputCol = Integer.valueOf(values[1]);


            // place the piece or add the piece
            boolean peiceAddedSuccessFully = gameBoard.addPiece(inputRow,inputCol,playerTurn.playingPiece);

            if(!peiceAddedSuccessFully) {
                System.out.println("inCorrected Position Chosen Please Try Again !!!");
                players.add(playerTurn);
                continue;
            }
            players.add(playerTurn);

            boolean winner = isThereWinner(inputRow, inputCol,playerTurn.playingPiece.pieceType);

            if(winner) {
                return playerTurn.name;
            }
        }
        return "tie";
    }

    public boolean isThereWinner(int row, int col , PieceType pieceType) {

        boolean rowMatch = true;
        boolean colMatch = true;
        boolean diaMatch = true;
        boolean antiDiaMatch = true;

        // for row matching
        for (int i =0; i< gameBoard.size; i++) {
             if(gameBoard.board[i][col] == null || gameBoard.board[i][col].pieceType != pieceType) {
                 rowMatch = false;
             }
        }

        // for col matching
        for (int i =0; i< gameBoard.size; i++) {
            if(gameBoard.board[row][i] == null || gameBoard.board[row][i].pieceType != pieceType) {
                colMatch = false;
            }
        }

        // for dia matching
        for (int i =0, j=0; i< gameBoard.size; i++, j++) {
            if(gameBoard.board[i][j] == null || gameBoard.board[i][j].pieceType != pieceType) {
                diaMatch = false;
            }
        }

        // for antiDia matching
        for (int i =0, j=gameBoard.size-1; i< gameBoard.size; i++, j--) {
            if(gameBoard.board[i][j] == null || gameBoard.board[i][j].pieceType != pieceType) {
                antiDiaMatch = false;
            }
        }

        return rowMatch | colMatch | diaMatch | antiDiaMatch;
    }

}
