package com.google.gson.internal.sql;

import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import com.google.gson.q;
import java.sql.Timestamp;
import java.util.Date;
/* compiled from: SqlTypesSupport.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f20140a;

    /* renamed from: b  reason: collision with root package name */
    public static final DefaultDateTypeAdapter.b<? extends Date> f20141b;

    /* renamed from: c  reason: collision with root package name */
    public static final DefaultDateTypeAdapter.b<? extends Date> f20142c;

    /* renamed from: d  reason: collision with root package name */
    public static final q f20143d;

    /* renamed from: e  reason: collision with root package name */
    public static final q f20144e;

    /* renamed from: f  reason: collision with root package name */
    public static final q f20145f;

    /* compiled from: SqlTypesSupport.java */
    /* renamed from: com.google.gson.internal.sql.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0376a extends DefaultDateTypeAdapter.b<java.sql.Date> {
        C0376a(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.b
        /* renamed from: e */
        public java.sql.Date d(Date date) {
            return new java.sql.Date(date.getTime());
        }
    }

    /* compiled from: SqlTypesSupport.java */
    /* loaded from: classes2.dex */
    class b extends DefaultDateTypeAdapter.b<Timestamp> {
        b(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.b
        /* renamed from: e */
        public Timestamp d(Date date) {
            return new Timestamp(date.getTime());
        }
    }

    static {
        boolean z10;
        try {
            Class.forName("java.sql.Date");
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        f20140a = z10;
        if (z10) {
            f20141b = new C0376a(java.sql.Date.class);
            f20142c = new b(Timestamp.class);
            f20143d = SqlDateTypeAdapter.f20134b;
            f20144e = SqlTimeTypeAdapter.f20136b;
            f20145f = SqlTimestampTypeAdapter.f20138b;
            return;
        }
        f20141b = null;
        f20142c = null;
        f20143d = null;
        f20144e = null;
        f20145f = null;
    }
}
