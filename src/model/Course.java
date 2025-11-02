package model;

public class Course extends Content {

    private int duration;

    @Override
    public double calculateXp() {
        return DEFAULT_XP * duration;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

}
