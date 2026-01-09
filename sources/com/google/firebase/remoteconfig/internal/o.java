package com.google.firebase.remoteconfig.internal;

import android.content.SharedPreferences;
import java.util.Date;
/* compiled from: ConfigMetadataClient.java */
/* loaded from: classes2.dex */
public class o {

    /* renamed from: e  reason: collision with root package name */
    static final Date f19786e = new Date(-1);

    /* renamed from: f  reason: collision with root package name */
    static final Date f19787f = new Date(-1);

    /* renamed from: a  reason: collision with root package name */
    private final SharedPreferences f19788a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f19789b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final Object f19790c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private final Object f19791d = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConfigMetadataClient.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f19792a;

        /* renamed from: b  reason: collision with root package name */
        private Date f19793b;

        a(int i10, Date date) {
            this.f19792a = i10;
            this.f19793b = date;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Date a() {
            return this.f19793b;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int b() {
            return this.f19792a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConfigMetadataClient.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private int f19794a;

        /* renamed from: b  reason: collision with root package name */
        private Date f19795b;

        b(int i10, Date date) {
            this.f19794a = i10;
            this.f19795b = date;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Date a() {
            return this.f19795b;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int b() {
            return this.f19794a;
        }
    }

    public o(SharedPreferences sharedPreferences) {
        this.f19788a = sharedPreferences;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a a() {
        a aVar;
        synchronized (this.f19790c) {
            aVar = new a(this.f19788a.getInt("num_failed_fetches", 0), new Date(this.f19788a.getLong("backoff_end_time_in_millis", -1L)));
        }
        return aVar;
    }

    public long b() {
        return this.f19788a.getLong("fetch_timeout_in_seconds", 60L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String c() {
        return this.f19788a.getString("last_fetch_etag", null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Date d() {
        return new Date(this.f19788a.getLong("last_fetch_time_in_millis", -1L));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long e() {
        return this.f19788a.getLong("last_template_version", 0L);
    }

    public long f() {
        return this.f19788a.getLong("minimum_fetch_interval_in_seconds", ConfigFetchHandler.f19701j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b g() {
        b bVar;
        synchronized (this.f19791d) {
            bVar = new b(this.f19788a.getInt("num_failed_realtime_streams", 0), new Date(this.f19788a.getLong("realtime_backoff_end_time_in_millis", -1L)));
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        j(0, f19787f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        n(0, f19787f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(int i10, Date date) {
        synchronized (this.f19790c) {
            this.f19788a.edit().putInt("num_failed_fetches", i10).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    public void k(jd.i iVar) {
        synchronized (this.f19789b) {
            this.f19788a.edit().putLong("fetch_timeout_in_seconds", iVar.a()).putLong("minimum_fetch_interval_in_seconds", iVar.b()).commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(String str) {
        synchronized (this.f19789b) {
            this.f19788a.edit().putString("last_fetch_etag", str).apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(long j10) {
        synchronized (this.f19789b) {
            this.f19788a.edit().putLong("last_template_version", j10).apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(int i10, Date date) {
        synchronized (this.f19791d) {
            this.f19788a.edit().putInt("num_failed_realtime_streams", i10).putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o() {
        synchronized (this.f19789b) {
            this.f19788a.edit().putInt("last_fetch_status", 1).apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(Date date) {
        synchronized (this.f19789b) {
            this.f19788a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q() {
        synchronized (this.f19789b) {
            this.f19788a.edit().putInt("last_fetch_status", 2).apply();
        }
    }
}
