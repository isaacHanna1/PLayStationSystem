package playstation;

import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineListener;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public final class AppAudio {

    private static final String SOUND_PATH = "/playstation/sounds/";

    private AppAudio() {
    }

    public static Clip openClip(String fileName, LineListener listener)
            throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        try (AudioInputStream audioStream = audioInputStream(fileName)) {
            Clip audioClip = AudioSystem.getClip();
            if (listener != null) {
                audioClip.addLineListener(listener);
            }
            audioClip.open(audioStream);
            return audioClip;
        }
    }

    private static AudioInputStream audioInputStream(String fileName)
            throws IOException, UnsupportedAudioFileException {
        InputStream stream = AppAudio.class.getResourceAsStream(SOUND_PATH + fileName);
        if (stream == null) {
            throw new FileNotFoundException("Missing sound resource: " + SOUND_PATH + fileName);
        }
        return AudioSystem.getAudioInputStream(new BufferedInputStream(stream));
    }
}
