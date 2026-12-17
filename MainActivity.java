package com.example.imcapp;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;
import java.util.Locale;

public class MainActivity extends Activity {
    private EditText edtName;
    private SeekBar seekHeight, seekWeight;
    private TextView txtHeight, txtWeight;
    private ImageView imgProfile;
    private Uri photoUri = null;
    private int height = 175, weight = 70;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        edtName=findViewById(R.id.edtName); seekHeight=findViewById(R.id.seekHeight);
        seekWeight=findViewById(R.id.seekWeight); txtHeight=findViewById(R.id.txtHeight);
        txtWeight=findViewById(R.id.txtWeight); imgProfile=findViewById(R.id.imgProfile);

        seekHeight.setProgress(height-100); seekWeight.setProgress(weight-30);
        updateLabels();
        seekHeight.setOnSeekBarChangeListener(listener(true));
        seekWeight.setOnSeekBarChangeListener(listener(false));

        imgProfile.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            i.setType("image/*"); i.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(i, 100);
        });

        findViewById(R.id.btnCalculate).setOnClickListener(v -> calculate());
        findViewById(R.id.btnCancel).setOnClickListener(v -> resetForm());
    }

    private SeekBar.OnSeekBarChangeListener listener(boolean isHeight) {
        return new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int p, boolean u) {
                if (isHeight) height=100+p; else weight=30+p;
                updateLabels();
            }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        };
    }
    private void updateLabels() {
        txtHeight.setText(height+" cm"); txtWeight.setText(weight+" kg");
    }
    private void calculate() {
        String name=edtName.getText().toString().trim();
        if (name.isEmpty()) { edtName.setError("Saisir le prénom et le nom"); edtName.requestFocus(); return; }
        float h=height/100f;
        float bmi=weight/(h*h);
        Intent i=new Intent(this, InterpretationActivity.class);
        i.putExtra("name",name); i.putExtra("photoUri",photoUri==null?"":photoUri.toString());
        i.putExtra("height",height); i.putExtra("weight",weight); i.putExtra("bmi",bmi);
        startActivity(i);
    }
    private void resetForm() {
        edtName.setText(""); photoUri=null; imgProfile.setImageResource(android.R.drawable.ic_menu_camera);
        height=175; weight=70; seekHeight.setProgress(height-100); seekWeight.setProgress(weight-30); updateLabels();
    }
    @Override protected void onActivityResult(int req,int res,Intent data) {
        super.onActivityResult(req,res,data);
        if(req==100 && res==RESULT_OK && data!=null && data.getData()!=null) {
            photoUri=data.getData();
            try { getContentResolver().takePersistableUriPermission(photoUri, Intent.FLAG_GRANT_READ_URI_PERMISSION); }
            catch (Exception ignored) {}
            imgProfile.setImageURI(photoUri);
        }
    }
}
