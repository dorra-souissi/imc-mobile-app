package com.example.imcapp;

import android.app.AlertDialog;
import android.content.Context;
import android.net.Uri;
import android.view.*;
import android.widget.*;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Locale;

public class RecordAdapter extends RecyclerView.Adapter<RecordAdapter.Holder> {
    private final Context context;
    private final ArrayList<ImcRecord> records;
    public RecordAdapter(Context c, ArrayList<ImcRecord> r) { context=c; records=r; }

    @Override public Holder onCreateViewHolder(ViewGroup p,int t) {
        return new Holder(LayoutInflater.from(context).inflate(R.layout.item_record,p,false));
    }
    @Override public void onBindViewHolder(Holder h,int pos) {
        ImcRecord r=records.get(pos);
        h.name.setText(r.name);
        h.bmi.setText(String.format(Locale.getDefault(),"IMC : %.2f",r.bmi));
        h.date.setText(r.date);
        if(r.photoUri!=null && !r.photoUri.isEmpty()) {
            try { h.photo.setImageURI(Uri.parse(r.photoUri)); }
            catch(Exception e) { h.photo.setImageResource(android.R.drawable.ic_menu_myplaces); }
        } else h.photo.setImageResource(android.R.drawable.ic_menu_myplaces);

        h.info.setOnClickListener(v -> new AlertDialog.Builder(context)
            .setTitle("Détails de l'enregistrement")
            .setMessage("Nom : "+r.name+"\nTaille : "+r.height+" cm\nPoids : "+r.weight+
                " kg\nIMC : "+String.format(Locale.getDefault(),"%.2f",r.bmi)+"\nCatégorie : "+category(r.bmi)+
                "\nDate : "+r.date)
            .setPositiveButton("OK",null).show());

        h.delete.setOnClickListener(v -> new AlertDialog.Builder(context)
            .setTitle("Suppression").setMessage("Supprimer cet enregistrement ?")
            .setNegativeButton("Annuler",null)
            .setPositiveButton("Supprimer",(d,w) -> {
                int index=h.getBindingAdapterPosition();
                if(index!=RecyclerView.NO_POSITION) {
                    RecordStorage.delete(context,index); records.remove(index); notifyItemRemoved(index);
                }
            }).show());
    }
    private String category(float x) {
        if(x<18.5f)return "Insuffisance pondérale";
        if(x<25f)return "Corpulence normale";
        if(x<30f)return "Surpoids";
        return "Obésité";
    }
    @Override public int getItemCount(){return records.size();}
    static class Holder extends RecyclerView.ViewHolder {
        ImageView photo; TextView name,bmi,date; Button info,delete;
        Holder(View v){super(v); photo=v.findViewById(R.id.itemPhoto); name=v.findViewById(R.id.itemName);
            bmi=v.findViewById(R.id.itemBmi); date=v.findViewById(R.id.itemDate);
            info=v.findViewById(R.id.btnInfo); delete=v.findViewById(R.id.btnDelete);}
    }
}
