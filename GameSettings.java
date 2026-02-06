package practice_3;

import java.security.spec.RSAOtherPrimeInfo;

public class GameSettings {
    static int maxPlayers = 5;
    final String gameName;
    int currentPlayers;

    public GameSettings(String gameName) {
        this.gameName = gameName;
    }
    public static void setMaxPlayers(int someMaxPlayers) {
        maxPlayers = someMaxPlayers;
    }

     void addPlayer() {
        if (currentPlayers < maxPlayers) {
            currentPlayers++;
        }
    }

    public void printGameStatus() {
        System.out.println("Название игры: " + gameName);
        System.out.println("Максимально количество игроков: " + maxPlayers);
        System.out.println("Текущее количество игроков: " + currentPlayers);
    }



}
