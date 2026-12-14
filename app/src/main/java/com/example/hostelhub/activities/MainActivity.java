package com.example.hostelhub.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager2.widget.ViewPager2;

import com.example.hostelhub.R;
import com.example.hostelhub.adapters.TabPagerAdapter;
import com.example.hostelhub.data.DataManager;
import com.example.hostelhub.models.User;
import com.example.hostelhub.network.ApiClient;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.Locale;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;
    private ViewPager2 viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize DataManager & SQLite/Session storage
        DataManager.getInstance().init(this);

        setContentView(R.layout.activity_main);

        // Sync any pending offline complaints if network is available
        ApiClient.syncOfflineComplaints(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navView = findViewById(R.id.nav_view);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.menu_home, R.string.menu_home);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navView.setNavigationItemSelectedListener(this);

        updateDrawerHeader(navView);

        // Setup GridLayout Cards
        CardView cardRoom = findViewById(R.id.card_my_room);
        CardView cardComplaints = findViewById(R.id.card_complaints);
        CardView cardNotices = findViewById(R.id.card_notices);
        CardView cardMess = findViewById(R.id.card_mess);
        CardView cardSchedule = findViewById(R.id.card_schedule);
        CardView cardProfile = findViewById(R.id.card_profile);
        CardView cardWebsite = findViewById(R.id.card_website);

        // Setup Tabs + ViewPager2
        TabLayout tabLayout = findViewById(R.id.tab_layout);
        viewPager = findViewById(R.id.view_pager);
        TabPagerAdapter tabAdapter = new TabPagerAdapter(this);
        viewPager.setAdapter(tabAdapter);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0:
                    tab.setText(R.string.tab_notices);
                    tab.setIcon(R.drawable.ic_notice);
                    break;
                case 1:
                    tab.setText(R.string.tab_complaints);
                    tab.setIcon(R.drawable.ic_complaint);
                    break;
                case 2:
                    tab.setText(R.string.tab_mess);
                    tab.setIcon(R.drawable.ic_mess);
                    break;
            }
        }).attach();

        // Card Clicks
        cardRoom.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, RoomActivity.class)));

        cardComplaints.setOnClickListener(v -> viewPager.setCurrentItem(1, true));

        cardNotices.setOnClickListener(v -> viewPager.setCurrentItem(0, true));

        cardMess.setOnClickListener(v -> viewPager.setCurrentItem(2, true));

        cardSchedule.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ScheduleActivity.class)));

        cardProfile.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ProfileActivity.class)));

        cardWebsite.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, WebViewActivity.class)));

        // Handle Back Press for Navigation Drawer
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout != null && drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    private void updateDrawerHeader(NavigationView navView) {
        View headerView = navView.getHeaderView(0);
        if (headerView != null) {
            TextView tvName = headerView.findViewById(R.id.tv_drawer_name);
            TextView tvEmail = headerView.findViewById(R.id.tv_drawer_email);
            User user = DataManager.getInstance().getCurrentUser();
            if (user != null) {
                tvName.setText(user.getName());
                String infoStr = String.format(Locale.getDefault(), "%s | Room %s", user.getEmail(), user.getRoomNumber());
                tvEmail.setText(infoStr);
            }
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_website) {
            startActivity(new Intent(this, WebViewActivity.class));
            return true;
        } else if (id == R.id.action_profile) {
            startActivity(new Intent(this, ProfileActivity.class));
            return true;
        } else if (id == R.id.action_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
            return true;
        } else if (id == R.id.action_about) {
            startActivity(new Intent(this, AboutActivity.class));
            return true;
        } else if (id == R.id.action_logout) {
            performLogout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_home) {
            viewPager.setCurrentItem(0, true);
        } else if (id == R.id.nav_room) {
            startActivity(new Intent(this, RoomActivity.class));
        } else if (id == R.id.nav_complaints) {
            viewPager.setCurrentItem(1, true);
        } else if (id == R.id.nav_notices) {
            viewPager.setCurrentItem(0, true);
        } else if (id == R.id.nav_mess) {
            viewPager.setCurrentItem(2, true);
        } else if (id == R.id.nav_schedule) {
            startActivity(new Intent(this, ScheduleActivity.class));
        } else if (id == R.id.nav_website) {
            startActivity(new Intent(this, WebViewActivity.class));
        } else if (id == R.id.nav_profile) {
            startActivity(new Intent(this, ProfileActivity.class));
        } else if (id == R.id.nav_logout) {
            performLogout();
        }
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    private void performLogout() {
        DataManager.getInstance().logout();
        Toast.makeText(this, R.string.msg_logout_success, Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
