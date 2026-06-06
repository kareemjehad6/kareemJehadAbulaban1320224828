package com.example.kareem_j_abulaban_1320224828;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // نمرر رقم الصفحة للـ Fragment ليعرض الاسم المناسب (First, Second, Third)
        return DynamicTabFragment.newInstance(position);
    }

    @Override
    public int getItemCount() {
        return 3; // Total number of tabs
    }


    // كلاس داخلي يمثل الـ Fragment لكل تبويب ديناميكياً
    public static class DynamicTabFragment extends Fragment {
        private static final String ARG_POS = "position";

        public static DynamicTabFragment newInstance(int position) {
            DynamicTabFragment fragment = new DynamicTabFragment();
            Bundle args = new Bundle();
            args.putInt(ARG_POS, position);
            fragment.setArguments(args);
            return fragment;
        }

        @Nullable
        @Override
        public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
            TextView textView = new TextView(getContext());
            textView.setGravity(android.view.Gravity.CENTER);
            textView.setTextSize(24);

            int position = getArguments() != null ? getArguments().getInt(ARG_POS) : 0;
            if (position == 0) {
                textView.setText(R.string.txt_frg1);
                textView.setTextColor(getResources().getColor(R.color.white));
                textView.setBackgroundColor(getResources().getColor(R.color.color_frag1));
            }
            else if (position == 1)
            {
                textView.setText(R.string.txt_frg2);
                textView.setBackgroundColor(getResources().getColor(R.color.color_frag2));
            }
            else{
                textView.setText(R.string.txt_frg3);
                textView.setBackgroundColor(getResources().getColor(R.color.color_frag3));

            }

            return textView;
        }
    }
}
