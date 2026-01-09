package com.google.zxing.oned;

import com.google.zxing.ReaderException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UPCEANExtensionSupport.java */
/* loaded from: classes2.dex */
public final class w {

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f20457c = {1, 1, 2};

    /* renamed from: a  reason: collision with root package name */
    private final u f20458a = new u();

    /* renamed from: b  reason: collision with root package name */
    private final v f20459b = new v();

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.zxing.i a(int i10, he.a aVar, int i11) {
        int[] m10 = x.m(aVar, i11, false, f20457c);
        try {
            return this.f20459b.b(i10, aVar, m10);
        } catch (ReaderException unused) {
            return this.f20458a.b(i10, aVar, m10);
        }
    }
}
