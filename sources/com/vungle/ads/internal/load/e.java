package com.vungle.ads.internal.load;

import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.downloader.a;
import com.vungle.ads.internal.load.d;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f41016a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadRequest f41017b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a.C0462a f41018c;

    public /* synthetic */ e(d dVar, DownloadRequest downloadRequest, a.C0462a c0462a) {
        this.f41016a = dVar;
        this.f41017b = downloadRequest;
        this.f41018c = c0462a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d.b.m42onError$lambda0(this.f41016a, this.f41017b, this.f41018c);
    }
}
