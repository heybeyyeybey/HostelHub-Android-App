package com.example.hostelhub.network;

public class ComplaintApiRequest {
    private String title;
    private String body;
    private int userId;
    private String category;
    private String priority;

    public ComplaintApiRequest(String title, String body, int userId, String category, String priority) {
        this.title = title;
        this.body = body;
        this.userId = userId;
        this.category = category;
        this.priority = priority;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public int getUserId() {
        return userId;
    }

    public String getCategory() {
        return category;
    }

    public String getPriority() {
        return priority;
    }
}
