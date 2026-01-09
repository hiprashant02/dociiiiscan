package com.google.firebase.firestore.local;

import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class f1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g1 f18906a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ byte[] f18907b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f18908c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f18909d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Map f18910e;

    public /* synthetic */ f1(g1 g1Var, byte[] bArr, int i10, int i11, Map map) {
        this.f18906a = g1Var;
        this.f18907b = bArr;
        this.f18908c = i10;
        this.f18909d = i11;
        this.f18910e = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g1.i(this.f18906a, this.f18907b, this.f18908c, this.f18909d, this.f18910e);
    }
}
