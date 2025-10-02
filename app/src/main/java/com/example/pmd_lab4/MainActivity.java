package com.example.pmd_lab4;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements
        CompoundButton.OnCheckedChangeListener,
        View.OnClickListener,
        RadioGroup.OnCheckedChangeListener {

    private CheckBox checkBox;
    private ToggleButton toggleButton;
    private RadioGroup radioGroup;
    private ImageButton imageButton;
    private TextView statusText;
    private Button resetButton;

    private int clickCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();

        setListeners();
    }

    private void initViews() {
        checkBox = findViewById(R.id.checkBox);
        toggleButton = findViewById(R.id.toggleButton);
        radioGroup = findViewById(R.id.radioGroup);
        imageButton = findViewById(R.id.imageButton);
        statusText = findViewById(R.id.statusText);
        resetButton = findViewById(R.id.resetButton);

        toggleButton.setEnabled(checkBox.isChecked());
        radioGroup.setEnabled(checkBox.isChecked());
        imageButton.setEnabled(checkBox.isChecked());
    }

    private void setListeners() {
        checkBox.setOnCheckedChangeListener(this);
        toggleButton.setOnCheckedChangeListener(this);

        radioGroup.setOnCheckedChangeListener(this);

        imageButton.setOnClickListener(this);
        resetButton.setOnClickListener(this);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
        if (buttonView == checkBox) {
            String status = isChecked ? "активны" : "не активны";
            statusText.setText("Статус: элементы " + status);

            toggleButton.setEnabled(isChecked);
            radioGroup.setEnabled(isChecked);
            imageButton.setEnabled(isChecked);

        } else if (buttonView == toggleButton) {
            String state = isChecked ? "включен" : "выключен";
            statusText.setText("ToggleButton " + state);
        }
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
        String color = "";
        int textColor = Color.BLACK;

        if (checkedId == R.id.radioRed) {
            color = "Красный";
            textColor = Color.RED;
        } else if (checkedId == R.id.radioGreen) {
            color = "Зеленый";
            textColor = Color.GREEN;
        } else if (checkedId == R.id.radioBlue) {
            color = "Синий";
            textColor = Color.BLUE;
        }

        statusText.setText("Выбран цвет: " + color);
        statusText.setTextColor(textColor);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onClick(View v) {
        if (v == imageButton) {
            clickCount++;
            statusText.setText("ImageButton нажата: " + clickCount + " раз(а)");

            if (clickCount % 2 == 0) {
                imageButton.setImageResource(android.R.drawable.ic_dialog_email);
            } else {
                imageButton.setImageResource(android.R.drawable.ic_btn_speak_now);
            }
        } else if (v == resetButton) {
            resetAll();
        }
    }

    private void resetAll() {
        clickCount = 0;

        checkBox.setChecked(false);

        toggleButton.setChecked(false);

        radioGroup.clearCheck();

        imageButton.setImageResource(android.R.drawable.ic_dialog_email);

        statusText.setText("Статус: элементы не активны");
        statusText.setTextColor(Color.BLACK);

        toggleButton.setEnabled(false);
        radioGroup.setEnabled(false);
        imageButton.setEnabled(false);
    }
}