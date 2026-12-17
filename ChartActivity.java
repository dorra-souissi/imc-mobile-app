package com.example.imcapp;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.*;
import com.github.mikephil.charting.formatter.ValueFormatter;
import java.util.ArrayList;
import java.util.List;

public class ChartActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_chart);
        LineChart chart=findViewById(R.id.lineChart);
        TextView empty=findViewById(R.id.txtNoData);
        ArrayList<ImcRecord> records=RecordStorage.getAll(this);
        if(records.isEmpty()) {
            chart.setVisibility(View.GONE); empty.setVisibility(View.VISIBLE);
        } else {
            List<Entry> entries=new ArrayList<>();
            final ArrayList<String> labels=new ArrayList<>();
            for(int i=0;i<records.size();i++) {
                entries.add(new Entry(i,records.get(i).bmi));
                labels.add(records.get(i).date+" - "+records.get(i).name);
            }
            LineDataSet set=new LineDataSet(entries,"IMC (kg/m²)");
            set.setColor(0xFF7650A8); set.setCircleColor(0xFF7650A8);
            set.setLineWidth(2f); set.setCircleRadius(5f); set.setValueTextSize(10f);
            chart.setData(new LineData(set));
            XAxis x=chart.getXAxis();
            x.setPosition(XAxis.XAxisPosition.BOTTOM);
            x.setGranularity(1f);
            x.setValueFormatter(new ValueFormatter() {
                @Override public String getFormattedValue(float value) {
                    int index=Math.round(value);
                    return index>=0 && index<labels.size() ? labels.get(index) : "";
                }
            });
            x.setLabelRotationAngle(-35f);
            chart.getAxisLeft().setAxisMinimum(0f);
            chart.getAxisRight().setEnabled(false);
            chart.getDescription().setEnabled(false);
            chart.getLegend().setEnabled(true);
            chart.setExtraBottomOffset(35f);
            chart.invalidate();
        }
        findViewById(R.id.btnChartBack).setOnClickListener(v -> finish());
    }
}
