package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Bootcamp {
    private String name;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<Dev> devs = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private List<Mentorship> mentorships = new ArrayList<>();


    public Set<Content> getContent () {
        Set<Content> content = new LinkedHashSet<>();
        content.addAll(this.courses);
        content.addAll(this.mentorships);
        return content;
    }

    public void addDeveloper(Dev developer) {
        this.devs.add(developer);
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public List<Dev> getDevs() {
        return devs;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<Mentorship> getMentorships() {
        return mentorships;
    }

    public void setDevs(List<Dev> devs) {
        this.devs = devs;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void setMentorships(List<Mentorship> mentorships) {
        this.mentorships = mentorships;
    }
}
