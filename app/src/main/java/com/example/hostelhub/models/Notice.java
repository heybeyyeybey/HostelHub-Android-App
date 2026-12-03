package com.example.hostelhub.models;

public class Notice {
    private int id;
    private String title;
    private String content;
    private String date;
    private String category; // "General", "Maintenance", "Mess", "Event"
    private String postedBy;

    public Notice(int id, String title, String content, String date, String category, String postedBy) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.date = date;
        this.category = category;
        this.postedBy = postedBy;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getDate() {
        return date;
    }

    public String getCategory() {
        return category;
    }

    public String getPostedBy() {
        return postedBy;
    }
}
