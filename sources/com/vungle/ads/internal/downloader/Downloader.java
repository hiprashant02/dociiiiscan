package com.vungle.ads.internal.downloader;
/* compiled from: Downloader.kt */
/* loaded from: classes5.dex */
public interface Downloader {

    /* compiled from: Downloader.kt */
    /* loaded from: classes5.dex */
    public static final class RequestException extends Exception {
        public RequestException(String str) {
            super(str);
        }
    }

    void cancel(DownloadRequest downloadRequest);

    void cancelAll();

    void download(DownloadRequest downloadRequest, a aVar);
}
