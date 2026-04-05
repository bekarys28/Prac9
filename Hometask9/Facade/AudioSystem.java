package Hometask9.Facade;

class AudioSystem {
    void on() {
        System.out.println("Audio ON");
    }

    void off() {
        System.out.println("Audio OFF");
    }

    void volume(int v) {
        System.out.println("Volume: " + v);
    }
}
