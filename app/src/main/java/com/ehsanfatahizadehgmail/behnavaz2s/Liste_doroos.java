package com.ehsanfatahizadehgmail.behnavaz2s;



import android.support.v4.app.Fragment;
        import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
        import android.view.View;
        import android.view.ViewGroup;
import android.widget.TextView;


public class Liste_doroos extends Fragment {

public Liste_doroos(){

}

    View myview;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        myview = inflater.inflate(R.layout.liste_doroos,container,false);

        TextView mezrabzani = (TextView) myview.findViewById(R.id.mezrabzani);
        TextView angoshtgozari = (TextView) myview.findViewById(R.id.angoshtgozari);
        TextView ketab = (TextView) myview.findViewById(R.id.ketab);
        TextView gooshi = (TextView) myview.findViewById(R.id.gooshi);
        TextView deshifr = (TextView) myview.findViewById(R.id.deshifr);
        TextView solfezh = (TextView) myview.findViewById(R.id.solfezh);




        final String num = getArguments().getString("name");








        final Intent acc = new Intent(getActivity(),Mohtava.class);

        final Intent acc_v = new Intent(getActivity(),Videos_act.class);




        mezrabzani.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                acc.putExtra("name",num+"a");
                startActivity(acc);

            }
        });

        angoshtgozari.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                acc.putExtra("name",num+"b");
                startActivity(acc);

            }
        });

        ketab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                acc.putExtra("name",num+"c");
                startActivity(acc);

            }
        });

        gooshi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                acc_v.putExtra("name",num+"d");
                startActivity(acc_v);

            }
        });

        deshifr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                acc.putExtra("name",num+"e");
                startActivity(acc);

            }
        });

        solfezh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                acc.putExtra("name",num+"f");
                startActivity(acc);

            }
        });

        return myview;
    }


}