package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.firestore.local.f2;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b2 implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f2 f18866a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.core.k0 f18867b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f2.c f18868c;

    public /* synthetic */ b2(f2 f2Var, com.google.firebase.firestore.core.k0 k0Var, f2.c cVar) {
        this.f18866a = f2Var;
        this.f18867b = k0Var;
        this.f18868c = cVar;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        this.f18866a.u(this.f18867b, this.f18868c, (Cursor) obj);
    }
}
