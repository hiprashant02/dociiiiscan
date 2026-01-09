package com.google.firebase.firestore.local;

import android.database.Cursor;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d1 implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g1 f18878a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ xc.g f18879b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f18880c;

    public /* synthetic */ d1(g1 g1Var, xc.g gVar, Map map) {
        this.f18878a = g1Var;
        this.f18879b = gVar;
        this.f18880c = map;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        this.f18878a.m(this.f18879b, this.f18880c, (Cursor) obj);
    }
}
