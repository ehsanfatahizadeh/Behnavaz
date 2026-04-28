package com.ehsanfatahizadehgmail.behnavaz2s;

import android.support.v4.app.Fragment;

        import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AlertDialog;
        import android.view.LayoutInflater;
        import android.view.View;
        import android.view.ViewGroup;
        import android.widget.ImageView;
        import android.widget.TextView;


public class Jalase_aval extends Fragment{

    public Jalase_aval() {
    }

    View myview;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        myview = inflater.inflate(R.layout.jalase_aval,container,false);

        TextView mafahim = (TextView) myview.findViewById(R.id.mafahim);
        TextView mezrabzani = (TextView) myview.findViewById(R.id.mezrabzani1);
        TextView angoshtgozari = (TextView) myview.findViewById(R.id.angoshtgozari1);
        TextView ketab = (TextView) myview.findViewById(R.id.ketab1);
        TextView gooshi1 = (TextView) myview.findViewById(R.id.gooshi1);
        TextView tarz = (TextView) myview.findViewById(R.id.tarz);
        TextView pazadan = (TextView) myview.findViewById(R.id.pa);

        ImageView img_ertebat = (ImageView)myview.findViewById(R.id.ertebat_soal_2);
        ImageView img_nokat = (ImageView)myview.findViewById(R.id.nokat_image_2);

        img_ertebat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new AlertDialog.Builder(getActivity())
                        .setTitle("ارتباط با هنرآموز")
                        .setMessage("پـاسـخ به سوالات از طریق تلگرام ehsanfthz ")
                        .setNegativeButton("باشه",null).show();
            }
        });

        img_nokat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new AlertDialog.Builder(getActivity())
                        .setTitle("نکات مهم")
                        .setMessage("به فروشگاه لوازم موسیقی رفته و کوک سه تار خود را دو سل دو دو کنید و همچنین یک دفتر نت و کتاب اول هنرستان برای تار و سه تار را تهیه کنید")
                        .setNegativeButton("باشه",null).show();
            }
        });


        final Intent act = new Intent(getActivity(),Mohtava.class);
        final Intent acc_v = new Intent(getActivity(),Videos_act.class);


        mafahim.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                act.putExtra("name","1a");
                startActivity(act);
            }
        });

        mezrabzani.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                act.putExtra("name","1b");
                startActivity(act);
            }
        });

        angoshtgozari.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                act.putExtra("name","1c");
                startActivity(act);
            }
        });

        ketab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                act.putExtra("name","1d");
                startActivity(act);
            }
        });

        gooshi1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                acc_v.putExtra("name","1e");
                startActivity(acc_v);
            }
        });

        tarz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                acc_v.putExtra("name","1f");
                startActivity(acc_v);
            }
        });

        pazadan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                acc_v.putExtra("name","1g");
                startActivity(acc_v);
            }
        });


        return myview;
    }
}