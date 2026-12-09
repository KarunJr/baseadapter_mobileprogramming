package com.example.baseadapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class UserAdapter extends BaseAdapter {
    Context context;
    ArrayList<User> users;

    public UserAdapter(Context context, ArrayList<User> users){
        this.context = context;
        this.users = users;
    }

    @Override
    public int getCount(){
        return users.size();
    }

    @Override
    public Object getItem(int position){
        return users.get(position);
    }

    @Override
    public long getItemId(int position){
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent){
        if(convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.user_layout, parent, false);
        }
        TextView name = convertView.findViewById(R.id.list_name);
        TextView password = convertView.findViewById(R.id.list_password);
        TextView role = convertView.findViewById(R.id.list_role);

        User user = users.get(position);

        name.setText("Username: " + user.name);
        password.setText("Password: " + user.password);
        role.setText("Role: " + user.role);
        return convertView;
    }
}
