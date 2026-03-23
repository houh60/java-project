public class Main {
  public static void main(String[] args) {
    int minutes = 65;
    int seconds = 145;
    if (minutes < 0) {
      System.err.println("Minutes should not be negative!");
    }
    if (seconds < 0) {
      System.err.println("Seconds should not be negative!");
    }

    if (minutes >= 0 && seconds >= 0) {
      System.out.println(seconds + " seconds = " + getDurationString(seconds));
      System.out.println(minutes + " minutes and " + seconds + " seconds = " + getDurationString(minutes, seconds));
    }
  }

  public static String getDurationString(int secondsInput) {
    int tempMinutes = secondsInput / 60;

    int hours = tempMinutes / 60;
    int minutes = tempMinutes % 60;
    int seconds = secondsInput % 60;

    return hours + "h " + minutes + "m " + seconds + "s";
  }

  public static String getDurationString(int minutesInput, int secondsInput) {
    int minutesToSeconds = minutesInput * 60;
    int totalSeconds = minutesToSeconds + secondsInput;
    return getDurationString(totalSeconds);
  }
}
