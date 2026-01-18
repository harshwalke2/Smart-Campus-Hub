package com.prathamesh.smartsrcoet;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.appcompat.app.AppCompatActivity;

public class Cheatsheet extends AppCompatActivity {
WebView wv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cheatsheet);


        wv = findViewById(R.id.webGdrive);
        wv.loadUrl("https://drive.google.com/drive/folders/1-11rFcCMxlzscQO4VpWr4TQ_LMZbHkju");
        wv.setWebViewClient(new Client());

        WebSettings ws = wv.getSettings();
        ws.setJavaScriptEnabled(true); // Corrected method name
        wv.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        wv.clearCache(true);
        wv.clearHistory();


        //// FOR DOWNLOADING ////-

//        wv.setDownloadListener(new DownloadListener() {
//            @Override
//            public void onDownloadStart(String url, String s1, String s2, String s3, long l) {
//                DownloadManager.Request req = new DownloadManager.Request(Uri.parse(url));
//                req.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
//                DownloadManager dm = (DownloadManager) getSystemService(DOWNLOAD_SERVICE);
//                dm.enqueue(req);
//                Toast.makeText(Cheatsheet.this, "Downloading Started......", Toast.LENGTH_SHORT).show();
//            }
//        });
    }

    private class Client extends WebViewClient {
        @Override
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
        }

        @Override
        @SuppressWarnings("deprecation")
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            view.loadUrl(url);
            return true;
        }


        @Override
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
        }
    }
}

//
//        wv = (WebView) findViewById(R.id.webGdrive);
//        wv.loadUrl("https://drive.google.com/drive/folders/1-11rFcCMxlzscQO4VpWr4TQ_LMZbHkju");
//         wv.setWebViewClient(new Client());
//
//         WebSettings ws = wv.getSettings();
//         ws.setJavaScriptEnabled(true);
//         wv.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
//         wv.clearCache(true);
//         wv.clearHistory();
//
//         wv.setDownloadListener(new DownloadListener() {
//             @Override
//             public void onDownloadStart(String url, String s1, String s2, String s3, long l) {
//
//                 DownloadManager.Request req = new DownloadManager.Request(Uri.parse(url));
//                 req.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
//                 DownloadManager dm = (DownloadManager) getSystemService(DOWNLOAD_SERVICE);
//                 dm.enqueue(req);
//
//                 Toast.makeText(Cheatsheet.this, "Downloading Started......", Toast.LENGTH_SHORT).show();
//
//             }
//         });
//
//
//    }
//
//
//    private class Client extends WebViewClient {
//        @Override
//        public void onPageStarted(WebView view, String url, Bitmap favicon) {
//            super.onPageStarted(view, url, favicon);
//        }
//
//        @Override
//        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
//            view.loadUrl(request.getUrl().toString());
//            return true;
//        }
//
//        @Override
//        public void onPageFinished(WebView view, String url) {
//            super.onPageFinished(view, url);
//        }
//    }
//}











