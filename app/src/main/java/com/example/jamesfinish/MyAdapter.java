package com.example.jamesfinish;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MyAdapter extends RecyclerView.Adapter<MyViewsHolder> {
    private final Context context;
    private List<DataClass> dataList;

    public MyAdapter(Context context, List<DataClass> dataList) {
        this.context = context;
        this.dataList = dataList;
    }

    @NonNull
    @Override
    public MyViewsHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.recycler_item, parent, false);
        return new MyViewsHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewsHolder holder, int position) {
        DataClass item = dataList.get(position);
        holder.recTitle.setText(item.getDataTitle());
        holder.recDesc.setText(item.getDataDesc());
        holder.recLang.setText(item.getDataLang());

        holder.recCard.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            DataClass it = dataList.get(pos);
            Intent intent = new Intent(context, DetailActivity.class);

            // Usa SIEMPRE estos nombres de extra (consistentes con UpdateActivity):
            intent.putExtra("dataTitle", it.getDataTitle());
            intent.putExtra("dataDesc",  it.getDataDesc());
            intent.putExtra("dataLang",  it.getDataLang());
            intent.putExtra("key",       it.getKey());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return dataList.size();
    }

    public void searchDataList(ArrayList<DataClass> searchList){
        this.dataList = searchList;
        notifyDataSetChanged();
    }
}

class MyViewsHolder extends RecyclerView.ViewHolder{
    TextView recTitle, recDesc, recLang;
    CardView recCard;

    public MyViewsHolder(@NonNull View itemView) {
        super(itemView);
        recCard  = itemView.findViewById(R.id.recCard);
        recDesc  = itemView.findViewById(R.id.recDesc);
        recLang  = itemView.findViewById(R.id.recLang);
        recTitle = itemView.findViewById(R.id.recTitle);
    }
}
