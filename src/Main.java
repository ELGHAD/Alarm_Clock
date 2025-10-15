import javax.sound.sampled.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Locale;
import java.util.Scanner;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {

    // ====== Config ======
    private static final int SNOOZE_MINUTES = 5;
    private static final String WAV_PATH = "src/A.wav"; // <— change if needed

    // ====== Audio resources we keep while ringing ======
    private static Clip currentClip;
    private static AudioInputStream currentBaseStream;
    private static AudioInputStream currentDecodedStream;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("⏰ Simple Java Alarm Clock");
        System.out.println("--------------------------");
        System.out.print("Enter alarm time (HH:mm, 24h): ");

        LocalTime alarmTime;
        while (true) {
            String input = in.nextLine().trim();
            try {
                alarmTime = LocalTime.parse(input);
                break;
            } catch (Exception e) {
                System.out.print("Invalid time format. Use HH:mm (e.g., 07:30): ");
            }
        }

        long delayMillis = computeDelayMillis(alarmTime);
        LocalDateTime fireAt = LocalDateTime.now().plusNanos(TimeUnit.MILLISECONDS.toNanos(delayMillis));
        System.out.printf("✅ Alarm set for %s (in %s)%n", fireAt, humanizeDuration(delayMillis));

        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
        scheduler.schedule(() -> ring(in, scheduler), delayMillis, TimeUnit.MILLISECONDS);
    }

    // ====== Ring flow ======
    private static void ring(Scanner in, ScheduledExecutorService scheduler) {
        System.out.println("\n🔔🔔🔔 WAKE UP! 🔔🔔🔔");

        boolean played = playAlarmSound(WAV_PATH); // loops until you stop it
        if (!played) fallbackBeeps();

        // Snooze or Quit loop
        while (true) {
            System.out.print("Snooze for 5 minutes? (y/n): ");
            String ans = in.nextLine().trim().toLowerCase(Locale.ROOT);
            if (ans.equals("y") || ans.equals("yes")) {
                stopCurrentClip();
                long snoozeMs = TimeUnit.MINUTES.toMillis(SNOOZE_MINUTES);
                LocalDateTime next = LocalDateTime.now().plusMinutes(SNOOZE_MINUTES);
                System.out.printf("😴 Snoozed. Next alarm at %s (in %s)%n", next, humanizeDuration(snoozeMs));
                scheduler.schedule(() -> ring(in, scheduler), snoozeMs, TimeUnit.MILLISECONDS);
                return;
            } else if (ans.equals("n") || ans.equals("no")) {
                stopCurrentClip();
                System.out.println("👋 Alarm dismissed. Have a great day!");
                scheduler.shutdown();
                return;
            } else {
                System.out.println("Please answer y/n.");
            }
        }
    }

    // ====== Time helpers ======
    private static long computeDelayMillis(LocalTime alarmTime) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime todayAlarm = now.withHour(alarmTime.getHour())
                .withMinute(alarmTime.getMinute())
                .withSecond(0)
                .withNano(0);
        if (!todayAlarm.isAfter(now)) {
            todayAlarm = todayAlarm.plusDays(1); // schedule for tomorrow
        }
        return Duration.between(now, todayAlarm).toMillis();
    }

    private static String humanizeDuration(long millis) {
        long totalSec = millis / 1000;
        long h = totalSec / 3600;
        long m = (totalSec % 3600) / 60;
        long s = totalSec % 60;
        StringBuilder sb = new StringBuilder();
        if (h > 0) sb.append(h).append("h ");
        if (m > 0) sb.append(m).append("m ");
        sb.append(s).append("s");
        return sb.toString();
    }

    // ====== Audio play/stop ======
    /**
     * Plays the WAV file on loop. Converts to PCM_SIGNED if necessary.
     * Keeps streams open while clip is active to avoid backend quirks.
     */
    private static boolean playAlarmSound(String wavPath) {
        try {
            File file = new File(wavPath);
            if (!file.exists() || !file.isFile()) {
                System.out.println("⚠️ Sound file not found, using beeps instead.");
                return false;
            }

            // Load original stream
            currentBaseStream = AudioSystem.getAudioInputStream(file);
            AudioFormat baseFormat = currentBaseStream.getFormat();

            // Target: PCM_SIGNED, 16-bit, same sample rate/channels, little-endian
            AudioFormat targetFormat = new AudioFormat(
                    AudioFormat.Encoding.PCM_SIGNED,
                    baseFormat.getSampleRate(),
                    16,
                    baseFormat.getChannels(),
                    baseFormat.getChannels() * 2,
                    baseFormat.getSampleRate(),
                    false
            );

            // If already PCM_SIGNED 16-bit, you could skip conversion.
            currentDecodedStream = AudioSystem.getAudioInputStream(targetFormat, currentBaseStream);

            currentClip = AudioSystem.getClip();
            currentClip.open(currentDecodedStream);
            currentClip.loop(Clip.LOOP_CONTINUOUSLY);
            currentClip.start();

            return true;

        } catch (UnsupportedAudioFileException e) {
            System.out.println("⚠️ Unsupported audio file. Using beeps instead.");
        } catch (LineUnavailableException e) {
            System.out.println("⚠️ Audio line unavailable. Using beeps instead.");
        } catch (IOException e) {
            System.out.println("⚠️ I/O error playing sound. Using beeps instead.");
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected audio error: " + e.getMessage());
        }
        // Clean if partially opened
        stopCurrentClip();
        return false;
    }

    /** Stops and closes the current clip and associated streams safely. */
    private static void stopCurrentClip() {
        try {
            if (currentClip != null) {
                currentClip.stop();
                currentClip.flush();
                currentClip.close();
            }
        } catch (Exception ignored) {}

        try {
            if (currentDecodedStream != null) currentDecodedStream.close();
        } catch (Exception ignored) {}

        try {
            if (currentBaseStream != null) currentBaseStream.close();
        } catch (Exception ignored) {}

        currentClip = null;
        currentDecodedStream = null;
        currentBaseStream = null;
    }

    // ====== Fallback beeps (if audio fails) ======
    private static void fallbackBeeps() {
        try {
            for (int i = 0; i < 6; i++) {
                // Might throw HeadlessException on servers without GUI — that's fine.
                Toolkit.getDefaultToolkit().beep();
                Thread.sleep(400);
            }
        } catch (Exception ignored) {}
    }
}
