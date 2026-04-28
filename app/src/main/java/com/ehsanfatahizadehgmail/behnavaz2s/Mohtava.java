package com.ehsanfatahizadehgmail.behnavaz2s;



        import android.content.Context;
        import android.media.MediaPlayer;
        import android.net.ConnectivityManager;
        import android.net.NetworkInfo;
        import android.os.Handler;
        import android.support.v7.app.AppCompatActivity;
        import android.os.Bundle;
        import android.webkit.*;
        import android.widget.SeekBar;
        import android.widget.Toast;

public class Mohtava extends AppCompatActivity {



    public boolean check(Context context){
          ConnectivityManager cm =(ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
          NetworkInfo nt = cm.getActiveNetworkInfo();
          if (nt==null)
            return false;
          else
            return true;}

    Runnable runnable;
    Handler myHandler;
    SeekBar seek_bar;
    MediaPlayer mp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.mohtava);





        seek_bar = (SeekBar) findViewById(R.id.seekBar);

        myHandler = new Handler();







        seek_bar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(final SeekBar seekBar, int i, boolean b) {

                if(b){


                    mp.seekTo(i);
                    seek_bar.setProgress(i);
                }
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });




        if(check(this)== false) {


            Toast.makeText(this, "لطفا اتصال اینترنت خود را روشن کنید!", Toast.LENGTH_SHORT).show();
            finish();



        }
        else{



            String name = getIntent().getStringExtra("name");

            WebView wb = (WebView) findViewById(R.id.web);
            wb.getSettings().setJavaScriptEnabled(true);
            wb.getSettings().setLoadWithOverviewMode(true);
            wb.getSettings().setBuiltInZoomControls(true);



            //jalase1

            if (name.equals("11a")){

                wb.loadUrl("http://beh-navaz.ir/jalase11-mezrabzani/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.mezarab11);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });



            }
            else if (name.equals("11b")){
                wb.loadUrl("http://beh-navaz.ir/jalase11-angoshtgozari/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.angosht11);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });



            }
            else if (name.equals("11c")){
                wb.loadUrl("http://beh-navaz.ir/jalase11-ketab/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.ketab11);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("11e")){
                wb.loadUrl("http://beh-navaz.ir/jalase11-deshifr/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.deshifr11);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("11f")){
                wb.loadUrl("http://beh-navaz.ir/jalase11-solfezh/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.solfezh11);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }



            //jalase2

            else if (name.equals("12a")){
                wb.loadUrl("http://beh-navaz.ir/jalase12-mezrabzani/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.mezrabzani12);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("12b")){
                wb.loadUrl("http://beh-navaz.ir/jalase12-angoshtgozari/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.angoshtgozari12);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("12c")){
                wb.loadUrl("http://beh-navaz.ir/jalase12-ketab/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.ketab12);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            else if (name.equals("12e")){
                wb.loadUrl("http://beh-navaz.ir/jalase12-deshifr/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.deshifr12);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("12f")){
                wb.loadUrl("http://beh-navaz.ir/jalase12-solfezh/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.solfezh12);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            //jalase3

            else if (name.equals("13a")){
                wb.loadUrl("http://beh-navaz.ir/jalase13-mezrabzani/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.mezarab13);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("13b")){
                wb.loadUrl("http://beh-navaz.ir/jalase13-angoshtgozari/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.angosht13);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("13c")){
                wb.loadUrl("http://beh-navaz.ir/jalase13-ketab/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.ketab13);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            else if (name.equals("13e")){
                wb.loadUrl("http://beh-navaz.ir/jalase13-deshifr/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.deshifr13);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("13f")){
                wb.loadUrl("http://beh-navaz.ir/jalase13-solfezh/");
                mp = MediaPlayer.create(Mohtava.this,R.raw.solfezh13);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            //jalase4

            else if (name.equals("14a")){
                wb.loadUrl("http://beh-navaz.ir/jalase14-mezrabzani/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.mezrab14);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("14b")){
                wb.loadUrl("http://beh-navaz.ir/jalase14-angosht/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.angosht14);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("14c")){
                wb.loadUrl("http://beh-navaz.ir/jalase14-ketab/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.ketab14);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            else if (name.equals("14e")){
                wb.loadUrl("http://beh-navaz.ir/jalase14-deshifr/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.deshifr14);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("14f")){
                wb.loadUrl("http://beh-navaz.ir/jalase14-angosht-2/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.selfezh14);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            //jalase5

            else if (name.equals("15a")){
                wb.loadUrl("http://beh-navaz.ir/jalase15-mezrabzani/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.mezrab15);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("15b")){
                wb.loadUrl("http://beh-navaz.ir/jalase15-angoshtgozari/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.angosht15);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("15c")){
                wb.loadUrl("http://beh-navaz.ir/jalase15-ketab/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.ketab15);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            else if (name.equals("15e")){
                wb.loadUrl("http://beh-navaz.ir/jalase15-deshifr/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.deshifr15);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("15f")){
                wb.loadUrl("http://beh-navaz.ir/jalase15-angoshtgozari/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.solfezh15);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            //jalase6

            else if (name.equals("16a")){
                wb.loadUrl("http://beh-navaz.ir/jalase16-mezrabzani/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.mezrabzani16);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("16b")){
                wb.loadUrl("http://beh-navaz.ir/jalase16-angosht/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.angosht16);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("16c")){
                wb.loadUrl("http://beh-navaz.ir/jalase16-ketab/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.ketab16);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            else if (name.equals("16e")){
                wb.loadUrl("http://beh-navaz.ir/jalase16-deshifr/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.deshifr16);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("16f")){
                wb.loadUrl("http://beh-navaz.ir/jalase16-angosht/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.selfezh16);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            //jalase7

            else if (name.equals("17a")){
                wb.loadUrl("http://beh-navaz.ir/jalase17-mezrabzani/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.mezrab17);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("17b")){
                wb.loadUrl("http://beh-navaz.ir/jalase17-angosht/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.angosht17);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("17c")){
                wb.loadUrl("http://beh-navaz.ir/jalase17-ketab/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.ketab17);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            else if (name.equals("17e")){
                wb.loadUrl("http://beh-navaz.ir/jalase17-deshifr/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.deshifr17);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("17f")){
                wb.loadUrl("http://beh-navaz.ir/jalase17-angosht/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.solfezh17);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            //jalase8

            else if (name.equals("18a")){
                wb.loadUrl("http://beh-navaz.ir/jalase18-mezrab/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.mezrabzani18);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("18b")){
                wb.loadUrl("http://beh-navaz.ir/jalase18-angosht/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.angosht18);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("18c")){
                wb.loadUrl("http://beh-navaz.ir/jalase18-ketab/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.ketab18);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            else if (name.equals("18e")){
                wb.loadUrl("http://beh-navaz.ir/jalase18-deshifr/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.deshifr18);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("18f")){
                wb.loadUrl("http://beh-navaz.ir/jalase18-solfezh/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.solfezh18);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            //jalase9

            else if (name.equals("19a")){
                wb.loadUrl("http://beh-navaz.ir/jalase19-mezrab/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.mezrab19);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("19b")){
                wb.loadUrl("http://beh-navaz.ir/jalase19-angosht/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.angosht19);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("19c")){
                wb.loadUrl("http://beh-navaz.ir/jalase19-ketab/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.ketab19);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            else if (name.equals("19e")){
                wb.loadUrl("http://beh-navaz.ir/jalase19-deshifr/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.deshifr19);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("19f")){
                wb.loadUrl("http://beh-navaz.ir/jalase19-solfezh/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.solfezh19);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            //jalase10

            else if (name.equals("20a")){
                wb.loadUrl("http://beh-navaz.ir/jalase20-mezrabzani/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.mezrab20);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("20b")){
                wb.loadUrl("http://beh-navaz.ir/jalase20-angosht/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.angosht20);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });
            }
            else if (name.equals("20c")){
                wb.loadUrl("http://beh-navaz.ir/jalase20-ketab/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.ketab20);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

            else if (name.equals("20e")){
                wb.loadUrl("http://beh-navaz.ir/jalase20-deshifr/");
                mp = MediaPlayer.create(Mohtava.this,R.raw.deshifr20);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }
            else if (name.equals("20f")){
                wb.loadUrl("http://beh-navaz.ir/jalase20-solfezh/");
                mp = MediaPlayer.create(Mohtava.this, R.raw.solfezh20);
                mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        seek_bar.setMax(mp.getDuration());
                        UpdateSeekBar();
                        mp.start();
                    }
                });

            }

        }








    }

    public void UpdateSeekBar(){
        seek_bar.setProgress(mp.getCurrentPosition());
        int tt =11;
        if (tt == 11){
            runnable = new Runnable() {
                @Override
                public void run() {
                    UpdateSeekBar();
                }
            };
            myHandler.postDelayed(runnable,1000);

        }


    }

    @Override
    protected void onPause() {
        super.onPause();
        mp.stop();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        mp.stop();
    }
}