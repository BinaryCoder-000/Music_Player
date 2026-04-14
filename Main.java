import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String filePath = "D:\\PROGRAMMING\\java\\JavaProjects\\1.MusicPlayer\\Back To The Start - Patrick Jordan Patrikios.wav";
        File file = new File(filePath);

        try (Scanner scanner = new Scanner(System.in);
             AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)) {

            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            long currentPosition = 0;   

            String response = "";
            while (!response.equalsIgnoreCase("E")) {

                System.out.println("P : Play/Resume the audio");
                System.out.println("A : Pause the audio");
                System.out.println("R : Restart the audio");
                System.out.println("E : Exit the audio player");
                System.out.print("Enter your choice : ");

                response = scanner.nextLine().toUpperCase();

                switch (response) {

                    case "P" -> {
                        clip.setMicrosecondPosition(currentPosition);  
                        clip.start();
                    }

                    case "A" -> {
                        currentPosition = clip.getMicrosecondPosition();  
                        clip.stop();
                        System.out.println("Audio paused");
                    }

                    case "R" -> {
                        clip.stop();
                        clip.setMicrosecondPosition(0);
                        currentPosition = 0;
                        clip.start();
                    }

                    case "E" -> {
                        clip.stop();
                        clip.close();
                    }

                    default -> System.out.println("Invalid choice");
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Audio File is not found\n" + e.getMessage());

        } catch (UnsupportedAudioFileException e) {
            System.out.println("Audio File is not supported\n" + e.getMessage());

        } catch (LineUnavailableException e) {
            System.out.println("Audio Line is not available\n" + e.getMessage());

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            System.out.println("Audio Player is closed");
        }
    }
}