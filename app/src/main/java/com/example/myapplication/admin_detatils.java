package com.example.myapplication;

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

public class admin_detatils extends AppCompatActivity {

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    Toolbar toolbar;
    ActionBarDrawerToggle drawerToggle;

    @Override
    public boolean onOptionsItemSelected( MenuItem item) {
        if (drawerToggle.onOptionsItemSelected(item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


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
                        Toast.makeText(admin_detatils.this, "Home Selected", Toast.LENGTH_SHORT).show();
                        Intent intent  = new Intent(getApplicationContext(),admin_detatils.class);
                        startActivity(intent);
                        break;

                    }
                    case R.id.Mechonic: {
                        drawerLayout.closeDrawer(GravityCompat.START);
                        Toast.makeText(admin_detatils.this, "Profile Selected", Toast.LENGTH_SHORT).show();
                        fragmentR(new adminfragement());
                        break;
                    }
                    case R.id.profile: {
                        drawerLayout.closeDrawer(GravityCompat.START);
                        Toast.makeText(admin_detatils.this, "Mechonic Selected", Toast.LENGTH_SHORT).show();
                        fragmentR(new Admin_userlist());
                        break;

                    }
                    case R.id.logout: {
                        drawerLayout.closeDrawer(GravityCompat.START);
                        Toast.makeText(admin_detatils.this, "Logout Selected", Toast.LENGTH_SHORT).show();
                        Intent intent  = new Intent(getApplicationContext(),admin.class);
                        startActivity(intent);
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