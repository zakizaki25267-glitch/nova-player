package com.zaki.nova;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    public class Bridge2 {
        @JavascriptInterface
        public void play(String url, String title) {
            startActivity(new Intent(MainActivity.this, PlayerActivity.class).putExtra("url", url));
        }
    }

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        getBridge().getWebView().addJavascriptInterface(new Bridge2(), "Player");
    }
}
