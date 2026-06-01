public class SmartScheduler {

    // Sub-task 1: Add due date (check-up date)
    private String checkupDate;

    // Sub-task 2: Store whether reminder was triggered
    private boolean reminderTriggered = false;

    // Set check-up date (due date)
    public void setCheckupDate(String date) {
        this.checkupDate = date;
    }

    public String getCheckupDate() {
        return checkupDate;
    }

    // Sub-task 3: Trigger notification (simulated)
    public String triggerNotification() {
        if (checkupDate == null) {
            return "No check-up date set!";
        }

        reminderTriggered = true;
        return "🔔 Notification: Reminder triggered for check-up on " + checkupDate;
    }

    // Generate reminder message
    public String sendReminder() {
        if (!reminderTriggered) {
            return "Reminder not triggered yet.";
        }

        return "Reminder: Your next check-up is on " + checkupDate;
    }

    // Sub-task 4: Wellness tip (design feature / user support feature)
    public String getWellnessTip() {
        return "Wellness Tip: Drink enough water, sleep well, and attend regular check-ups.";
    
    }
}
// QA feedback addressed