package Hometask9.Facade;

// Facade
class HomeTheaterFacade {
    private TV tv = new TV();
    private AudioSystem audio = new AudioSystem();
    private DVDPlayer dvd = new DVDPlayer();
    private GameConsole game = new GameConsole();

    public void watchMovie() {
        tv.on();
        audio.on();
        dvd.play();
    }

    public void stopAll() {
        dvd.stop();
        audio.off();
        tv.off();
    }

    public void playGame() {
        tv.on();
        game.start();
    }
}
