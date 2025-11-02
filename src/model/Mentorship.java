package model;

import java.time.LocalDate;

public class Mentorship extends Content {

    private LocalDate date;

    @Override
    public double calculateXp() {
        return DEFAULT_XP + 20.0;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
