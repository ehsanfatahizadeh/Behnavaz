package com.ehsanfatahizadehgmail.behnavaz2s;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.design.widget.BottomNavigationView;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

public class Asli extends AppCompatActivity {





    // Debug tag, for logging
    // Debug tag, for logging
    static final String TAG = "a";

    // SKUs for our products: the premium upgrade (non-consumable)
    static String SKU_PREMIUM = "";

    // Does the user have the premium upgrade?
    boolean mIsPremium = false;

    // (arbitrary) request code for the purchase flow
    static final int RC_REQUEST = 1372;

    // The helper object
    IabHelper mHelper;
    IabHelper.OnIabPurchaseFinishedListener mPurchaseFinishedListener;
    IabHelper.QueryInventoryFinishedListener mGotInventoryListener;


    class mythread extends AsyncTask {


        @Override
        protected Object doInBackground(Object[] objects) {


            mHelper.launchPurchaseFlow(Asli.this, SKU_PREMIUM, RC_REQUEST, mPurchaseFinishedListener, "payload-string");



            return null;
        }



    }





    FrameLayout frm;
    MediaPlayer mp;
    private BottomNavigationView bottomNavigation;

    private FragmentManager fragmentManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.asli);
        bottomNavigation = (BottomNavigationView)findViewById(R.id.bottom_navigation);
        bottomNavigation.inflateMenu(R.menu.bottom_menu);
        fragmentManager = getSupportFragmentManager();


        mp = MediaPlayer.create(Asli.this, R.raw.zolfonun_bayateraje);
        mp.start();

        Toast.makeText(Asli.this, "نوازنده : استاد جلال ذوالفنون", Toast.LENGTH_SHORT).show();



//        final FragmentTransaction transaction = fragmentManager.beginTransaction();
//        transaction.replace(R.id.main_container, new ThirdFragment()).commit();

