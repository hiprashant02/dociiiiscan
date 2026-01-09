package com.vungle.ads.internal.load;

import com.vungle.ads.internal.load.k;
import java.io.File;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ File f41037a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ File f41038b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.vungle.ads.internal.model.a f41039c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ File f41040d;

    public /* synthetic */ m(File file, File file2, com.vungle.ads.internal.model.a aVar, File file3) {
        this.f41037a = file;
        this.f41038b = file2;
        this.f41039c = aVar;
        this.f41040d = file3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k.b.a(this.f41037a, this.f41038b, this.f41039c, this.f41040d);
    }
}
