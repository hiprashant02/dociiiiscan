package com.vungle.ads.internal.load;

import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.load.d;
import java.io.File;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ File f41019a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d.b f41020b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadRequest f41021c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ d f41022d;

    public /* synthetic */ f(File file, d.b bVar, DownloadRequest downloadRequest, d dVar) {
        this.f41019a = file;
        this.f41020b = bVar;
        this.f41021c = downloadRequest;
        this.f41022d = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d.b.m43onSuccess$lambda1(this.f41019a, this.f41020b, this.f41021c, this.f41022d);
    }
}
