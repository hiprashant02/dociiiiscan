package com.google.firebase.firestore.local;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i1 implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean[] f18960a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SQLiteStatement f18961b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f18962c;

    public /* synthetic */ i1(boolean[] zArr, SQLiteStatement sQLiteStatement, long j10) {
        this.f18960a = zArr;
        this.f18961b = sQLiteStatement;
        this.f18962c = j10;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        z1.c0(this.f18960a, this.f18961b, this.f18962c, (Cursor) obj);
    }
}
