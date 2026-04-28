package com.ehsanfatahizadehgmail.behnavaz2s;

        import android.content.Intent;
        import android.os.AsyncTask;
        import android.support.v7.app.AppCompatActivity;
        import android.os.Bundle;


public class Splash extends AppCompatActivity {
//    String twt;

    class thread extends AsyncTask{
        @Override
        protected Object doInBackground(Object[] objects) {

            try {
                Thread.sleep(1000);








            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return null;
        }

        @Override
        protected void onPostExecute(Object o) {




//            if (twt!=null){


                Intent ac1 = new Intent(Splash.this,Asli.class);

//                ac1.putExtra("username",twt);
                finish();

                startActivity(ac1);
//            }

//            else{
//                finish();
//                startActivity(new Intent(Splash.this,Login.class));
//            }



        }
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash);




//        SharedPreferences sh2 = getSharedPreferences("userok", Activity.MODE_PRIVATE);
//        twt = sh2.getString("user",null);


        new thread().execute();

    }
}