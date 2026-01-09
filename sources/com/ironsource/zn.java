package com.ironsource;
/* loaded from: classes4.dex */
public final class zn implements zp {

    /* renamed from: a  reason: collision with root package name */
    private final String f28669a;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f28670a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final String f28671b = "IronSource";

        private a() {
        }
    }

    public zn(String networkInstanceId) {
        kotlin.jvm.internal.r.g(networkInstanceId, "networkInstanceId");
        this.f28669a = networkInstanceId;
    }

    @Override // com.ironsource.zp
    public String value() {
        boolean z10;
        if (this.f28669a.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return "";
        }
        if (kotlin.jvm.internal.r.b(this.f28669a, "0") || kotlin.jvm.internal.r.b(this.f28669a, "IronSource")) {
            return "IronSource";
        }
        return "IronSource_" + this.f28669a;
    }
}
