package com.google.firebase.messaging;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.messaging.e;
import java.util.Map;
/* compiled from: RemoteMessage.java */
@SafeParcelable.Class(creator = "RemoteMessageCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes2.dex */
public final class o0 extends AbstractSafeParcelable {
    public static final Parcelable.Creator<o0> CREATOR = new p0();
    @SafeParcelable.Field(id = 2)

    /* renamed from: a  reason: collision with root package name */
    Bundle f19553a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, String> f19554b;

    /* renamed from: c  reason: collision with root package name */
    private c f19555c;

    /* compiled from: RemoteMessage.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Bundle f19556a;

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, String> f19557b;

        public b(String str) {
            Bundle bundle = new Bundle();
            this.f19556a = bundle;
            this.f19557b = new androidx.collection.a();
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("google.to", str);
                return;
            }
            throw new IllegalArgumentException("Invalid to: " + str);
        }

        public b a(String str, String str2) {
            this.f19557b.put(str, str2);
            return this;
        }

        public o0 b() {
            Bundle bundle = new Bundle();
            for (Map.Entry<String, String> entry : this.f19557b.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
            bundle.putAll(this.f19556a);
            this.f19556a.remove("from");
            return new o0(bundle);
        }
    }

    /* compiled from: RemoteMessage.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final String f19558a;

        /* renamed from: b  reason: collision with root package name */
        private final String f19559b;

        /* renamed from: c  reason: collision with root package name */
        private final String[] f19560c;

        /* renamed from: d  reason: collision with root package name */
        private final String f19561d;

        /* renamed from: e  reason: collision with root package name */
        private final String f19562e;

        /* renamed from: f  reason: collision with root package name */
        private final String[] f19563f;

        /* renamed from: g  reason: collision with root package name */
        private final String f19564g;

        /* renamed from: h  reason: collision with root package name */
        private final String f19565h;

        /* renamed from: i  reason: collision with root package name */
        private final String f19566i;

        /* renamed from: j  reason: collision with root package name */
        private final String f19567j;

        /* renamed from: k  reason: collision with root package name */
        private final String f19568k;

        /* renamed from: l  reason: collision with root package name */
        private final String f19569l;

        /* renamed from: m  reason: collision with root package name */
        private final String f19570m;

        /* renamed from: n  reason: collision with root package name */
        private final Uri f19571n;

        /* renamed from: o  reason: collision with root package name */
        private final String f19572o;

        /* renamed from: p  reason: collision with root package name */
        private final Integer f19573p;

        /* renamed from: q  reason: collision with root package name */
        private final Integer f19574q;

        /* renamed from: r  reason: collision with root package name */
        private final Integer f19575r;

        /* renamed from: s  reason: collision with root package name */
        private final int[] f19576s;

        /* renamed from: t  reason: collision with root package name */
        private final Long f19577t;

        /* renamed from: u  reason: collision with root package name */
        private final boolean f19578u;

        /* renamed from: v  reason: collision with root package name */
        private final boolean f19579v;

        /* renamed from: w  reason: collision with root package name */
        private final boolean f19580w;

        /* renamed from: x  reason: collision with root package name */
        private final boolean f19581x;

        /* renamed from: y  reason: collision with root package name */
        private final boolean f19582y;

        /* renamed from: z  reason: collision with root package name */
        private final long[] f19583z;

        private static String[] d(h0 h0Var, String str) {
            Object[] g10 = h0Var.g(str);
            if (g10 == null) {
                return null;
            }
            String[] strArr = new String[g10.length];
            for (int i10 = 0; i10 < g10.length; i10++) {
                strArr[i10] = String.valueOf(g10[i10]);
            }
            return strArr;
        }

        public String a() {
            return this.f19561d;
        }

        public String b() {
            return this.f19570m;
        }

        public Uri c() {
            String str = this.f19565h;
            if (str != null) {
                return Uri.parse(str);
            }
            return null;
        }

        public String e() {
            return this.f19558a;
        }

        private c(h0 h0Var) {
            this.f19558a = h0Var.p("gcm.n.title");
            this.f19559b = h0Var.h("gcm.n.title");
            this.f19560c = d(h0Var, "gcm.n.title");
            this.f19561d = h0Var.p("gcm.n.body");
            this.f19562e = h0Var.h("gcm.n.body");
            this.f19563f = d(h0Var, "gcm.n.body");
            this.f19564g = h0Var.p("gcm.n.icon");
            this.f19566i = h0Var.o();
            this.f19567j = h0Var.p("gcm.n.tag");
            this.f19568k = h0Var.p("gcm.n.color");
            this.f19569l = h0Var.p("gcm.n.click_action");
            this.f19570m = h0Var.p("gcm.n.android_channel_id");
            this.f19571n = h0Var.f();
            this.f19565h = h0Var.p("gcm.n.image");
            this.f19572o = h0Var.p("gcm.n.ticker");
            this.f19573p = h0Var.b("gcm.n.notification_priority");
            this.f19574q = h0Var.b("gcm.n.visibility");
            this.f19575r = h0Var.b("gcm.n.notification_count");
            this.f19578u = h0Var.a("gcm.n.sticky");
            this.f19579v = h0Var.a("gcm.n.local_only");
            this.f19580w = h0Var.a("gcm.n.default_sound");
            this.f19581x = h0Var.a("gcm.n.default_vibrate_timings");
            this.f19582y = h0Var.a("gcm.n.default_light_settings");
            this.f19577t = h0Var.j("gcm.n.event_time");
            this.f19576s = h0Var.e();
            this.f19583z = h0Var.q();
        }
    }

    @SafeParcelable.Constructor
    public o0(@SafeParcelable.Param(id = 2) Bundle bundle) {
        this.f19553a = bundle;
    }

    public c f() {
        if (this.f19555c == null && h0.t(this.f19553a)) {
            this.f19555c = new c(new h0(this.f19553a));
        }
        return this.f19555c;
    }

    public Map<String, String> getData() {
        if (this.f19554b == null) {
            this.f19554b = e.a.a(this.f19553a);
        }
        return this.f19554b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        p0.c(this, parcel, i10);
    }
}
