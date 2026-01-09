package com.android.volley;

import java.util.Collections;
import java.util.List;
import java.util.Map;
/* compiled from: Cache.java */
/* loaded from: classes.dex */
public interface a {

    /* compiled from: Cache.java */
    /* renamed from: com.android.volley.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0146a {

        /* renamed from: a  reason: collision with root package name */
        public byte[] f8684a;

        /* renamed from: b  reason: collision with root package name */
        public String f8685b;

        /* renamed from: c  reason: collision with root package name */
        public long f8686c;

        /* renamed from: d  reason: collision with root package name */
        public long f8687d;

        /* renamed from: e  reason: collision with root package name */
        public long f8688e;

        /* renamed from: f  reason: collision with root package name */
        public long f8689f;

        /* renamed from: g  reason: collision with root package name */
        public Map<String, String> f8690g = Collections.emptyMap();

        /* renamed from: h  reason: collision with root package name */
        public List<t2.b> f8691h;

        public boolean a() {
            return b(System.currentTimeMillis());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean b(long j10) {
            if (this.f8688e < j10) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean c(long j10) {
            if (this.f8689f < j10) {
                return true;
            }
            return false;
        }
    }

    void a();

    void b(String str, boolean z10);

    void c(String str, C0146a c0146a);

    void clear();

    C0146a get(String str);
}
