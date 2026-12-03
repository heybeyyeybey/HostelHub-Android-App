package com.example.hostelhub.data;

import com.example.hostelhub.models.Complaint;
import com.example.hostelhub.models.MessItem;
import com.example.hostelhub.models.Notice;
import com.example.hostelhub.models.User;

import java.util.ArrayList;

public class DataManager {
    private static DataManager instance;

    private User currentUser;
    private final ArrayList<User> userList;
    private final ArrayList<Complaint> complaintList;
    private final ArrayList<Notice> noticeList;
    private final ArrayList<MessItem> messList;
    private int nextComplaintId = 101;

    private DataManager() {
        userList = new ArrayList<>();
        complaintList = new ArrayList<>();
        noticeList = new ArrayList<>();
        messList = new ArrayList<>();

        initMockData();
    }

    public static synchronized DataManager getInstance() {
        if (instance == null) {
            instance = new DataManager();
        }
        return instance;
    }

    private void initMockData() {
        // Default User
        User defaultUser = new User(
                "Alex Johnson",
                "student@hostelhub.com",
                "alex",
                "password123",
                "B-302",
                "Block B",
                "+1 (555) 019-2834",
                "Resident Student"
        );
        userList.add(defaultUser);
        currentUser = defaultUser;

        // Sample Complaints
        complaintList.add(new Complaint(
                nextComplaintId++,
                "Air Conditioner Not Cooling",
                "The split AC unit in Room B-302 is blowing warm air since yesterday afternoon.",
                "Electrical / Maintenance",
                "2025-05-10",
                "Pending",
                "High",
                "Alex Johnson",
                "B-302"
        ));

        complaintList.add(new Complaint(
                nextComplaintId++,
                "Leaking Bathroom Faucet",
                "Water leaking continuously from the washbasin tap causing water wastage.",
                "Plumbing",
                "2025-05-08",
                "In Progress",
                "Medium",
                "Alex Johnson",
                "B-302"
        ));

        complaintList.add(new Complaint(
                nextComplaintId++,
                "Wi-Fi Connection Dropping",
                "Frequent disconnections on 3rd floor Block B Wi-Fi router during study hours.",
                "Internet / IT",
                "2025-05-05",
                "Resolved",
                "Low",
                "Alex Johnson",
                "B-302"
        ));

        complaintList.add(new Complaint(
                nextComplaintId++,
                "Study Table Chair Broken",
                "One leg of the wooden study table chair is loose and unstable.",
                "Furniture",
                "2025-05-02",
                "Resolved",
                "Low",
                "Alex Johnson",
                "B-302"
        ));

        // Sample Notices
        noticeList.add(new Notice(
                1,
                "Water Supply Maintenance Shutdown",
                "Water supply to Block B will be temporarily turned off on Saturday, May 17th from 9:00 AM to 1:00 PM for tank cleaning.",
                "2025-05-12",
                "Maintenance",
                "Hostel Warden Office"
        ));

        noticeList.add(new Notice(
                2,
                "Annual Sports & Cultural Week Registration",
                "Registrations are open for Badminton, Chess, and Music competitions until May 20th. Submit names to sports coordinator.",
                "2025-05-10",
                "Event",
                "Student Council"
        ));

        noticeList.add(new Notice(
                3,
                "Revised Mess Timings for Examination Week",
                "Breakfast: 7:30 AM - 9:30 AM, Lunch: 12:00 PM - 2:30 PM, Evening Snacks: 5:00 PM - 6:30 PM, Dinner: 7:30 PM - 10:00 PM.",
                "2025-05-08",
                "Mess",
                "Mess Management Committee"
        ));

        noticeList.add(new Notice(
                4,
                "Hostel Gate Curfew Reminder",
                "All residents must enter the campus before 10:00 PM. Late entry requires prior written approval from the Warden.",
                "2025-05-01",
                "General",
                "Chief Warden"
        ));

        // Sample Mess Menu
        messList.add(new MessItem(
                1, "Monday",
                "Pancakes, Boiled Eggs, Tea / Coffee",
                "Veg Thali, Rice, Dal Fry, Paneer Butter Masala",
                "Samosa, Herbal Tea",
                "Chapati, Mixed Veg, Jeera Rice, Kheer",
                "Breakfast 7:30-9:30 | Lunch 12-2 | Dinner 7:30-9:30"
        ));

        messList.add(new MessItem(
                2, "Tuesday",
                "Idli Vada, Sambar, Filter Coffee",
                "Rajma Chawal, Curd, Salad, Green Sabzi",
                "Veg Sandwich, Cold Coffee",
                "Rotis, Kadai Paneer, Veg Biryani, Gulab Jamun",
                "Breakfast 7:30-9:30 | Lunch 12-2 | Dinner 7:30-9:30"
        ));

        messList.add(new MessItem(
                3, "Wednesday",
                "Oatmeal, Omelette / Fruit Bowl, Juice",
                "Chole Bhature, Boondi Raita, Salad",
                "French Fries, Green Tea",
                "Butter Naan, Malai Kofta, Fried Rice, Ice Cream",
                "Breakfast 7:30-9:30 | Lunch 12-2 | Dinner 7:30-9:30"
        ));

        messList.add(new MessItem(
                4, "Thursday",
                "Puri Bhaji, Sprouted Salad, Tea",
                "South Indian Meal, Rasam, Curd Rice, Papad",
                "Bhel Puri, Lemon Tea",
                "Phulka, Bhindi Masala, Dal Tadka, Fruit Custard",
                "Breakfast 7:30-9:30 | Lunch 12-2 | Dinner 7:30-9:30"
        ));

        messList.add(new MessItem(
                5, "Friday",
                "Aloo Paratha, Curd, Pickle, Coffee",
                "Veg Pulao, Kadhi Pakoda, Papad",
                "Pasta, Milkshake",
                "Chapati, Paneer Do Pyaza, Veg Noodles, Rasgulla",
                "Breakfast 7:30-9:30 | Lunch 12-2 | Dinner 7:30-9:30"
        ));

        messList.add(new MessItem(
                6, "Saturday",
                "Masala Dosa, Coconut Chutney, Tea",
                "Veg Hakka Noodles, Manchurian, Fried Rice",
                "Pakodas, Masala Chai",
                "Special Thali: Paneer Tikka, Shahi Tukda",
                "Breakfast 8:00-10:00 | Lunch 12:30-2:30 | Dinner 7:30-10:00"
        ));

        messList.add(new MessItem(
                7, "Sunday",
                "Cornflakes, French Toast / Uttapam, Juice",
                "Special Sunday Biryani, Mirchi Salan, Raita",
                "Cookies & Coffee",
                "Paratha, Dal Makhani, Dum Aloo, Gajar Halwa",
                "Breakfast 8:00-10:00 | Lunch 12:30-2:30 | Dinner 7:30-10:00"
        ));
    }

