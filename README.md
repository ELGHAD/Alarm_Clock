⏰ Simple Java Alarm Clock

A lightweight command-line alarm clock written entirely in pure Java.
It lets you set an alarm for a specific HH:mm time (24-hour format), plays a custom WAV sound in a continuous loop when the time comes, and allows you to snooze or dismiss interactively.

🚀 Features

🕒 Precise alarm scheduling — automatically adjusts for tomorrow if time has already passed

🔁 Looped audio playback with WAV decoding to 16-bit PCM for compatibility

😴 Snooze support — default 5 minutes (editable in code)

🔊 Graceful audio handling — safely opens/closes Clip and AudioInputStream

⚠️ Fallback beeps if sound playback fails or file not found

🧠 Human-friendly countdown display (“in 1h 12m 03s”)

💬 Clean console interface for simple user interaction

⚙️ Configuration
Setting	Description	Default
WAV_PATH	Path to your alarm sound file (WAV format)	src/A.wav
SNOOZE_MINUTES	Duration for snooze	5

You can replace the WAV file with any standard 16-bit PCM or higher-quality file — conversion is handled automatically when possible.

🧩 How It Works

Prompts the user to enter a time (e.g. 07:30).

Calculates the delay from now to the next occurrence of that time.

Uses a ScheduledExecutorService to trigger the alarm.

When triggered, plays the specified WAV file on a continuous loop.

Prompts the user to:

Snooze → stop current clip and reschedule after 5 minutes

Dismiss → stop clip and exit cleanly

Falls back to system beeps if audio playback fails.
