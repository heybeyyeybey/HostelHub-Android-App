package com.example.hostelhub.data;

import android.content.Context;

import com.example.hostelhub.models.Complaint;
import com.example.hostelhub.models.MessItem;
import com.example.hostelhub.models.Notice;
import com.example.hostelhub.models.User;
import com.example.hostelhub.network.ApiClient;

import java.util.ArrayList;

public class DataManager {
    private static DataManager instance;

    private User currentUser;
    private final ArrayList<User> userList;
    private final ArrayList<Notice> noticeList;
    private final ArrayList<MessItem> messList;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;
    private Context appContext;
    private int nextComplaintId = 105;

    private DataManager() {
        userList = new ArrayList<>();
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

    public void init(Context context) {
        if (context != null && this.appContext == null) {
            this.appContext = context.getApplicationContext();
            this.dbHelper = new DatabaseHelper(appContext);
            this.sessionManager = new SessionManager(appContext);
            if (sessionManager.isLoggedIn()) {
                this.currentUser = sessionManager.getUserDetails();
            }
        }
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
        if (sessionManager != null && sessionManager.isLoggedIn()) {
            return sessionManager.getUserDetails();
        }
        return currentUser;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
        if (sessionManager != null && currentUser != null) {
            sessionManager.createLoginSession(currentUser);
        }
    }

    public boolean validateUser(String emailOrUsername, String password) {
        for (User user : userList) {
            if ((user.getEmail().equalsIgnoreCase(emailOrUsername) || user.getUsername().equalsIgnoreCase(emailOrUsername))
                    && user.getPassword().equals(password)) {
                this.currentUser = user;
                if (sessionManager != null) {
                    sessionManager.createLoginSession(user);
                }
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
        if (sessionManager != null) {
            sessionManager.createLoginSession(newUser);
        }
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
        if (sessionManager != null) {
            sessionManager.logoutUser();
        }
        this.currentUser = null;
    }

    // SQLite Complaints Operations
    public ArrayList<Complaint> getComplaints() {
        if (dbHelper != null) {
            return dbHelper.getAllComplaints();
        }
        return new ArrayList<>();
    }

    public int generateComplaintId() {
        return (int) (System.currentTimeMillis() % 100000) + nextComplaintId++;
    }

    public void addComplaint(Complaint complaint) {
        if (dbHelper != null) {
            dbHelper.insertComplaint(complaint, false);
            if (appContext != null) {
                ApiClient.syncOfflineComplaints(appContext);
            }
        }
    }

    public boolean updateComplaint(Complaint updatedComplaint) {
        if (dbHelper != null) {
            int rows = dbHelper.updateComplaint(updatedComplaint);
            if (appContext != null) {
                ApiClient.syncOfflineComplaints(appContext);
            }
            return rows > 0;
        }
        return false;
    }

    public boolean deleteComplaint(int complaintId) {
        if (dbHelper != null) {
            int rows = dbHelper.deleteComplaint(complaintId);
            return rows > 0;
        }
        return false;
    }

    // Notices & Mess
    public ArrayList<Notice> getNotices() {
        return noticeList;
    }

    public ArrayList<MessItem> getMessItems() {
        return messList;
    }

    public SessionManager getSessionManager() {
        return sessionManager;
    }
}
