package com.example.myapplication;

import android.app.DatePickerDialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.joda.time.LocalDate;
import org.joda.time.Period;
import org.joda.time.PeriodType;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    // initializing variables
    Button btn_birth, btn_calculate;
    EditText etFirstName, etLastName;
    DatePickerDialog.OnDateSetListener dateSetListener1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // assign variables
        btn_birth = findViewById(R.id.bt_birth);
        btn_calculate = findViewById(R.id.btn_calculate);
        etFirstName = findViewById(R.id.et_first_name);
        etLastName = findViewById(R.id.et_last_name);

        // calendar format is imported to pick date
        Calendar calendar = Calendar.getInstance();

        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy");

        // to set the current date as by default
        String date = simpleDateFormat.format(Calendar.getInstance().getTime());

        // action to be performed when button 1 is clicked
        btn_birth.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // date picker dialog
                DatePickerDialog datePickerDialog = new DatePickerDialog(MainActivity.this, android.R.style.Theme_Holo_Light_Dialog_MinWidth, dateSetListener1, year, month, day
                );
                // set background for datepicker
                datePickerDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                datePickerDialog.show();
            }
        });

        // set date user inputted
        dateSetListener1 = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int day) {
                // here month+1 is used so that
                // actual month number can be displayed
                // otherwise it starts from 0 and it shows
                // 1 number less for every month
                // (e.g. january --> month=0)
                month = month + 1;
                String date = month + "/" + day + "/" + year;
                btn_birth.setText(date);
            }
        };

        // action to be performed when "Calculate Age" button is clicked
        btn_calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // converting the inputted date to string
                String sDate = btn_birth.getText().toString().trim();

                // check if date is null/empty
                if (sDate.isEmpty() || sDate.equalsIgnoreCase("Select Date")) {
                    Toast.makeText(MainActivity.this, "Please select your birthdate first!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // get first & last name
                String firstName = etFirstName.getText().toString().trim();
                String lastName = etLastName.getText().toString().trim();

                // check if firstName & lastName are null/empty
                if (firstName.isEmpty() || lastName.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                          "Please enter both your first and last name!",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                LocalDate eDate = LocalDate.now();
                SimpleDateFormat simpleDateFormat1 = new SimpleDateFormat("MM/dd/yyyy");

                try {
                    Date date1 = simpleDateFormat1.parse(sDate);
                    LocalDate birthDate = LocalDate.fromDateFields(date1);
                    Date date2 = eDate.toDate();

                    long startDate = date1.getTime();
                    long endDate = date2.getTime();

                    // Check if birthdate is in the future
                    if (startDate > endDate) {
                        Toast.makeText(MainActivity.this,
                                "Birthdate cannot be in the future!",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }


                    // Only calculate the number in full years
                    int years = new Period(birthDate, eDate, PeriodType.years()).getYears();

                    // show the final output
                    Toast.makeText(MainActivity.this,
                            firstName + " " + lastName + " is " +
                                    years + " years old.",
                            Toast.LENGTH_LONG).show();

                } catch (ParseException e) {
                    e.printStackTrace();
                    Toast.makeText(MainActivity.this,
                        "Error parsing the birthdate. Please try again",
                        Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}