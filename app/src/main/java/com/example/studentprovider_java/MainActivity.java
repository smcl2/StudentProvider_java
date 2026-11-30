package com.example.studentprovider_java;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.net.Uri;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity {

    ContentResolver cr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        cr = getContentResolver();
    }


    public void onClickAddName(View view) {
        // Add a new student record
        ContentValues values = new ContentValues();

        values.put(StudentProvider.NAME,
                ((EditText)findViewById(R.id.txtName)).getText().toString());

        values.put(StudentProvider.GRADE,
                ((EditText)findViewById(R.id.txtGrade)).getText().toString());

        Uri uri = cr.insert(StudentProvider.CONTENT_URI, values);

        Toast.makeText(getBaseContext(),
                uri.toString(), Toast.LENGTH_LONG).show();
    }

    @SuppressLint("Range")
    public void onClickRetrieveStudents(View view) {
        // Retrieve student records
        String URL = "content://com.example.studentprovider.provider/students";
        Uri students = Uri.parse(URL);
        Cursor c = cr.query(students, null, null, null, "name");
        if (c.moveToFirst()) {
            do{
                Toast.makeText(this,
                        c.getString(c.getColumnIndex(StudentProvider._ID)) +
                                ", " +  c.getString(c.getColumnIndex( StudentProvider.NAME)) +
                                ", " + c.getString(c.getColumnIndex( StudentProvider.GRADE)),
                        Toast.LENGTH_SHORT).show();
            } while (c.moveToNext());
        }
    }


}
