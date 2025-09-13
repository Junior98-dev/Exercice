package exercice3;

public class Main {
    public static void main(String[] args) {
        SmartTV tv = new SmartTV("1.0");
        SmartSpeaker speaker = new SmartSpeaker("2.1");
        Router router = new Router("3.0");

        SmartHome home = new SmartHome();
        home.addDevice(tv);
        home.addDevice(speaker);
        home.addDevice(router);

    }

    //1 - Java interdit l’héritage multiple de classes → trop de conflits possibles.
    //2 - Les interfaces permettent un héritage multiple propre.
    //3 - Les conflits de default doivent être résolus dans la classe implémentante.
}
