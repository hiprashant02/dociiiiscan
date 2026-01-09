package com.vungle.ads.internal.load;

import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.downloader.a;
import com.vungle.ads.internal.load.k;
import java.io.File;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a.C0462a f41033a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadRequest f41034b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.vungle.ads.internal.model.a f41035c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ File f41036d;

    public /* synthetic */ l(a.C0462a c0462a, DownloadRequest downloadRequest, com.vungle.ads.internal.model.a aVar, File file) {
        this.f41033a = c0462a;
        this.f41034b = downloadRequest;
        this.f41035c = aVar;
        this.f41036d = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k.b.m47onError$lambda0(this.f41033a, this.f41034b, this.f41035c, this.f41036d);
    }
}
