package com.example.imcapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class InterpretationActivity extends Activity {
    private String name, photo;
    private int height, weight;
    private float bmi;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_interpretation);
        Intent i=getIntent();
        name=i.getStringExtra("name"); photo=i.getStringExtra("photoUri");
        height=i.getIntExtra("height",175); weight=i.getIntExtra("weight",70);
        bmi=i.getFloatExtra("bmi",0f);

        TextView result=findViewById(R.id.txtYourBmi);
        TextView category=findViewById(R.id.txtCategory);
        result.setText(String.format(Locale.getDefault(),"Votre IMC : %.2f",bmi));
        String label;
        if(bmi<18.5f) label="Insuffisance pondérale";
        else if(bmi<25f) label="Corpulence normale";
        else if(bmi<30f) label="Surpoids";
        else label="Obésité";
        category.setText(label);

        SeekBar bar=findViewById(R.id.seekBmi);
        bar.setProgress(Math.min(400,Math.max(0,Math.round(bmi*10))));

        findViewById(R.id.btnSave).setOnClickListener(v -> {
            String date=new SimpleDateFormat("dd/MM/yyyy HH:mm",Locale.getDefault()).format(new Date());
            RecordStorage.add(this,new ImcRecord(name,photo,height,weight,bmi,date));
            startActivity(new Intent(this,HistoryActivity.class));
        });
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