//        bottomNavigation.getMenu().getItem(0).setCheckable(false);
        bottomNavigation.setSelectedItemId(R.id.action_home);

        frm = (FrameLayout) findViewById(R.id.main_container);


        bottomNavigation.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();


                if (id == R.id.action_home){


                    myint = 1;
                    frm.removeAllViewsInLayout();

                }
                else if (id == R.id.action_exit){
                    Toast.makeText(Asli.this, "موفق باشید", Toast.LENGTH_SHORT).show();
                    finish();
                }
                else if (id == R.id.action_aboutus) {

                    myint = 0;
                    fragmentManager.beginTransaction().replace(R.id.main_container, new SecondFragment()).commit();
                }

                return true;
            }
        });

        final FragmentManager fragmentManager = getSupportFragmentManager();
        ImageView img_ertebat = (ImageView) findViewById(R.id.ertebat_soal);
        ImageView img_nokat = (ImageView) findViewById(R.id.nokat_image);


        LinearLayout ahmad_eb = (LinearLayout) findViewById(R.id.ebadi_lay);
        LinearLayout hossein_al = (LinearLayout) findViewById(R.id.alizadeh_lay);
        LinearLayout jalal_zo = (LinearLayout) findViewById(R.id.zolfonoon_lay);
        LinearLayout mohamadreza_lo = (LinearLayout) findViewById(R.id.lotfi_lay);
        LinearLayout masoud_sh = (LinearLayout) findViewById(R.id.shoari_lay);
        LinearLayout daryoush_ta = (LinearLayout) findViewById(R.id.talaei_lay);
        LinearLayout hamid_mo = (LinearLayout) findViewById(R.id.motebasem_lay);
        LinearLayout behdad_ba = (LinearLayout) findViewById(R.id.babaei_lay);
        LinearLayout keyvan_sa = (LinearLayout) findViewById(R.id.saket_lay);
        LinearLayout classic_lay = (LinearLayout) findViewById(R.id.classic_music_lay);
        LinearLayout sonnati_music_lay = (LinearLayout) findViewById(R.id.sonnati_lay);
        LinearLayout mahalli_music_lay = (LinearLayout) findViewById(R.id.mahalli_lay);
        LinearLayout jalase_yek = (LinearLayout) findViewById(R.id.jalase_aval_1);
        LinearLayout jalase_do = (LinearLayout) findViewById(R.id.jalase_dovom_2);
        LinearLayout jalase_se = (LinearLayout) findViewById(R.id.jalase_sevom_3);
        LinearLayout jalase_chahar = (LinearLayout) findViewById(R.id.jalase_chaharom_4);
        LinearLayout jalase_panj = (LinearLayout) findViewById(R.id.jalase_panjom_5);
        LinearLayout jalase_shesh = (LinearLayout) findViewById(R.id.jalase_sheshom_6);
        LinearLayout jalase_haft = (LinearLayout) findViewById(R.id.jalase_haftom_7);
        LinearLayout jalase_hasht = (LinearLayout) findViewById(R.id.jalase_hashtom_8);
        LinearLayout jalase_noh = (LinearLayout) findViewById(R.id.jalase_nohom_9);
        LinearLayout jalase_dah = (LinearLayout) findViewById(R.id.jalase_dahom_10);

        String base64EncodedPublicKey = "MIHNMA0GCSqGSIb3DQEBAQUAA4G7ADCBtwKBrwDoEWdHaisGYyAIlnULeWzNWYX2NXsxS8mEeHfYwcz/mEBwPx9rNM3lkw/lRA+Nzd5yiMtmxKXcavo+680k46+fiYqvsGFuunwuB7QqyEtEdgPCrvTjZxRikk2fJjSQb9BrDGlOou8hYU7Og31KkTvoLHHlnXwlW5qvLE7IzXFae3d6CnWFvvfOjdSmtF2HzRGdKjElnaraMHT2++F2VlEHi6QxKjlZ2JcQBot7d80CAwEAAQ==";

        mHelper = new IabHelper(Asli.this, base64EncodedPublicKey);

        Log.d(TAG, "Starting setup.");
        mHelper.startSetup(new IabHelper.OnIabSetupFinishedListener() {
            public void onIabSetupFinished(IabResult result) {
                Log.d(TAG, "Setup finished.");

                if (!result.isSuccess()) {
                    // Oh noes, there was a problem.
                    Log.d(TAG, "Problem setting up In-app Billing: " + result);
                }

                // Hooray, IAB is fully set up!

            }
        });





        jalase_dah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SKU_PREMIUM = "jalase_bistom";
                SharedPreferences sh20 = getSharedPreferences("J20-pp00beh", Activity.MODE_PRIVATE);
                String refrencor20 = sh20.getString("E.fthz20beh", null);
                if (refrencor20 != null) {
                    Bundle data = new Bundle();
                    data.putString("name", "20");
                    Fragment argumentFragment = new Liste_doroos();
                    argumentFragment.setArguments(data);
                    fragmentManager.beginTransaction().replace(R.id.main_container, argumentFragment).commit();
                    myint = 0;

                } else
                {
                    if (mHelper != null)mHelper.flagEndAsync();
                    new mythread().execute();}
            }
        });
        jalase_noh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SKU_PREMIUM = "jalase_nuzdahom";
                SharedPreferences sh19 = getSharedPreferences("J19-pp00beh", Activity.MODE_PRIVATE);
                String refrencor19 = sh19.getString("E.fthz19beh", null);
                if (refrencor19 != null) {
                    Bundle data = new Bundle();
                    data.putString("name", "19");
                    Fragment argumentFragment = new Liste_doroos();
                    argumentFragment.setArguments(data);
                    fragmentManager.beginTransaction().replace(R.id.main_container, argumentFragment).commit();
                    myint = 0;
                } else
                {
                    if (mHelper != null)mHelper.flagEndAsync();
                    new mythread().execute();}
            }
        });
        jalase_hasht.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SKU_PREMIUM = "jalase_hejdahom";
                SharedPreferences sh18 = getSharedPreferences("J18-pp00beh", Activity.MODE_PRIVATE);
                String refrencor18 = sh18.getString("E.fthz18beh", null);
                if (refrencor18 != null) {
                    Bundle data = new Bundle();
                    data.putString("name", "18");
                    Fragment argumentFragment = new Liste_doroos();
                    argumentFragment.setArguments(data);
                    fragmentManager.beginTransaction().replace(R.id.main_container, argumentFragment).commit();
                    myint = 0;
                } else
                {
                    if (mHelper != null)mHelper.flagEndAsync();
                    new mythread().execute();}
            }
        });
        jalase_haft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SKU_PREMIUM = "jalase_hefdahom";
                SharedPreferences sh17 = getSharedPreferences("J17-pp00beh", Activity.MODE_PRIVATE);
                String refrencor17 = sh17.getString("E.fthz17beh", null);
                if (refrencor17 != null) {
                    Bundle data = new Bundle();
                    data.putString("name", "17");
                    Fragment argumentFragment = new Liste_doroos();
                    argumentFragment.setArguments(data);
                    fragmentManager.beginTransaction().replace(R.id.main_container, argumentFragment).commit();
                    myint = 0;
                } else
                {
                    if (mHelper != null)mHelper.flagEndAsync();
                    new mythread().execute();
                }
            }
        });
        jalase_shesh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SKU_PREMIUM = "jalase_shanzdahom";
                SharedPreferences sh16 = getSharedPreferences("J16-pp00beh", Activity.MODE_PRIVATE);
                String refrencor16 = sh16.getString("E.fthz16beh", null);
                if (refrencor16 != null) {
                    Bundle data = new Bundle();
                    data.putString("name", "16");
                    Fragment argumentFragment = new Liste_doroos();
                    argumentFragment.setArguments(data);
                    fragmentManager.beginTransaction().replace(R.id.main_container, argumentFragment).commit();
                    myint = 0;
                } else
                {
                    if (mHelper != null)mHelper.flagEndAsync();
                    new mythread().execute();}
            }
        });
        jalase_panj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SKU_PREMIUM = "jalase_panzdahom";
                SharedPreferences sh15 = getSharedPreferences("J15-pp00beh", Activity.MODE_PRIVATE);
                String refrencor15 = sh15.getString("E.fthz15beh", null);
                if (refrencor15 != null) {
                    Bundle data = new Bundle();
                    data.putString("name", "15");
                    Fragment argumentFragment = new Liste_doroos();
                    argumentFragment.setArguments(data);
                    fragmentManager.beginTransaction().replace(R.id.main_container, argumentFragment).commit();
                    myint = 0;
                } else
                {
                    if (mHelper != null)mHelper.flagEndAsync();
                    new mythread().execute();}
            }
        });
        jalase_chahar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SKU_PREMIUM = "jalase_chahardahom";
                SharedPreferences sh14 = getSharedPreferences("J14-pp00beh", Activity.MODE_PRIVATE);
                String refrencor14 = sh14.getString("E.fthz14beh", null);
                if (refrencor14 != null) {
                    Bundle data = new Bundle();
                    data.putString("name", "14");
                    Fragment argumentFragment = new Liste_doroos();
                    argumentFragment.setArguments(data);
                    fragmentManager.beginTransaction().replace(R.id.main_container, argumentFragment).commit();
                    myint = 0;
                } else
                {
                    if (mHelper != null)mHelper.flagEndAsync();
                    new mythread().execute();}
            }
        });
        jalase_se.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SKU_PREMIUM = "jalase_sizdahom";
                SharedPreferences sh13 = getSharedPreferences("J13-pp00beh", Activity.MODE_PRIVATE);
                String refrencor13 = sh13.getString("E.fthz13beh", null);
                if (refrencor13 != null) {
                    Bundle data = new Bundle();
                    data.putString("name", "13");
                    Fragment argumentFragment = new Liste_doroos();
                    argumentFragment.setArguments(data);
                    fragmentManager.beginTransaction().replace(R.id.main_container, argumentFragment).commit();
                    myint = 0;
                } else
                {
                    if (mHelper != null)mHelper.flagEndAsync();
                    new mythread().execute();}
            }
        });
        jalase_do.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                SKU_PREMIUM = "jalase_davazdahom";
                SharedPreferences sh12 = getSharedPreferences("J12-pp00beh", Activity.MODE_PRIVATE);
                String refrencor12 = sh12.getString("E.fthz12beh", null);
                if (refrencor12 != null) {
                    Bundle data = new Bundle();
                    data.putString("name", "12");
                    Fragment argumentFragment = new Liste_doroos();
                    argumentFragment.setArguments(data);
                    fragmentManager.beginTransaction().replace(R.id.main_container, argumentFragment).commit();
                    myint = 0;
                } else
                {
                    if (mHelper != null)mHelper.flagEndAsync();
                    new mythread().execute();}
            }

        });
        jalase_yek.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                SKU_PREMIUM = "jalase_yazdahom";
                SharedPreferences sh11 = getSharedPreferences("J11-pp00beh", Activity.MODE_PRIVATE);
                String refrencor11 = sh11.getString("E.fthz11beh", null);
                if (refrencor11 != null) {
                    Bundle data = new Bundle();
                    data.putString("name", "11");
                    Fragment argumentFragment = new Liste_doroos();
                    argumentFragment.setArguments(data);
                    fragmentManager.beginTransaction().replace(R.id.main_container, argumentFragment).commit();
                    myint = 0;
                } else
                {
                    if (mHelper != null)mHelper.flagEndAsync();
                    new mythread().execute();}
            }

        });
        mahalli_music_lay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fragmentManager.beginTransaction().replace(R.id.main_container, new Mahalli_Music()).commit();
                myint = 0;
            }
        });
        sonnati_music_lay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fragmentManager.beginTransaction().replace(R.id.main_container, new Sonnati_Music()).commit();
                myint = 0;
            }
        });
        classic_lay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fragmentManager.beginTransaction().replace(R.id.main_container, new Classic_Music()).commit();
                myint = 0;
            }
        });
        keyvan_sa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fragmentManager.beginTransaction().replace(R.id.main_container, new Bio_Saket()).commit();
                myint = 0;
            }
        });
        behdad_ba.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fragmentManager.beginTransaction().replace(R.id.main_container, new Bio_Babaei()).commit();
                myint = 0;
            }
        });
        hamid_mo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fragmentManager.beginTransaction().replace(R.id.main_container, new Bio_Motebasem()).commit();
                myint = 0;
            }
        });
        daryoush_ta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fragmentManager.beginTransaction().replace(R.id.main_container, new Bio_Talaei()).commit();
                myint = 0;
            }
        });
        masoud_sh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fragmentManager.beginTransaction().replace(R.id.main_container, new Bio_Shoari()).commit();
                myint = 0;
            }
        });
        mohamadreza_lo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fragmentManager.beginTransaction().replace(R.id.main_container, new Bio_lotfi()).commit();
                myint = 0;
            }
        });

        jalal_zo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fragmentManager.beginTransaction().replace(R.id.main_container, new Bio_Zolfonoon()).commit();
                myint = 0;
            }
        });

        hossein_al.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fragmentManager.beginTransaction().replace(R.id.main_container, new Bio_Alizadeh()).commit();
                myint = 0;
            }
        });


        ahmad_eb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fragmentManager.beginTransaction().replace(R.id.main_container, new Bio_Ebadi()).commit();
                myint = 0;
            }
        });


        img_ertebat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                new AlertDialog.Builder(Asli.this)
                        .setTitle("ارتباط با هنرآموز")
                        .setMessage("پـاسـخ به سوالات از طریق تلگرام ehsanfthz ")
                        .setNegativeButton("باشه", null).show();
            }
        });

        img_nokat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new AlertDialog.Builder(Asli.this)
                        .setTitle("نکات مهم")
                        .setMessage("به فروشگاه لوازم موسیقی رفته و کوک سه تار خود را دو سل دو دو کنید و همچنین یک دفتر نت و کتاب اول هنرستان برای تار و سه تار را تهیه کنید")
                        .setNegativeButton("باشه", null).show();
            }
        });








        mPurchaseFinishedListener = new IabHelper.OnIabPurchaseFinishedListener() {
            public void onIabPurchaseFinished(IabResult result, Purchase purchase) {

                if (result.isFailure()) {
                    Log.d(TAG, "Error purchasing: " + result);
                    return;
                } else if (purchase.getSku().equals(SKU_PREMIUM)) {
                    // give user access to premium content and update the UI
                    if (SKU_PREMIUM.equals("jalase_yazdahom")) {

                        myint = 0;
                        SharedPreferences.Editor sh22 = getSharedPreferences("J11-pp00beh", Activity.MODE_PRIVATE).edit();
                        sh22.putString("E.fthz11beh", "gtrffredfrsrgfv#$@$%^&*(*&^%sbdgfnyfb");
                        sh22.commit();

                        Bundle data = new Bundle();
                        data.putString("name", "11");
                        Fragment argumentFragment = new Liste_doroos();
                        argumentFragment.setArguments(data);
                        fragmentManager.beginTransaction().replace(R.id.main_container, argumentFragment).commit();


                    }

                    else if (SKU_PREMIUM.equals("jalase_davazdahom")) {

                        myint = 0;
                        SharedPreferences.Editor sh22 = getSharedPreferences("J12-pp00beh", Activity.MODE_PRIVATE).edit();
                        sh22.putString("E.fthz12beh", "gtrffredfrsrgfv#$@$%^&*(*&^%sbdgfnyfb");
                        sh22.commit();

                        Bundle data = new Bundle();
                        data.putString("name", "12");
                        Fragment argumentFragment = new Liste_doroos();
                        argumentFragment.setArguments(data);
                        fragmentManager.beginTransaction().replace(R.id.main_container, argumentFragment).commit();


                    } else if (SKU_PREMIUM.equals("jalase_sizdahom")) {
                        myint = 0;
                        SharedPreferences.Editor sh33 = getSharedPreferences("J13-pp00beh", Activity.MODE_PRIVATE).edit();
                        sh33.putString("E.fthz13beh", "gtrffredfrsrgfv#$@$%^&*(*fg&^%sbdgfnyfb");
                        sh33.commit();

                        Bundle data = new Bundle();
                        data.putString("name", "13");
                        Fragment argumentFragment = new Liste_doroos();
                        argumentFragment.setArguments(data);
                        fragmentManager.beginTransaction().replace(R.id.main_container , argumentFragment).commit();


                    } else if (SKU_PREMIUM.equals("jalase_chahardahom")) {
                        myint = 0;
                        SharedPreferences.Editor sh44 = getSharedPreferences("J14-pp00beh", Activity.MODE_PRIVATE).edit();
                        sh44.putString("E.fthz14beh", "gtrffredfrsrgfv#$@$%^&*(*fgf&^%sbdgfnyfb");
                        sh44.commit();

                        Bundle data = new Bundle();
                        data.putString("name", "14");
                        Fragment argumentFragment = new Liste_doroos();
                        argumentFragment.setArguments(data);
                        fragmentManager.beginTransaction().replace(R.id.main_container , argumentFragment).commit();


                    } else if (SKU_PREMIUM.equals("jalase_panzdahom")) {
                        myint = 0;
                        SharedPreferences.Editor sh55 = getSharedPreferences("J15-pp00beh", Activity.MODE_PRIVATE).edit();
                        sh55.putString("E.fthz15beh", "gtrffredfrsrgfv#$@$%^&*(*fg&sf^%sbdgfnyfb");
                        sh55.commit();

                        Bundle data = new Bundle();
                        data.putString("name", "15");
                        Fragment argumentFragment = new Liste_doroos();
                        argumentFragment.setArguments(data);
                        fragmentManager.beginTransaction().replace(R.id.main_container , argumentFragment).commit();


                    } else if (SKU_PREMIUM.equals("jalase_shanzdahom")) {
                        myint = 0;
                        SharedPreferences.Editor sh66 = getSharedPreferences("J16-pp00beh", Activity.MODE_PRIVATE).edit();
                        sh66.putString("E.fthz16beh", "gtrffredfrsrgfv#$@$%^&*(*fg&sf^%sbtgdgfnyfb");
                        sh66.commit();

                        Bundle data = new Bundle();
                        data.putString("name", "16");
                        Fragment argumentFragment = new Liste_doroos();
                        argumentFragment.setArguments(data);
                        fragmentManager.beginTransaction().replace(R.id.main_container , argumentFragment).commit();


                    } else if (SKU_PREMIUM.equals("jalase_hefdahom")) {
                        myint = 0;
                        SharedPreferences.Editor sh77 = getSharedPreferences("J17-pp00beh", Activity.MODE_PRIVATE).edit();
                        sh77.putString("E.fthz17beh", "gtrffredfrsrgfv#$@$%^&*(*fg&sf^%sbtgdgfnyfb");
                        sh77.commit();

                        Bundle data = new Bundle();
                        data.putString("name", "17");
                        Fragment argumentFragment = new Liste_doroos();
                        argumentFragment.setArguments(data);
                        fragmentManager.beginTransaction().replace(R.id.main_container , argumentFragment).commit();


                    } else if (SKU_PREMIUM.equals("jalase_hejdahom")) {
                        myint = 0;
                        SharedPreferences.Editor sh88 = getSharedPreferences("J18-pp00beh", Activity.MODE_PRIVATE).edit();
                        sh88.putString("E.fthz18beh", "gtrffredfrshrgfrhv#$@$%^&*(*fg&sf^%sbtgdgfnyfb");
                        sh88.commit();

                        Bundle data = new Bundle();
                        data.putString("name", "18");
                        Fragment argumentFragment = new Liste_doroos();
                        argumentFragment.setArguments(data);
                        fragmentManager.beginTransaction().replace(R.id.main_container , argumentFragment).commit();



                    } else if (SKU_PREMIUM.equals("jalase_nuzdahom")) {
                        myint = 0;
                        SharedPreferences.Editor sh99 = getSharedPreferences("J19-pp00beh", Activity.MODE_PRIVATE).edit();
                        sh99.putString("E.fthz19beh", "gtrffredfrsrgfrhv#$@$%^&*(*fg&sf^%sbtgdgfnyfb");
                        sh99.commit();
//
                        Bundle data = new Bundle();
                        data.putString("name", "19");
                        Fragment argumentFragment = new Liste_doroos();
                        argumentFragment.setArguments(data);
                        fragmentManager.beginTransaction().replace(R.id.main_container, argumentFragment).commit();


                    } else if (SKU_PREMIUM.equals("jalase_bistom")) {
                        myint = 0;
                        SharedPreferences.Editor sh1010 = getSharedPreferences("J20-pp00beh", Activity.MODE_PRIVATE).edit();
                        sh1010.putString("E.fthz20beh", "gtrffredfrsrgfrhv#$@$%^&*(*fg&sf^%sbtgdgfnyfb");
                        sh1010.commit();

                        Bundle data = new Bundle();
                        data.putString("name", "20");
                        Fragment argumentFragment = new Liste_doroos();
                        argumentFragment.setArguments(data);
                        fragmentManager.beginTransaction().replace(R.id.main_container , argumentFragment).commit();
                    }


                }
            }
        };







    }

    int myint = 1;


    @Override
    public void onBackPressed() {



        if (myint==1) {
            Toast.makeText(Asli.this, "موفق باشید", Toast.LENGTH_SHORT).show();
            mp.stop();
            super.onBackPressed();
        } else {
            myint = 1;
            frm.removeAllViewsInLayout();
            bottomNavigation.setSelectedItemId(R.id.action_home);
        }
    }

    @Override
    protected void onPause() {

        mp.stop();
        super.onPause();
    }

    @Override
    public void onDestroy() {
        //از سرویس در زمان اتمام عمر activity قطع شوید
        super.onDestroy();
        if (mHelper != null) mHelper.dispose();
        mp.stop();
        mHelper = null;

    }

    private void MasrafSeke(Purchase kala){
        // برای اینکه کاربر فقط یکبار بتواند از کالای فروشی استفاده کند
        // باید بعد از خرید آن کالا را مصرف کنیم
        // در غیر اینصورت کاربر با یکبار خرید محصول می تواند چندبار از آن استفاده کند

    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        Log.d(TAG, "onActivityResult(" + requestCode + "," + resultCode + "," + data);


        // Pass on the activity result to the helper for handling
        if (!mHelper.handleActivityResult(requestCode, resultCode, data)) {
            super.onActivityResult(requestCode, resultCode, data);
        } else {
            Log.d(TAG, "onActivityResult handled by IABUtil.");
        }
    }


}