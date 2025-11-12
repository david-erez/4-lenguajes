package java;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        
        String[] emotions= {"happy", "sad", "angry"};
        String[] patterns = {"grr", "roar", "bark"};
        String[] sounds = {"birds", "wind", "water"};
        StringBuilder efecto = new StringBuilder("eco mode");
        StringBuilder description = new StringBuilder("sound of forest");
        ArrayList<String> notes = new ArrayList<>();
        notes.add("do");
        notes.add("re");
        notes.add("mi");

        SoundAnimal animal = new SoundAnimal(34, 560.5, true, 'A', 23.4f, "dog", 200, 2.3, efecto, patterns);
        SoundAtmosphere atm = new SoundAtmosphere(90, 330.4, true, 'C', 12.3f, "mountain", description, true, 22.3, sounds);
        SoundHuman human = new SoundHuman(20, 440.0, true, 'B', 11.2f, "soft", emotions, true, 25, 3.5);
        SoundInstrument instrument = new SoundInstrument(12, 221.3, true, 'D', 13.5f, "guitar", notes, true, 'S', 4.2f);
        SoundRobot robot = new SoundRobot(10, 300.0, true, 'R', 14.1f, "OmniTech", 5, true, 220.3, "bluetooth");

        System.out.println("----------------------------------------------------");
        animal.reproduce();
        System.out.println(animal.description());
        System.out.println(animal.calculateIntencity(4, 2));
        animal.getVolume("dogSound");
        System.out.println(animal.duration(3));
        
        System.out.println("----------------------------------------------------");
        atm.reproduce();
        System.out.println(atm.description());
        System.out.println(atm.calculateIntencity(5, 3.5));
        atm.getVolume("atmosphere");
        System.out.println(atm.duration(4));
        
        System.out.println("----------------------------------------------------");
        human.reproduce();
        System.out.println(human.description());
        System.out.println(human.calculateIntencity(10, 2));
        human.getVolume("human voice");
        System.out.println(human.duration(3));
        
        System.out.println("----------------------------------------------------");
        instrument.reproduce();
        System.out.println(instrument.description());
        System.out.println(instrument.calculateIntencity(3, 2));
        instrument.getVolume("instrument sound");
        System.out.println(instrument.duration(4));
        
        System.out.println("----------------------------------------------------");
        robot.reproduce();
        System.out.println(robot.description());
        System.out.println(robot.calculateIntencity(7, 3));
        robot.getVolume("robot sound");
        System.out.println(robot.duration(2));

        System.out.println("----------------------------------------------------");
    }
}
