package com.google.firebase.firestore.local;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class o1 implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean[] f19014a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SQLiteStatement f19015b;

    public /* synthetic */ o1(boolean[] zArr, SQLiteStatement sQLiteStatement) {
        this.f19014a = zArr;
        this.f19015b = sQLiteStatement;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        z1.a0(this.f19014a, this.f19015b, (Cursor) obj);
    }
}
