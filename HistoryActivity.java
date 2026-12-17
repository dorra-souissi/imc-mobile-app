package com.example.imcapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class HistoryActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_history);
        RecyclerView recycler=findViewById(R.id.recyclerRecords);
        ArrayList<ImcRecord> records=RecordStorage.getAll(this);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(new RecordAdapter(this,records));
        findViewById(R.id.btnChart).setOnClickListener(v -> startActivity(new Intent(this,ChartActivity.class)));
        findViewById(R.id.btnHistoryBack).setOnClickListener(v -> finish());
    }
}
