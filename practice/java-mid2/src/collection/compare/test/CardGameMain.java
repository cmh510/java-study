package collection.compare.test;

import java.util.*;

public class CardGameMain {

    public static void main(String[] args) {
        Deck deck = new Deck();
        Player player1 = new Player("플레이어1");
        Player player2 = new Player("플레이어2");

        drow(player1, deck, player2);

        player1.showHand();
        player2.showHand();

        Player winner = getWinner(player1, player2);
        winnerPlayer(winner);
    }

    private static void drow(Player player1, Deck deck, Player player2) {
        for (int i = 0; i < 5; i++) {
            player1.drawCard(deck);
            player2.drawCard(deck);
        }
    }

    private static Player getWinner(Player player1, Player player2) {
        int sum1 = player1.rankSum();
        int sum2 = player2.rankSum();

        if (sum1 > sum2) {
            return player1;
        } else if (sum1 == sum2) {
            return null;
        } else {
            return player2;
        }
    }

    private static void winnerPlayer(Player winner) {
        if (winner != null) {
            System.out.println(winner.getName() + " 승리");
        } else {
            System.out.println("무승부");
        }
    }
}
