package com.vungle.ads.internal.model;

import gl.a2;
import gl.f2;
import gl.i0;
import gl.p1;
import gl.q1;
import kotlin.jvm.internal.r;
import kotlinx.serialization.UnknownFieldException;
/* compiled from: AppNode.kt */
@cl.h
/* loaded from: classes5.dex */
public final class c {
    public static final b Companion = new b(null);
    private final String appId;
    private final String bundle;
    private final String ver;

    /* compiled from: AppNode.kt */
    /* loaded from: classes5.dex */
    public static final class a implements i0<c> {
        public static final a INSTANCE;
        public static final /* synthetic */ el.f descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            q1 q1Var = new q1("com.vungle.ads.internal.model.AppNode", aVar, 3);
            q1Var.l("bundle", false);
            q1Var.l("ver", false);
            q1Var.l("id", false);
            descriptor = q1Var;
        }

        private a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            f2 f2Var = f2.f43867a;
            return new cl.c[]{f2Var, f2Var, f2Var};
        }

        @Override // cl.b
        public c deserialize(fl.e decoder) {
            String str;
            String str2;
            String str3;
            int i10;
            r.g(decoder, "decoder");
            el.f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            if (c10.n()) {
                String k10 = c10.k(descriptor2, 0);
                String k11 = c10.k(descriptor2, 1);
                str = k10;
                str2 = c10.k(descriptor2, 2);
                str3 = k11;
                i10 = 7;
            } else {
                String str4 = null;
                String str5 = null;
                String str6 = null;
                boolean z10 = true;
                int i11 = 0;
                while (z10) {
                    int E = c10.E(descriptor2);
                    if (E == -1) {
                        z10 = false;
                    } else if (E == 0) {
                        str4 = c10.k(descriptor2, 0);
                        i11 |= 1;
                    } else if (E == 1) {
                        str6 = c10.k(descriptor2, 1);
                        i11 |= 2;
                    } else if (E != 2) {
                        throw new UnknownFieldException(E);
                    } else {
                        str5 = c10.k(descriptor2, 2);
                        i11 |= 4;
                    }
                }
                str = str4;
                str2 = str5;
                str3 = str6;
                i10 = i11;
            }
            c10.b(descriptor2);
            return new c(i10, str, str3, str2, null);
        }

        @Override // cl.c, cl.i, cl.b
        public el.f getDescriptor() {
            return descriptor;
        }

        @Override // cl.i
        public void serialize(fl.f encoder, c value) {
            r.g(encoder, "encoder");
            r.g(value, "value");
            el.f descriptor2 = getDescriptor();
            fl.d c10 = encoder.c(descriptor2);
            c.write$Self(value, c10, descriptor2);
            c10.b(descriptor2);
        }

        @Override // gl.i0
        public cl.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    /* compiled from: AppNode.kt */
    /* loaded from: classes5.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final cl.c<c> serializer() {
            return a.INSTANCE;
        }
    }

    public /* synthetic */ c(int i10, String str, String str2, String str3, a2 a2Var) {
        if (7 != (i10 & 7)) {
            p1.a(i10, 7, a.INSTANCE.getDescriptor());
        }
        this.bundle = str;
        this.ver = str2;
        this.appId = str3;
    }

    public static /* synthetic */ c copy$default(c cVar, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cVar.bundle;
        }
        if ((i10 & 2) != 0) {
            str2 = cVar.ver;
        }
        if ((i10 & 4) != 0) {
            str3 = cVar.appId;
        }
        return cVar.copy(str, str2, str3);
    }

    public static final void write$Self(c self, fl.d output, el.f serialDesc) {
        r.g(self, "self");
        r.g(output, "output");
        r.g(serialDesc, "serialDesc");
        output.l(serialDesc, 0, self.bundle);
        output.l(serialDesc, 1, self.ver);
        output.l(serialDesc, 2, self.appId);
    }

    public final String component1() {
        return this.bundle;
    }

    public final String component2() {
        return this.ver;
    }

    public final String component3() {
        return this.appId;
    }

    public final c copy(String bundle, String ver, String appId) {
        r.g(bundle, "bundle");
        r.g(ver, "ver");
        r.g(appId, "appId");
        return new c(bundle, ver, appId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (r.b(this.bundle, cVar.bundle) && r.b(this.ver, cVar.ver) && r.b(this.appId, cVar.appId)) {
            return true;
        }
        return false;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final String getVer() {
        return this.ver;
    }

    public int hashCode() {
        return (((this.bundle.hashCode() * 31) + this.ver.hashCode()) * 31) + this.appId.hashCode();
    }

    public String toString() {
        return "AppNode(bundle=" + this.bundle + ", ver=" + this.ver + ", appId=" + this.appId + ')';
    }

    public c(String bundle, String ver, String appId) {
        r.g(bundle, "bundle");
        r.g(ver, "ver");
        r.g(appId, "appId");
        this.bundle = bundle;
        this.ver = ver;
        this.appId = appId;
    }

    public static /* synthetic */ void getAppId$annotations() {
    }
}
