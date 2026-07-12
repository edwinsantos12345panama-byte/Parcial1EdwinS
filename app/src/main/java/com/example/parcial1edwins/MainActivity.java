package com.example.parcial1edwins;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.os.Bundle;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import com.example.parcial1edwins.fragments.*;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigation =
                findViewById(R.id.bottomNavigation);

        // Fragment inicial
        cargarFragment(new HomeFragment());

        bottomNavigation.setOnItemSelectedListener(item -> {

            Fragment fragment = null;

            if(item.getItemId() == R.id.nav_home){

                fragment = new HomeFragment();
            }

            else if(item.getItemId() == R.id.nav_search){

                fragment = new SearchFragment();
            }

            else if(item.getItemId() == R.id.nav_profile){

                fragment = new ProfileFragment();
            }

            return cargarFragment(fragment);
        });

    }

    private boolean cargarFragment(Fragment fragment){

        if(fragment != null){

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.frameLayout, fragment)
                    .commit();

            return true;
        }

        return false;
    }
}