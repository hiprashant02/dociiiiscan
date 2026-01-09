package com.google.firebase.firestore.local;

import android.database.Cursor;
import android.util.SparseArray;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d2 implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f2 f18881a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SparseArray f18882b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int[] f18883c;

    public /* synthetic */ d2(f2 f2Var, SparseArray sparseArray, int[] iArr) {
        this.f18881a = f2Var;
        this.f18882b = sparseArray;
        this.f18883c = iArr;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        this.f18881a.v(this.f18882b, this.f18883c, (Cursor) obj);
    }
}
