package com.google.firebase.firestore.local;

import android.database.Cursor;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e1 implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g1 f18895a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ xc.g f18896b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f18897c;

    public /* synthetic */ e1(g1 g1Var, xc.g gVar, Map map) {
        this.f18895a = g1Var;
        this.f18896b = gVar;
        this.f18897c = map;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        this.f18895a.l(this.f18896b, this.f18897c, (Cursor) obj);
    }
}
