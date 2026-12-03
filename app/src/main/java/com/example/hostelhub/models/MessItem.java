package com.example.hostelhub.models;

public class MessItem {
    private int id;
    private String day;
    private String breakfast;
    private String lunch;
    private String snacks;
    private String dinner;
    private String timings;

    public MessItem(int id, String day, String breakfast, String lunch, String snacks, String dinner, String timings) {
        this.id = id;
        this.day = day;
        this.breakfast = breakfast;
        this.lunch = lunch;
        this.snacks = snacks;
        this.dinner = dinner;
        this.timings = timings;
    }

    public int getId() {
        return id;
    }

    public String getDay() {
        return day;
    }

    public String getBreakfast() {
        return breakfast;
    }

    public String getLunch() {
        return lunch;
    }

    public String getSnacks() {
        return snacks;
    }

    public String getDinner() {
        return dinner;
    }

    public String getTimings() {
        return timings;
    }
}
