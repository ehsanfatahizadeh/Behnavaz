package com.ehsanfatahizadehgmail.behnavaz2s;



        import android.net.Uri;
        import android.support.v7.app.AppCompatActivity;
        import android.os.Bundle;
        import android.view.Window;
        import android.view.WindowManager;
        import android.widget.MediaController;
        import android.widget.VideoView;

public class Videos_act extends AppCompatActivity {


    VideoView vv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//Remove title bar
        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
//Remove notification bar
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);


        setContentView(R.layout.videos_act);



        String name = getIntent().getStringExtra("name");
        vv = (VideoView) findViewById(R.id.videoView);

        MediaController mediaController = new MediaController(Videos_act.this);
        mediaController.setAnchorView(vv);
        vv.setMediaController(mediaController);




      if (name.equals("11d")){
            String Buffer = "android.resource://com.ehsanfatahizadehgmail.behnavaz2s/"+ R.raw.gushi11;
            Uri uri = Uri.parse(Buffer);
            vv.setVideoURI(uri);
            vv.setZOrderOnTop(true);
            vv.start();
        }
        else if (name.equals("12d")){
            String Buffer = "android.resource://com.ehsanfatahizadehgmail.behnavaz2s/"+ R.raw.gushi12;
            Uri uri = Uri.parse(Buffer);
            vv.setVideoURI(uri);
            vv.setZOrderOnTop(true);
            vv.start();
        }
        else if (name.equals("13d")){
            String Buffer = "android.resource://com.ehsanfatahizadehgmail.behnavaz2s/"+ R.raw.gushi13;
            Uri uri = Uri.parse(Buffer);
            vv.setVideoURI(uri);
            vv.setZOrderOnTop(true);
            vv.start();
        }
        else if (name.equals("14d")){
            String Buffer = "android.resource://com.ehsanfatahizadehgmail.behnavaz2s/"+ R.raw.gushi14;
            Uri uri = Uri.parse(Buffer);
            vv.setVideoURI(uri);
            vv.setZOrderOnTop(true);
            vv.start();
        }
        else if (name.equals("15d")){
            String Buffer = "android.resource://com.ehsanfatahizadehgmail.behnavaz2s/"+ R.raw.gushi15;
            Uri uri = Uri.parse(Buffer);
            vv.setVideoURI(uri);
            vv.setZOrderOnTop(true);
            vv.start();
        }
        else if (name.equals("16d")){
            String Buffer = "android.resource://com.ehsanfatahizadehgmail.behnavaz2s/"+ R.raw.gushi16;
            Uri uri = Uri.parse(Buffer);
            vv.setVideoURI(uri);
            vv.setZOrderOnTop(true);
            vv.start();
        }
        else if (name.equals("17d")){
            String Buffer = "android.resource://com.ehsanfatahizadehgmail.behnavaz2s/"+ R.raw.gushi17;
            Uri uri = Uri.parse(Buffer);
            vv.setVideoURI(uri);
            vv.setZOrderOnTop(true);
            vv.start();
        }
        else if (name.equals("18d")){
            String Buffer = "android.resource://com.ehsanfatahizadehgmail.behnavaz2s/"+ R.raw.gushi18;
            Uri uri = Uri.parse(Buffer);
            vv.setVideoURI(uri);
            vv.setZOrderOnTop(true);
            vv.start();
        }
        else if (name.equals("19d")){
            String Buffer = "android.resource://com.ehsanfatahizadehgmail.behnavaz2s/"+ R.raw.gushi19;
            Uri uri = Uri.parse(Buffer);
            vv.setVideoURI(uri);
            vv.setZOrderOnTop(true);
            vv.start();
        }
        else if (name.equals("20d")){
            String Buffer = "android.resource://com.ehsanfatahizadehgmail.behnavaz2s/"+ R.raw.gushi20;
            Uri uri = Uri.parse(Buffer);
            vv.setVideoURI(uri);
            vv.setZOrderOnTop(true);

            vv.start();
        }

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();

        vv.pause();

    }
}
