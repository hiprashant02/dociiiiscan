package com.inmobi.media;

import java.io.File;
/* loaded from: classes4.dex */
public final class J3 {

    /* renamed from: a  reason: collision with root package name */
    public final String f21588a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f21589b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f21590c;

    /* renamed from: d  reason: collision with root package name */
    public I3 f21591d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ L3 f21592e;

    public J3(L3 l32, String str) {
        this.f21592e = l32;
        this.f21588a = str;
        this.f21589b = new long[l32.f21650h];
    }

    public final File a(int i10) {
        File file = this.f21592e.f21643a;
        return new File(file, this.f21588a + "." + i10);
    }

    public final File b(int i10) {
        File file = this.f21592e.f21643a;
        return new File(file, this.f21588a + "." + i10 + ".tmp");
    }
}
