
package com.supergame.app;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private WebView navegador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        navegador = new WebView(this);
        setContentView(navegador);

        WebSettings definicoes = navegador.getSettings();
        definicoes.setJavaScriptEnabled(true);
        definicoes.setDomStorageEnabled(true);

        navegador.loadUrl("file:///android_asset/index.html");
    }

    @Override
    public void onBackPressed() {
        if (navegador.canGoBack()) {
            navegador.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
