package com.example.car;

import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etCarNo, etName, etModel, etColour;
    Button btnInsert, btnUpdateBlue, btnDisplay;
    TextView tvResult;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCarNo = findViewById(R.id.etCarNo);
        etName = findViewById(R.id.etName);
        etModel = findViewById(R.id.etModel);
        etColour = findViewById(R.id.etColour);
        btnInsert = findViewById(R.id.btnInsert);
        btnUpdateBlue = findViewById(R.id.btnUpdateBlue);
        btnDisplay = findViewById(R.id.btnDisplay);
        tvResult = findViewById(R.id.tvResult);

        // 1. Table Create
        db = openOrCreateDatabase("CarDB", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS car(carno INTEGER, name VARCHAR, model VARCHAR, colour VARCHAR)");

        // 2. INSERT
        btnInsert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String carno = etCarNo.getText().toString();
                String name = etName.getText().toString();
                String model = etModel.getText().toString();
                String colour = etColour.getText().toString();

                db.execSQL("INSERT INTO car VALUES('"+carno+"','"+name+"','"+model+"','"+colour+"')");
                Toast.makeText(MainActivity.this, "Car Inserted", Toast.LENGTH_SHORT).show();
                etCarNo.setText(""); etName.setText(""); etModel.setText(""); etColour.setText("");
            }
        });

        // 3. UPDATE - Colour is Blue
        btnUpdateBlue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Blue colour aslelya car cha model "Updated-2025" karat aahot
                // Jar tula vegla update pahije asel tar ithe badal
                db.execSQL("UPDATE car SET model='Updated-2025' WHERE colour='blue'");
                Toast.makeText(MainActivity.this, "Blue Cars Updated", Toast.LENGTH_SHORT).show();
            }
        });

        // 4. DISPLAY ALL
        btnDisplay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Cursor c = db.rawQuery("SELECT * FROM car", null);
                StringBuffer buffer = new StringBuffer();
                while(c.moveToNext()){
                    buffer.append("Car No: " + c.getString(0) + "\n");
                    buffer.append("Name: " + c.getString(1) + "\n");
                    buffer.append("Model: " + c.getString(2) + "\n");
                    buffer.append("Colour: " + c.getString(3) + "\n\n");
                }
                if(buffer.length()==0){
                    tvResult.setText("No Records Found");
                } else {
                    tvResult.setText(buffer.toString());
                }
            }
        });
    }
}