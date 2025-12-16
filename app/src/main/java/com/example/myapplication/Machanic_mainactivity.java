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

public class Machanic_mainactivity extends AppCompatActivity {
    DrawerLayout drawerLayout1;
    NavigationView navigationView1;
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
        setContentView(R.layout.activity_machanic_mainactivity);

        drawerLayout1 = findViewById(R.id.drawer_layout1);
        navigationView1 = findViewById(R.id.nav_view1);
        drawerToggle = new ActionBarDrawerToggle(this, drawerLayout1, R.string.open, R.string.close);
        drawerLayout1.addDrawerListener(drawerToggle);
        drawerToggle.syncState();
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        navigationView1.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.home: {
                        drawerLayout1.closeDrawer(GravityCompat.START);
                        Toast.makeText(Machanic_mainactivity.this, "Home Selected", Toast.LENGTH_SHORT).show();
                        break;

                    }
                    case R.id.Machanic: {
                        drawerLayout1.closeDrawer(GravityCompat.START);
                        Toast.makeText(Machanic_mainactivity.this, "Profile Selected", Toast.LENGTH_SHORT).show();
                        fragmentR(new UserFragment());
                        break;

                    }
                    case R.id.profile: {
                        drawerLayout1.closeDrawer(GravityCompat.START);
                        Toast.makeText(Machanic_mainactivity.this, "profile Selected", Toast.LENGTH_SHORT).show();
                        Intent intent  = new Intent(getApplicationContext(),Machanicuserdetails.class);
                        startActivity(intent);
                        break;

                    }
                    case R.id.logout: {
                        drawerLayout1.closeDrawer(GravityCompat.START);
                        Toast.makeText(Machanic_mainactivity.this, "Logout Selected", Toast.LENGTH_SHORT).show();
                        Intent intent  = new Intent(getApplicationContext(),Machanic.class);
                        startActivity(intent);
                        break;
                    }
                    case R.id.Login: {
                        drawerLayout1.closeDrawer(GravityCompat.START);
                        Toast.makeText(Machanic_mainactivity.this, "Login Selected", Toast.LENGTH_SHORT).show();
                        break;
                    }
                    case R.id.username: {
                        drawerLayout1.closeDrawer(GravityCompat.START);
                        Toast.makeText(Machanic_mainactivity.this, "Userid Selected", Toast.LENGTH_SHORT).show();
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
        fragmentTransaction.replace(R.id.framelayout1,fragment);
        fragmentTransaction.commit();
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout1.isDrawerOpen(GravityCompat.START))
        {
            drawerLayout1.closeDrawer(GravityCompat.START);
        }
        else {
            super.onBackPressed();
        }
    }


}