    // User Operations
    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }

    public boolean validateUser(String emailOrUsername, String password) {
        for (User user : userList) {
            if ((user.getEmail().equalsIgnoreCase(emailOrUsername) || user.getUsername().equalsIgnoreCase(emailOrUsername))
                    && user.getPassword().equals(password)) {
                this.currentUser = user;
                return true;
            }
        }
        return false;
    }

    public boolean registerUser(User newUser) {
        for (User u : userList) {
            if (u.getEmail().equalsIgnoreCase(newUser.getEmail())) {
                return false; // User already exists
            }
        }
        userList.add(newUser);
        this.currentUser = newUser;
        return true;
    }

    public boolean checkUserExists(String email) {
        for (User u : userList) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }

    public boolean resetPassword(String email, String newPassword) {
        for (User u : userList) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                u.setPassword(newPassword);
                return true;
            }
        }
        return false;
    }

    public void logout() {
        // Keep default user or clear session state if desired
    }

    // Complaints Operations
    public ArrayList<Complaint> getComplaints() {
        return complaintList;
    }

    public int generateComplaintId() {
        return nextComplaintId++;
    }

    public void addComplaint(Complaint complaint) {
        complaintList.add(0, complaint);
    }

    public boolean updateComplaint(Complaint updatedComplaint) {
        for (int i = 0; i < complaintList.size(); i++) {
            if (complaintList.get(i).getId() == updatedComplaint.getId()) {
                complaintList.set(i, updatedComplaint);
                return true;
            }
        }
        return false;
    }

    public boolean deleteComplaint(int complaintId) {
        for (int i = 0; i < complaintList.size(); i++) {
            if (complaintList.get(i).getId() == complaintId) {
                complaintList.remove(i);
                return true;
            }
        }
        return false;
    }

    public Complaint getComplaintById(int complaintId) {
        for (Complaint c : complaintList) {
            if (c.getId() == complaintId) {
                return c;
            }
        }
        return null;
    }

    // Notices & Mess
    public ArrayList<Notice> getNotices() {
        return noticeList;
    }

    public ArrayList<MessItem> getMessItems() {
        return messList;
    }
}
