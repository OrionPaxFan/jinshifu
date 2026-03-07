package com.jinshifu.app;

import android.os.Bundle;
import android.webkit.JavascriptInterface;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getBridge() != null && getBridge().getWebView() != null) {
            getBridge().getWebView().addJavascriptInterface(new JinShiFuNativeAdsBridge(), "JinShiFuNativeAds");
        }
    }

    private class JinShiFuNativeAdsBridge {
        @JavascriptInterface
        public boolean isAdEnabled() {
            return false;
        }

        @JavascriptInterface
        public void reloadBanner() {
            // Reserved for future ad SDK integration.
        }
    }
}
