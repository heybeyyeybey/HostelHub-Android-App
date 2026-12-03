package com.example.hostelhub.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.hostelhub.fragments.ComplaintsFragment;
import com.example.hostelhub.fragments.MessFragment;
import com.example.hostelhub.fragments.NoticesFragment;

public class TabPagerAdapter extends FragmentStateAdapter {

    public TabPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new NoticesFragment();
            case 1:
                return new ComplaintsFragment();
            case 2:
                return new MessFragment();
            default:
                return new NoticesFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
