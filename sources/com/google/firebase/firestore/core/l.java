package com.google.firebase.firestore.core;
/* compiled from: DatabaseInfo.java */
/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.firebase.firestore.model.f f18756a;

    /* renamed from: b  reason: collision with root package name */
    private final String f18757b;

    /* renamed from: c  reason: collision with root package name */
    private final String f18758c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f18759d;

    public l(com.google.firebase.firestore.model.f fVar, String str, String str2, boolean z10) {
        this.f18756a = fVar;
        this.f18757b = str;
        this.f18758c = str2;
        this.f18759d = z10;
    }

    public com.google.firebase.firestore.model.f a() {
        return this.f18756a;
    }

    public String b() {
        return this.f18758c;
    }

    public String c() {
        return this.f18757b;
    }

    public boolean d() {
        return this.f18759d;
    }

    public String toString() {
        return "DatabaseInfo(databaseId:" + this.f18756a + " host:" + this.f18758c + ")";
    }
}
