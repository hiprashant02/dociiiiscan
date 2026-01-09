package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzb;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private int f8522a;

    /* renamed from: b  reason: collision with root package name */
    private String f8523b;

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f8524a;

        /* renamed from: b  reason: collision with root package name */
        private String f8525b = "";

        /* synthetic */ a(s2.v vVar) {
        }

        public d a() {
            d dVar = new d();
            dVar.f8522a = this.f8524a;
            dVar.f8523b = this.f8525b;
            return dVar;
        }

        public a b(String str) {
            this.f8525b = str;
            return this;
        }

        public a c(int i10) {
            this.f8524a = i10;
            return this;
        }
    }

    public static a c() {
        return new a(null);
    }

    public String a() {
        return this.f8523b;
    }

    public int b() {
        return this.f8522a;
    }

    public String toString() {
        String zzh = zzb.zzh(this.f8522a);
        String str = this.f8523b;
        return "Response Code: " + zzh + ", Debug Message: " + str;
    }
}
