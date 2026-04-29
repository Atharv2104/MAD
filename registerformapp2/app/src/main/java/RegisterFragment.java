package com.example.registerformapp;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.*;
import android.widget.Toast;

public class RegisterFragment extends Fragment {

    EditText name, email, password;
    Button registerBtn;

    public RegisterFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_register, container, false);

        name = v.findViewById(R.id.name);
        email = v.findViewById(R.id.email);
        password = v.findViewById(R.id.password);
        registerBtn = v.findViewById(R.id.registerBtn);

        Toast.makeText(getActivity(), "Register Screen Opened", Toast.LENGTH_SHORT).show();

        registerBtn.setOnClickListener(view -> {
            getActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new WelcomeFragment())
                    .commit();
        });

        return v;
    }
}
