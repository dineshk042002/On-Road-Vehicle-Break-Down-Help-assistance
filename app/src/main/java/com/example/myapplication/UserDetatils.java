package com.example.myapplication;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;
import android.widget.Toolbar;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.navigation.NavigationView;

public class UserDetatils extends AppCompatActivity {
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    Toolbar toolbar;
    ActionBarDrawerToggle drawerToggle;

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (drawerToggle.onOptionsItemSelected(item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @SuppressLint("RestrictedApi")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_detatils);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        drawerToggle = new ActionBarDrawerToggle(this, drawerLayout, R.string.open, R.string.close);
        drawerLayout.addDrawerListener(drawerToggle);
        drawerToggle.syncState();
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.home: {
                        drawerLayout.closeDrawer(GravityCompat.START);
                        Toast.makeText(UserDetatils.this, "Home Selected", Toast.LENGTH_SHORT).show();
                        Intent intent  = new Intent(getApplicationContext(),UserDetatils.class);
                        startActivity(intent);
                        break;

                    }
                    case R.id.Mechonic: {
                        drawerLayout.closeDrawer(GravityCompat.START);
                        Toast.makeText(UserDetatils.this, "Profile Selected", Toast.LENGTH_SHORT).show();
                        fragmentR(new MechonicFragment());
                        break;
                    }
                    case R.id.profile: {
                        drawerLayout.closeDrawer(GravityCompat.START);
                        Toast.makeText(UserDetatils.this, "Mechonic Selected", Toast.LENGTH_SHORT).show();
                        Intent intent  = new Intent(getApplicationContext(),UserProfile.class);
                        startActivity(intent);
                        break;

                    }
                    case R.id.logout: {
                        drawerLayout.closeDrawer(GravityCompat.START);
                        Toast.makeText(UserDetatils.this, "Logout Selected", Toast.LENGTH_SHORT).show();
                        Intent intent  = new Intent(getApplicationContext(),LoginActivity.class);
                        startActivity(intent);
                        break;
                    }
                    case R.id.settings: {
                        drawerLayout.closeDrawer(GravityCompat.START);
                        Toast.makeText(UserDetatils.this, "Login Selected", Toast.LENGTH_SHORT).show();
                        Intent intent  = new Intent(getApplicationContext(),DetailedActivity.class);
                        startActivity(intent);
                        break;
                    }

                    case R.id.username: {
                        drawerLayout.closeDrawer(GravityCompat.START);
                        Toast.makeText(UserDetatils.this, "Userid Selected", Toast.LENGTH_SHORT).show();

                        break;
                    }
                }
                return true;
            }
        });
    }
    private  void  fragmentR(Fragment fragment){
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.framelayout,fragment);
        fragmentTransaction.commit();
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START))
        {
            drawerLayout.closeDrawer(GravityCompat.START);
        }
        else {
            super.onBackPressed();
        }
    }


}