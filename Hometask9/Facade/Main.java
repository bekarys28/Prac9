package Hometask9.Facade;

// Client
public class Main {
    public static void main(String[] args) {
        HomeTheaterFacade facade = new HomeTheaterFacade();

        facade.watchMovie();
        facade.playGame();
        facade.stopAll();
    }
}