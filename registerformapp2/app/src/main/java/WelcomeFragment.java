package com.example.registerformapp;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.Toast;

public class WelcomeFragment extends Fragment {

    public WelcomeFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        Toast.makeText(getActivity(), "Welcome Screen Loaded", Toast.LENGTH_SHORT).show();

        return inflater.inflate(R.layout.fragment_welcome, container, false);
    }
}
