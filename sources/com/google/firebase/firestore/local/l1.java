package com.google.firebase.firestore.local;

import android.database.sqlite.SQLiteStatement;
import com.google.firebase.firestore.local.p;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class l1 implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p.a f19001a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SQLiteStatement f19002b;

    public /* synthetic */ l1(p.a aVar, SQLiteStatement sQLiteStatement) {
        this.f19001a = aVar;
        this.f19002b = sQLiteStatement;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        z1.V(this.f19001a, this.f19002b, (com.google.firebase.firestore.model.r) obj);
    }
}
