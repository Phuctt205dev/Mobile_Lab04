package com.example.bai04;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class ClassAdapter extends ArrayAdapter<Classes> {

    public ClassAdapter(Context context, ArrayList<Classes> ds) {
        super(context, 0, ds);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_lop, parent, false);
        }

        Classes lop = getItem(position);

        TextView txtMa = convertView.findViewById(R.id.txtMaLop);
        TextView txtTen = convertView.findViewById(R.id.txtTenLop);
        TextView txtSiSo = convertView.findViewById(R.id.txtSiSo);

        txtMa.setText(lop.maLop);
        txtTen.setText(lop.tenLop);
        txtSiSo.setText(String.valueOf(lop.siSo));

        return convertView;
    }
}
