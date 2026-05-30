public class SmartScheduler {

    private String checkupDate;

    public void setCheckupDate(String date) {
        this.checkupDate = date;
    }

    public String getCheckupDate() {
        return checkupDate;
    }

    public String sendReminder() {
        return "Reminder: Your next check-up is on " + checkupDate;
    }

    public String getWellnessTip() {
        return "Wellness Tip: Drink enough water and attend regular check-ups.";
    }
}