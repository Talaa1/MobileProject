package com.example.tripprpject;

public class Task {

    private long id;

    private String from;
    private String to;
    private boolean breakfast;
    private boolean lunch;
    private boolean dinner;
    private String activityType;
    private String date;

    public Task() {}

    public Task(long id, String from, String to, boolean breakfast, boolean lunch, boolean dinner,
                String activityType, String date) {

        this.id = id;
        this.from = from;
        this.to = to;
        this.breakfast = breakfast;
        this.lunch = lunch;
        this.dinner = dinner;
        this.activityType = activityType;
        this.date = date;
    }

    public Task(String from, String to, boolean breakfast, boolean lunch, boolean dinner,
                String activityType, String date) {

        this.id = System.currentTimeMillis();
        this.from = from;
        this.to = to;
        this.breakfast = breakfast;
        this.lunch = lunch;
        this.dinner = dinner;
        this.activityType = activityType;
        this.date = date;
    }

    public long getId() { return id; }
    public String getFrom() { return from; }
    public String getTo() { return to; }
    public boolean isBreakfast() { return breakfast; }
    public boolean isLunch() { return lunch; }
    public boolean isDinner() { return dinner; }
    public String getActivityType() { return activityType; }
    public String getDate() { return date; }

    public void setId(long id) { this.id = id; }
    public void setFrom(String from) { this.from = from; }
    public void setTo(String to) { this.to = to; }
    public void setBreakfast(boolean breakfast) { this.breakfast = breakfast; }
    public void setLunch(boolean lunch) { this.lunch = lunch; }
    public void setDinner(boolean dinner) { this.dinner = dinner; }
    public void setActivityType(String activityType) { this.activityType = activityType; }
    public void setDate(String date) { this.date = date; }
}
