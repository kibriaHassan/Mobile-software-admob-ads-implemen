package com.ads.myapplication;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

public class MainActivity extends AppCompatActivity {
        Button button1,button2,button3;

    private AdView mAdView;
    private InterstitialAd mInterstitialAd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        button1 =findViewById(R.id.button1);
        button2 =findViewById(R.id.button2);
        button3 =findViewById(R.id.button3);
//==============================ads======================================

        MobileAds.initialize(this, new OnInitializationCompleteListener() {
            @Override
            public void onInitializationComplete(InitializationStatus initializationStatus) {
            }
        });

        mAdView = findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        mAdView.loadAd(adRequest);
//========InterstitialAd=======================
        setAds();

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //======================mInterstitialAd==================
                if (mInterstitialAd != null) {
                    mInterstitialAd.show(MainActivity.this);
                    mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                        @Override
                        public void onAdDismissedFullScreenContent() {
                            super.onAdDismissedFullScreenContent();
                            startActivity(new Intent(MainActivity.this,MainActivity2.class));
                            mInterstitialAd=null;
                            setAds();
                        }
                    });
                }
                else {
                    startActivity(new Intent(MainActivity.this,MainActivity2.class));

                }
                //===================mInterstitialAd======================================
            }
        });
  button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //======================mInterstitialAd==================
                if (mInterstitialAd != null) {
                    mInterstitialAd.show(MainActivity.this);
                    mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                        @Override
                        public void onAdDismissedFullScreenContent() {
                            super.onAdDismissedFullScreenContent();
                            startActivity(new Intent(MainActivity.this,MainActivity3.class));
                            mInterstitialAd=null;
                            setAds();
                        }
                    });
                }
                else {
                    startActivity(new Intent(MainActivity.this,MainActivity3.class));
                }
                //===================mInterstitialAd======================================
            }
        });

  button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //======================mInterstitialAd==================
                if (mInterstitialAd != null) {
                    mInterstitialAd.show(MainActivity.this);
                    mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                        @Override
                        public void onAdDismissedFullScreenContent() {
                            super.onAdDismissedFullScreenContent();
                            startActivity(new Intent(MainActivity.this,MainActivity4.class));
                            mInterstitialAd=null;
                            setAds();
                        }
                    });
                }
                else {
                    startActivity(new Intent(MainActivity.this,MainActivity4.class));

                }
                //===================mInterstitialAd======================================

            }
        });

    }


    //============InterstitialAd===============================================
    public void setAds(){
        AdRequest adRequest = new AdRequest.Builder().build();
        InterstitialAd.load(this,getString(R.string.Adsunit), adRequest,
                new InterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                        // The mInterstitialAd reference will be null until
                        // an ad is loaded.
                        mInterstitialAd = interstitialAd;
                    }
                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        // Handle the error

                        mInterstitialAd = null;
                    }
                });
    }
    //========================InterstitialAd====================================
}