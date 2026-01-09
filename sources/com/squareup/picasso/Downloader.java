package com.squareup.picasso;

import okhttp3.Response;
/* loaded from: classes3.dex */
public interface Downloader {
    Response load(okhttp3.Request request);

    void shutdown();
}
