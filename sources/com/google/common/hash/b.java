package com.google.common.hash;

import com.google.common.base.o;
import java.io.Serializable;
import java.util.zip.Checksum;
/* compiled from: ChecksumHashFunction.java */
/* loaded from: classes3.dex */
final class b extends a implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final f<? extends Checksum> f18381a;

    /* renamed from: b  reason: collision with root package name */
    private final int f18382b;

    /* renamed from: c  reason: collision with root package name */
    private final String f18383c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(f<? extends Checksum> fVar, int i10, String str) {
        boolean z10;
        this.f18381a = (f) o.n(fVar);
        if (i10 != 32 && i10 != 64) {
            z10 = false;
        } else {
            z10 = true;
        }
        o.h(z10, "bits (%s) must be either 32 or 64", i10);
        this.f18382b = i10;
        this.f18383c = (String) o.n(str);
    }

    public String toString() {
        return this.f18383c;
    }
}
