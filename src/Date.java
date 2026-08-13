/**
 * Represents a simple calendar date using day, month and year
 */
public class Date {

    private int day;
    private int month;
    private int year;

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public void setYear(int year) {
        this.year = year;
    }

    /**
     * Compares this date with another date in year, month, then day order
     * 
     * @param other the other Date to compare against
     * @return true if this date is earlier than the other date, false otherwise
     */
    public boolean isBefore(Date other) {
        if (year != other.year) {
            return year < other.year;
        }

        if (month != other.month) {
            return month < other.month;
        }

        return day < other.day;
    }

    /**
     * Converts the date into a simple string format for file saving
     * 
     * @return the date in day/month/year format
     */
    public String toFileString() {
        return day + "/" + month + "/" + year;
    }

    /**
     * Creates a Date object from a saved file string.
     * 
     * @param text the saved date string in d/m/y format
     * @return a Date object created from the saved string
     */
    public static Date fromFileString(String text) {
        String[] parts = text.split("/");

        int day = Integer.parseInt(parts[0].trim());
        int month = Integer.parseInt(parts[1].trim());
        int year = Integer.parseInt(parts[2].trim());

        return new Date(day, month, year);
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", day, month, year);
    }
}
