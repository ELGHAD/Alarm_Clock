# Alarm Clock

A lightweight command-line alarm clock built with pure Java, featuring scheduled execution, audio playback, snooze functionality, and fallback alerts without external dependencies.

![Java](https://img.shields.io/badge/Java-Core%20Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Concurrency](https://img.shields.io/badge/Concurrency-ScheduledExecutorService-4479A1?style=for-the-badge)
![Audio](https://img.shields.io/badge/Audio-Java%20Sound-6A5ACD?style=for-the-badge)
![Dependencies](https://img.shields.io/badge/Dependencies-None-brightgreen?style=for-the-badge)

## Overview

Alarm Clock is a standalone Java application designed to explore time-based task scheduling, audio playback, and resource management using the Java standard library.

The application allows users to schedule an alarm, listen to an audio alert, postpone the alarm using snooze, or dismiss it through a simple command-line interface.

Rather than relying on an external framework, the project uses Java's concurrency utilities and Java Sound API to demonstrate practical programming concepts in a small, focused application.

## Features

- **Alarm scheduling:** Set an alarm using the 24-hour `HH:mm` format.
- **Scheduled execution:** Use `ScheduledExecutorService` to schedule the alarm.
- **Countdown display:** Show the remaining time until the alarm.
- **Looping audio playback:** Play the configured WAV audio repeatedly when the alarm triggers.
- **Snooze functionality:** Postpone the alarm by five minutes by default.
- **Alarm dismissal:** Stop the alert and exit the application.
- **Audio fallback:** Fall back to system beeps when audio playback fails, as implemented.
- **No external dependencies:** Use Java standard-library APIs for scheduling and audio operations.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Core application logic |
| `java.util.concurrent` | Scheduled task execution |
| `ScheduledExecutorService` | Alarm scheduling |
| `javax.sound.sampled` | Audio streams and playback |
| Java CLI | User interaction |
| IntelliJ IDEA | Development environment |

## How It Works

```text
User Input
    |
    v
Parse Target Time
    |
    v
Calculate Delay
    |
    v
Schedule Alarm
    |
    v
Play Audio Alert
    |
    v
User Action
    |
    +---- Snooze ----> Schedule Again
    |
    +---- Dismiss ---> Stop and Exit
```

### Alarm Scheduling

The application calculates the delay until the next occurrence of the requested time. If that time has already passed for the current day, the alarm is scheduled for the following day.

The scheduled task is managed using `ScheduledExecutorService`.

As with ordinary JVM scheduling, the actual trigger time depends on runtime and operating-system conditions.

### Audio Playback

The application uses Java Sound API components such as `Clip` and `AudioInputStream` to manage audio playback.

The implementation also includes audio conversion and fallback behavior intended to improve compatibility when the configured file cannot be played directly.

### Snooze and Dismiss

When the alarm starts, the user can choose to:

- **Snooze:** Stop the current alert and schedule another alarm after the configured delay.
- **Dismiss:** Stop playback and terminate the application cleanly.

## Configuration

| Setting | Description | Default |
|---|---|---|
| `WAV_PATH` | Path to the alarm audio file | `src/A.wav` |
| `SNOOZE_MINUTES` | Delay before the next alarm | `5` minutes |

These settings are described according to the current project configuration. Check the source code before changing the paths or values.

The application is designed to use WAV audio, with PCM conversion attempted where supported by the implementation and available audio formats.

## Getting Started

### Prerequisites

- A compatible JDK.
- IntelliJ IDEA or another Java IDE.
- A compatible WAV file for the alarm sound.

### 1. Clone the repository

```bash
git clone https://github.com/ELGHAD/Alarm_Clock.git
cd Alarm_Clock
```

### 2. Open the project

Open the project directory in IntelliJ IDEA and locate the main Java class.

The repository currently uses an IntelliJ project configuration rather than a Maven or Gradle build.

### 3. Run the application

Run the main class from your IDE and enter the desired alarm time when prompted.

Use the format:

```text
HH:mm
```

For example:

```text
07:30
```

Ensure that the configured audio file exists at the expected path.

## Engineering Concepts

This project demonstrates practical use of several Java fundamentals:

- **Concurrency:** Scheduling work to execute after a calculated delay.
- **Time calculations:** Determining the next occurrence of a target time.
- **Audio APIs:** Working with audio streams and playback resources.
- **Resource management:** Handling audio resources throughout their lifecycle.
- **Error handling:** Providing fallback behavior when audio playback fails.
- **Interactive CLI design:** Processing user actions during alarm playback.

## Potential Improvements

- Add a reproducible command-line build using Maven or Gradle.
- Separate alarm scheduling, audio playback, and user interaction into dedicated components.
- Add automated tests for time calculations, including alarms scheduled around midnight.
- Make snooze duration and audio path configurable externally.
- Improve cancellation, thread shutdown, and audio-resource lifecycle handling.
- Add structured logging and clearer error messages.

## References

- [Java Sound API](https://docs.oracle.com/javase/8/docs/api/javax/sound/sampled/package-summary.html)
- [ScheduledExecutorService](https://docs.oracle.com/javase/8/docs/api/java/util/concurrent/ScheduledExecutorService.html)

## Author

**ELGHAD**

- GitHub: https://github.com/ELGHAD
- Portfolio: https://elghad.github.io/hamza-elrhadiouini-portfolio

