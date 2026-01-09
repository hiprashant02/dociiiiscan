package com.vungle.ads.internal.load;

import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.load.k;
import com.vungle.ads.internal.util.p;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.a f41028a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.vungle.ads.internal.model.a f41029b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ p f41030c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Downloader f41031d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ com.vungle.ads.internal.executor.i f41032e;

    public /* synthetic */ j(k.a aVar, com.vungle.ads.internal.model.a aVar2, p pVar, Downloader downloader, com.vungle.ads.internal.executor.i iVar) {
        this.f41028a = aVar;
        this.f41029b = aVar2;
        this.f41030c = pVar;
        this.f41031d = downloader;
        this.f41032e = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k.m46downloadJs$lambda1(this.f41028a, this.f41029b, this.f41030c, this.f41031d, this.f41032e);
    }
}
