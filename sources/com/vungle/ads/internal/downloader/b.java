package com.vungle.ads.internal.downloader;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadRequest f41002a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f41003b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f41004c;

    public /* synthetic */ b(DownloadRequest downloadRequest, c cVar, a aVar) {
        this.f41002a = downloadRequest;
        this.f41003b = cVar;
        this.f41004c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c.a(this.f41002a, this.f41003b, this.f41004c);
    }
}
