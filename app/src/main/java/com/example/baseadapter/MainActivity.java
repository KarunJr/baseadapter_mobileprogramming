package com.example.baseadapter;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText name, password, role;
    Button btn;
    ListView listView;
    ArrayList<User> user = new ArrayList<User>();
    @Override
    protected void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        setContentView(R.layout.activity_main);

        name = findViewById(R.id.name);
        password = findViewById(R.id.password);
        role = findViewById(R.id.role);
        btn = findViewById(R.id.btn);
        listView = findViewById(R.id.listView);


        UserAdapter adapter = new UserAdapter(MainActivity.this, user);
        listView.setAdapter(adapter);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sName = name.getText().toString().trim();
                String sPassword = password.getText().toString().trim();
                String sRole = role.getText().toString().trim();
                System.out.println(sName + sPassword + sRole);
                user.add(new User(sName, sPassword, sRole));
                adapter.notifyDataSetChanged();
                name.setText("");
                password.setText("");
                role.setText("");
            }
        });
    }
}