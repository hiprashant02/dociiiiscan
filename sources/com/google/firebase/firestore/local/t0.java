package com.google.firebase.firestore.local;

import android.database.Cursor;
import java.util.List;
import java.util.Set;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class t0 implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z0 f19054a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Set f19055b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f19056c;

    public /* synthetic */ t0(z0 z0Var, Set set, List list) {
        this.f19054a = z0Var;
        this.f19055b = set;
        this.f19056c = list;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        this.f19054a.v(this.f19055b, this.f19056c, (Cursor) obj);
    }
}
