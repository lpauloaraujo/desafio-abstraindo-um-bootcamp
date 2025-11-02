package model;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class Dev {
    private String name;
    private Set<Content> enrolledContents = new LinkedHashSet<>();
    private Set<Content> completedContents = new LinkedHashSet<>();


    public void joinBootcamp (Bootcamp bootcamp) {
        bootcamp.addDeveloper(this);
        enrolledContents.addAll(bootcamp.getContent());
    }

    public void progress() {
        Optional<Content> content = this.enrolledContents.stream().findFirst();
        if(content.isPresent()) {
            this.completedContents.add(content.get());
            this.enrolledContents.remove(content.get());
        } else {
            System.err.println("You are not enrolled in any content!");
        }
    }

    public double calculateTotalXp () {
        double totalXp = 0.0;
        for (Content content : completedContents) {
            totalXp += content.calculateXp();
        } return totalXp;
    }

    public String getName() {
        return name;
    }

    public Set<Content> getEnrolledContents() {
        return enrolledContents;
    }

    public Set<Content> getCompletedContents() {
        return completedContents;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEnrolledContents(Set<Content> enrolledContents) {
        this.enrolledContents = enrolledContents;
    }

    public void setCompletedContents(Set<Content> completedContents) {
        this.completedContents = completedContents;
    }
}
