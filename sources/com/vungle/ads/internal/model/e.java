package com.vungle.ads.internal.model;

import com.box.androidsdk.content.models.BoxUser;
import com.inmobi.sdk.InMobiSdk;
import com.ironsource.b9;
import com.ironsource.tp;
import com.vungle.ads.internal.model.c;
import com.vungle.ads.internal.model.f;
import gl.a2;
import gl.b1;
import gl.f2;
import gl.i0;
import gl.p1;
import gl.q1;
import gl.r0;
import java.util.List;
import ki.b;
import kotlin.jvm.internal.r;
import kotlinx.serialization.UnknownFieldException;
/* compiled from: CommonRequestBody.kt */
@cl.h
/* loaded from: classes5.dex */
public final class e {
    public static final C0484e Companion = new C0484e(null);
    private final com.vungle.ads.internal.model.c app;
    private final com.vungle.ads.internal.model.f device;
    private h ext;
    private i request;
    private final j user;

    /* compiled from: CommonRequestBody.kt */
    /* loaded from: classes5.dex */
    public static final class a implements i0<e> {
        public static final a INSTANCE;
        public static final /* synthetic */ el.f descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            q1 q1Var = new q1("com.vungle.ads.internal.model.CommonRequestBody", aVar, 5);
            q1Var.l(b9.h.G, false);
            q1Var.l("app", true);
            q1Var.l(BoxUser.TYPE, true);
            q1Var.l("ext", true);
            q1Var.l(com.vungle.ads.internal.ui.b.REQUEST_KEY_EXTRA, true);
            descriptor = q1Var;
        }

        private a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            return new cl.c[]{f.a.INSTANCE, dl.a.s(c.a.INSTANCE), dl.a.s(j.a.INSTANCE), dl.a.s(h.a.INSTANCE), dl.a.s(i.a.INSTANCE)};
        }

        @Override // cl.b
        public e deserialize(fl.e decoder) {
            Object obj;
            Object obj2;
            Object obj3;
            Object obj4;
            int i10;
            Object obj5;
            r.g(decoder, "decoder");
            el.f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            Object obj6 = null;
            if (c10.n()) {
                obj5 = c10.G(descriptor2, 0, f.a.INSTANCE, null);
                obj = c10.D(descriptor2, 1, c.a.INSTANCE, null);
                obj2 = c10.D(descriptor2, 2, j.a.INSTANCE, null);
                obj3 = c10.D(descriptor2, 3, h.a.INSTANCE, null);
                obj4 = c10.D(descriptor2, 4, i.a.INSTANCE, null);
                i10 = 31;
            } else {
                boolean z10 = true;
                int i11 = 0;
                Object obj7 = null;
                Object obj8 = null;
                Object obj9 = null;
                Object obj10 = null;
                while (z10) {
                    int E = c10.E(descriptor2);
                    if (E == -1) {
                        z10 = false;
                    } else if (E == 0) {
                        obj6 = c10.G(descriptor2, 0, f.a.INSTANCE, obj6);
                        i11 |= 1;
                    } else if (E == 1) {
                        obj7 = c10.D(descriptor2, 1, c.a.INSTANCE, obj7);
                        i11 |= 2;
                    } else if (E == 2) {
                        obj8 = c10.D(descriptor2, 2, j.a.INSTANCE, obj8);
                        i11 |= 4;
                    } else if (E == 3) {
                        obj9 = c10.D(descriptor2, 3, h.a.INSTANCE, obj9);
                        i11 |= 8;
                    } else if (E != 4) {
                        throw new UnknownFieldException(E);
                    } else {
                        obj10 = c10.D(descriptor2, 4, i.a.INSTANCE, obj10);
                        i11 |= 16;
                    }
                }
                obj = obj7;
                obj2 = obj8;
                obj3 = obj9;
                obj4 = obj10;
                Object obj11 = obj6;
                i10 = i11;
                obj5 = obj11;
            }
            c10.b(descriptor2);
            return new e(i10, (com.vungle.ads.internal.model.f) obj5, (com.vungle.ads.internal.model.c) obj, (j) obj2, (h) obj3, (i) obj4, (a2) null);
        }

        @Override // cl.c, cl.i, cl.b
        public el.f getDescriptor() {
            return descriptor;
        }

        @Override // cl.i
        public void serialize(fl.f encoder, e value) {
            r.g(encoder, "encoder");
            r.g(value, "value");
            el.f descriptor2 = getDescriptor();
            fl.d c10 = encoder.c(descriptor2);
            e.write$Self(value, c10, descriptor2);
            c10.b(descriptor2);
        }

        @Override // gl.i0
        public cl.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    /* compiled from: CommonRequestBody.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class c {
        public static final b Companion = new b(null);
        private final String status;

        /* compiled from: CommonRequestBody.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<c> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.CommonRequestBody.CCPA", aVar, 1);
                q1Var.l("status", false);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                return new cl.c[]{f2.f43867a};
            }

            @Override // cl.b
            public c deserialize(fl.e decoder) {
                String str;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                int i10 = 1;
                if (c10.n()) {
                    str = c10.k(descriptor2, 0);
                } else {
                    int i11 = 0;
                    str = null;
                    while (i10 != 0) {
                        int E = c10.E(descriptor2);
                        if (E == -1) {
                            i10 = 0;
                        } else if (E != 0) {
                            throw new UnknownFieldException(E);
                        } else {
                            str = c10.k(descriptor2, 0);
                            i11 |= 1;
                        }
                    }
                    i10 = i11;
                }
                c10.b(descriptor2);
                return new c(i10, str, null);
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

        /* compiled from: CommonRequestBody.kt */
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

        public /* synthetic */ c(int i10, String str, a2 a2Var) {
            if (1 != (i10 & 1)) {
                p1.a(i10, 1, a.INSTANCE.getDescriptor());
            }
            this.status = str;
        }

        public static /* synthetic */ c copy$default(c cVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = cVar.status;
            }
            return cVar.copy(str);
        }

        public static final void write$Self(c self, fl.d output, el.f serialDesc) {
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            output.l(serialDesc, 0, self.status);
        }

        public final String component1() {
            return this.status;
        }

        public final c copy(String status) {
            r.g(status, "status");
            return new c(status);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && r.b(this.status, ((c) obj).status)) {
                return true;
            }
            return false;
        }

        public final String getStatus() {
            return this.status;
        }

        public int hashCode() {
            return this.status.hashCode();
        }

        public String toString() {
            return "CCPA(status=" + this.status + ')';
        }

        public c(String status) {
            r.g(status, "status");
            this.status = status;
        }
    }

    /* compiled from: CommonRequestBody.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class d {
        public static final b Companion = new b(null);
        private final Boolean isCoppa;

        /* compiled from: CommonRequestBody.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<d> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.CommonRequestBody.COPPA", aVar, 1);
                q1Var.l("is_coppa", false);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                return new cl.c[]{dl.a.s(gl.i.f43886a)};
            }

            @Override // cl.b
            public d deserialize(fl.e decoder) {
                Object obj;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                int i10 = 1;
                if (c10.n()) {
                    obj = c10.D(descriptor2, 0, gl.i.f43886a, null);
                } else {
                    int i11 = 0;
                    obj = null;
                    while (i10 != 0) {
                        int E = c10.E(descriptor2);
                        if (E == -1) {
                            i10 = 0;
                        } else if (E != 0) {
                            throw new UnknownFieldException(E);
                        } else {
                            obj = c10.D(descriptor2, 0, gl.i.f43886a, obj);
                            i11 |= 1;
                        }
                    }
                    i10 = i11;
                }
                c10.b(descriptor2);
                return new d(i10, (Boolean) obj, null);
            }

            @Override // cl.c, cl.i, cl.b
            public el.f getDescriptor() {
                return descriptor;
            }

            @Override // cl.i
            public void serialize(fl.f encoder, d value) {
                r.g(encoder, "encoder");
                r.g(value, "value");
                el.f descriptor2 = getDescriptor();
                fl.d c10 = encoder.c(descriptor2);
                d.write$Self(value, c10, descriptor2);
                c10.b(descriptor2);
            }

            @Override // gl.i0
            public cl.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }
        }

        /* compiled from: CommonRequestBody.kt */
        /* loaded from: classes5.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<d> serializer() {
                return a.INSTANCE;
            }
        }

        public /* synthetic */ d(int i10, Boolean bool, a2 a2Var) {
            if (1 != (i10 & 1)) {
                p1.a(i10, 1, a.INSTANCE.getDescriptor());
            }
            this.isCoppa = bool;
        }

        public static /* synthetic */ d copy$default(d dVar, Boolean bool, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bool = dVar.isCoppa;
            }
            return dVar.copy(bool);
        }

        public static final void write$Self(d self, fl.d output, el.f serialDesc) {
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            output.k(serialDesc, 0, gl.i.f43886a, self.isCoppa);
        }

        public final Boolean component1() {
            return this.isCoppa;
        }

        public final d copy(Boolean bool) {
            return new d(bool);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && r.b(this.isCoppa, ((d) obj).isCoppa)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            Boolean bool = this.isCoppa;
            if (bool == null) {
                return 0;
            }
            return bool.hashCode();
        }

        public final Boolean isCoppa() {
            return this.isCoppa;
        }

        public String toString() {
            return "COPPA(isCoppa=" + this.isCoppa + ')';
        }

        public d(Boolean bool) {
            this.isCoppa = bool;
        }

        public static /* synthetic */ void isCoppa$annotations() {
        }
    }

    /* compiled from: CommonRequestBody.kt */
    /* renamed from: com.vungle.ads.internal.model.e$e  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0484e {
        private C0484e() {
        }

        public /* synthetic */ C0484e(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final cl.c<e> serializer() {
            return a.INSTANCE;
        }
    }

    /* compiled from: CommonRequestBody.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class f {
        public static final b Companion = new b(null);
        private final String consentMessageVersion;
        private final String consentSource;
        private final String consentStatus;
        private final long consentTimestamp;

        /* compiled from: CommonRequestBody.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<f> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.CommonRequestBody.GDPR", aVar, 4);
                q1Var.l("consent_status", false);
                q1Var.l("consent_source", false);
                q1Var.l("consent_timestamp", false);
                q1Var.l("consent_message_version", false);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                f2 f2Var = f2.f43867a;
                return new cl.c[]{f2Var, f2Var, b1.f43830a, f2Var};
            }

            @Override // cl.b
            public f deserialize(fl.e decoder) {
                String str;
                String str2;
                int i10;
                String str3;
                long j10;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                if (c10.n()) {
                    String k10 = c10.k(descriptor2, 0);
                    String k11 = c10.k(descriptor2, 1);
                    long H = c10.H(descriptor2, 2);
                    str = k10;
                    str2 = c10.k(descriptor2, 3);
                    i10 = 15;
                    str3 = k11;
                    j10 = H;
                } else {
                    String str4 = null;
                    String str5 = null;
                    boolean z10 = true;
                    long j11 = 0;
                    String str6 = null;
                    int i11 = 0;
                    while (z10) {
                        int E = c10.E(descriptor2);
                        if (E == -1) {
                            z10 = false;
                        } else if (E == 0) {
                            str4 = c10.k(descriptor2, 0);
                            i11 |= 1;
                        } else if (E == 1) {
                            str5 = c10.k(descriptor2, 1);
                            i11 |= 2;
                        } else if (E == 2) {
                            j11 = c10.H(descriptor2, 2);
                            i11 |= 4;
                        } else if (E != 3) {
                            throw new UnknownFieldException(E);
                        } else {
                            str6 = c10.k(descriptor2, 3);
                            i11 |= 8;
                        }
                    }
                    str = str4;
                    str2 = str6;
                    i10 = i11;
                    str3 = str5;
                    j10 = j11;
                }
                c10.b(descriptor2);
                return new f(i10, str, str3, j10, str2, null);
            }

            @Override // cl.c, cl.i, cl.b
            public el.f getDescriptor() {
                return descriptor;
            }

            @Override // cl.i
            public void serialize(fl.f encoder, f value) {
                r.g(encoder, "encoder");
                r.g(value, "value");
                el.f descriptor2 = getDescriptor();
                fl.d c10 = encoder.c(descriptor2);
                f.write$Self(value, c10, descriptor2);
                c10.b(descriptor2);
            }

            @Override // gl.i0
            public cl.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }
        }

        /* compiled from: CommonRequestBody.kt */
        /* loaded from: classes5.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<f> serializer() {
                return a.INSTANCE;
            }
        }

        public /* synthetic */ f(int i10, String str, String str2, long j10, String str3, a2 a2Var) {
            if (15 != (i10 & 15)) {
                p1.a(i10, 15, a.INSTANCE.getDescriptor());
            }
            this.consentStatus = str;
            this.consentSource = str2;
            this.consentTimestamp = j10;
            this.consentMessageVersion = str3;
        }

        public static /* synthetic */ f copy$default(f fVar, String str, String str2, long j10, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = fVar.consentStatus;
            }
            if ((i10 & 2) != 0) {
                str2 = fVar.consentSource;
            }
            String str4 = str2;
            if ((i10 & 4) != 0) {
                j10 = fVar.consentTimestamp;
            }
            long j11 = j10;
            if ((i10 & 8) != 0) {
                str3 = fVar.consentMessageVersion;
            }
            return fVar.copy(str, str4, j11, str3);
        }

        public static final void write$Self(f self, fl.d output, el.f serialDesc) {
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            output.l(serialDesc, 0, self.consentStatus);
            output.l(serialDesc, 1, self.consentSource);
            output.F(serialDesc, 2, self.consentTimestamp);
            output.l(serialDesc, 3, self.consentMessageVersion);
        }

        public final String component1() {
            return this.consentStatus;
        }

        public final String component2() {
            return this.consentSource;
        }

        public final long component3() {
            return this.consentTimestamp;
        }

        public final String component4() {
            return this.consentMessageVersion;
        }

        public final f copy(String consentStatus, String consentSource, long j10, String consentMessageVersion) {
            r.g(consentStatus, "consentStatus");
            r.g(consentSource, "consentSource");
            r.g(consentMessageVersion, "consentMessageVersion");
            return new f(consentStatus, consentSource, j10, consentMessageVersion);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            if (r.b(this.consentStatus, fVar.consentStatus) && r.b(this.consentSource, fVar.consentSource) && this.consentTimestamp == fVar.consentTimestamp && r.b(this.consentMessageVersion, fVar.consentMessageVersion)) {
                return true;
            }
            return false;
        }

        public final String getConsentMessageVersion() {
            return this.consentMessageVersion;
        }

        public final String getConsentSource() {
            return this.consentSource;
        }

        public final String getConsentStatus() {
            return this.consentStatus;
        }

        public final long getConsentTimestamp() {
            return this.consentTimestamp;
        }

        public int hashCode() {
            return (((((this.consentStatus.hashCode() * 31) + this.consentSource.hashCode()) * 31) + Long.hashCode(this.consentTimestamp)) * 31) + this.consentMessageVersion.hashCode();
        }

        public String toString() {
            return "GDPR(consentStatus=" + this.consentStatus + ", consentSource=" + this.consentSource + ", consentTimestamp=" + this.consentTimestamp + ", consentMessageVersion=" + this.consentMessageVersion + ')';
        }

        public f(String consentStatus, String consentSource, long j10, String consentMessageVersion) {
            r.g(consentStatus, "consentStatus");
            r.g(consentSource, "consentSource");
            r.g(consentMessageVersion, "consentMessageVersion");
            this.consentStatus = consentStatus;
            this.consentSource = consentSource;
            this.consentTimestamp = j10;
            this.consentMessageVersion = consentMessageVersion;
        }

        public static /* synthetic */ void getConsentMessageVersion$annotations() {
        }

        public static /* synthetic */ void getConsentSource$annotations() {
        }

        public static /* synthetic */ void getConsentStatus$annotations() {
        }

        public static /* synthetic */ void getConsentTimestamp$annotations() {
        }
    }

    /* compiled from: CommonRequestBody.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class g {
        public static final b Companion = new b(null);
        private final String tcf;

        /* compiled from: CommonRequestBody.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<g> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.CommonRequestBody.IAB", aVar, 1);
                q1Var.l("tcf", false);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                return new cl.c[]{f2.f43867a};
            }

            @Override // cl.b
            public g deserialize(fl.e decoder) {
                String str;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                int i10 = 1;
                if (c10.n()) {
                    str = c10.k(descriptor2, 0);
                } else {
                    int i11 = 0;
                    str = null;
                    while (i10 != 0) {
                        int E = c10.E(descriptor2);
                        if (E == -1) {
                            i10 = 0;
                        } else if (E != 0) {
                            throw new UnknownFieldException(E);
                        } else {
                            str = c10.k(descriptor2, 0);
                            i11 |= 1;
                        }
                    }
                    i10 = i11;
                }
                c10.b(descriptor2);
                return new g(i10, str, null);
            }

            @Override // cl.c, cl.i, cl.b
            public el.f getDescriptor() {
                return descriptor;
            }

            @Override // cl.i
            public void serialize(fl.f encoder, g value) {
                r.g(encoder, "encoder");
                r.g(value, "value");
                el.f descriptor2 = getDescriptor();
                fl.d c10 = encoder.c(descriptor2);
                g.write$Self(value, c10, descriptor2);
                c10.b(descriptor2);
            }

            @Override // gl.i0
            public cl.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }
        }

        /* compiled from: CommonRequestBody.kt */
        /* loaded from: classes5.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<g> serializer() {
                return a.INSTANCE;
            }
        }

        public /* synthetic */ g(int i10, String str, a2 a2Var) {
            if (1 != (i10 & 1)) {
                p1.a(i10, 1, a.INSTANCE.getDescriptor());
            }
            this.tcf = str;
        }

        public static /* synthetic */ g copy$default(g gVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = gVar.tcf;
            }
            return gVar.copy(str);
        }

        public static final void write$Self(g self, fl.d output, el.f serialDesc) {
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            output.l(serialDesc, 0, self.tcf);
        }

        public final String component1() {
            return this.tcf;
        }

        public final g copy(String tcf) {
            r.g(tcf, "tcf");
            return new g(tcf);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof g) && r.b(this.tcf, ((g) obj).tcf)) {
                return true;
            }
            return false;
        }

        public final String getTcf() {
            return this.tcf;
        }

        public int hashCode() {
            return this.tcf.hashCode();
        }

        public String toString() {
            return "IAB(tcf=" + this.tcf + ')';
        }

        public g(String tcf) {
            r.g(tcf, "tcf");
            this.tcf = tcf;
        }

        public static /* synthetic */ void getTcf$annotations() {
        }
    }

    /* compiled from: CommonRequestBody.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class h {
        public static final b Companion = new b(null);
        private final String configExtension;
        private final Long configLastValidatedTimestamp;
        private String signals;

        /* compiled from: CommonRequestBody.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<h> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.CommonRequestBody.RequestExt", aVar, 3);
                q1Var.l("config_extension", true);
                q1Var.l("signals", true);
                q1Var.l("config_last_validated_ts", true);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                f2 f2Var = f2.f43867a;
                return new cl.c[]{dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(b1.f43830a)};
            }

            @Override // cl.b
            public h deserialize(fl.e decoder) {
                int i10;
                Object obj;
                Object obj2;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                Object obj3 = null;
                if (c10.n()) {
                    f2 f2Var = f2.f43867a;
                    Object D = c10.D(descriptor2, 0, f2Var, null);
                    obj = c10.D(descriptor2, 1, f2Var, null);
                    obj2 = c10.D(descriptor2, 2, b1.f43830a, null);
                    obj3 = D;
                    i10 = 7;
                } else {
                    boolean z10 = true;
                    int i11 = 0;
                    Object obj4 = null;
                    Object obj5 = null;
                    while (z10) {
                        int E = c10.E(descriptor2);
                        if (E == -1) {
                            z10 = false;
                        } else if (E == 0) {
                            obj3 = c10.D(descriptor2, 0, f2.f43867a, obj3);
                            i11 |= 1;
                        } else if (E == 1) {
                            obj4 = c10.D(descriptor2, 1, f2.f43867a, obj4);
                            i11 |= 2;
                        } else if (E != 2) {
                            throw new UnknownFieldException(E);
                        } else {
                            obj5 = c10.D(descriptor2, 2, b1.f43830a, obj5);
                            i11 |= 4;
                        }
                    }
                    i10 = i11;
                    obj = obj4;
                    obj2 = obj5;
                }
                c10.b(descriptor2);
                return new h(i10, (String) obj3, (String) obj, (Long) obj2, (a2) null);
            }

            @Override // cl.c, cl.i, cl.b
            public el.f getDescriptor() {
                return descriptor;
            }

            @Override // cl.i
            public void serialize(fl.f encoder, h value) {
                r.g(encoder, "encoder");
                r.g(value, "value");
                el.f descriptor2 = getDescriptor();
                fl.d c10 = encoder.c(descriptor2);
                h.write$Self(value, c10, descriptor2);
                c10.b(descriptor2);
            }

            @Override // gl.i0
            public cl.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }
        }

        /* compiled from: CommonRequestBody.kt */
        /* loaded from: classes5.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<h> serializer() {
                return a.INSTANCE;
            }
        }

        public h() {
            this((String) null, (String) null, (Long) null, 7, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ h copy$default(h hVar, String str, String str2, Long l10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = hVar.configExtension;
            }
            if ((i10 & 2) != 0) {
                str2 = hVar.signals;
            }
            if ((i10 & 4) != 0) {
                l10 = hVar.configLastValidatedTimestamp;
            }
            return hVar.copy(str, str2, l10);
        }

        public static final void write$Self(h self, fl.d output, el.f serialDesc) {
            boolean z10;
            boolean z11;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z12 = false;
            if (output.m(serialDesc, 0) || self.configExtension != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, f2.f43867a, self.configExtension);
            }
            if (output.m(serialDesc, 1) || self.signals != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                output.k(serialDesc, 1, f2.f43867a, self.signals);
            }
            if (output.m(serialDesc, 2) || self.configLastValidatedTimestamp != null) {
                z12 = true;
            }
            if (z12) {
                output.k(serialDesc, 2, b1.f43830a, self.configLastValidatedTimestamp);
            }
        }

        public final String component1() {
            return this.configExtension;
        }

        public final String component2() {
            return this.signals;
        }

        public final Long component3() {
            return this.configLastValidatedTimestamp;
        }

        public final h copy(String str, String str2, Long l10) {
            return new h(str, str2, l10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            if (r.b(this.configExtension, hVar.configExtension) && r.b(this.signals, hVar.signals) && r.b(this.configLastValidatedTimestamp, hVar.configLastValidatedTimestamp)) {
                return true;
            }
            return false;
        }

        public final String getConfigExtension() {
            return this.configExtension;
        }

        public final Long getConfigLastValidatedTimestamp() {
            return this.configLastValidatedTimestamp;
        }

        public final String getSignals() {
            return this.signals;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            String str = this.configExtension;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.signals;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            Long l10 = this.configLastValidatedTimestamp;
            if (l10 != null) {
                i10 = l10.hashCode();
            }
            return i12 + i10;
        }

        public final void setSignals(String str) {
            this.signals = str;
        }

        public String toString() {
            return "RequestExt(configExtension=" + this.configExtension + ", signals=" + this.signals + ", configLastValidatedTimestamp=" + this.configLastValidatedTimestamp + ')';
        }

        public /* synthetic */ h(int i10, String str, String str2, Long l10, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.configExtension = null;
            } else {
                this.configExtension = str;
            }
            if ((i10 & 2) == 0) {
                this.signals = null;
            } else {
                this.signals = str2;
            }
            if ((i10 & 4) == 0) {
                this.configLastValidatedTimestamp = null;
            } else {
                this.configLastValidatedTimestamp = l10;
            }
        }

        public h(String str, String str2, Long l10) {
            this.configExtension = str;
            this.signals = str2;
            this.configLastValidatedTimestamp = l10;
        }

        public /* synthetic */ h(String str, String str2, Long l10, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : l10);
        }

        public static /* synthetic */ void getConfigExtension$annotations() {
        }

        public static /* synthetic */ void getConfigLastValidatedTimestamp$annotations() {
        }

        public static /* synthetic */ void getSignals$annotations() {
        }
    }

    /* compiled from: CommonRequestBody.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class i {
        public static final b Companion = new b(null);
        private b adSize;
        private final Long adStartTime;
        private final String advAppId;
        private final String placementReferenceId;
        private final List<String> placements;
        private final String user;

        /* compiled from: CommonRequestBody.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<i> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.CommonRequestBody.RequestParam", aVar, 6);
                q1Var.l(tp.f27829c, true);
                q1Var.l("ad_size", true);
                q1Var.l("ad_start_time", true);
                q1Var.l("app_id", true);
                q1Var.l("placement_reference_id", true);
                q1Var.l(BoxUser.TYPE, true);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                f2 f2Var = f2.f43867a;
                return new cl.c[]{dl.a.s(new gl.f(f2Var)), dl.a.s(b.a.INSTANCE), dl.a.s(b1.f43830a), dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(f2Var)};
            }

            @Override // cl.b
            public i deserialize(fl.e decoder) {
                Object obj;
                Object obj2;
                Object obj3;
                Object obj4;
                Object obj5;
                int i10;
                Object obj6;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                int i11 = 5;
                Object obj7 = null;
                if (c10.n()) {
                    f2 f2Var = f2.f43867a;
                    obj6 = c10.D(descriptor2, 0, new gl.f(f2Var), null);
                    obj = c10.D(descriptor2, 1, b.a.INSTANCE, null);
                    obj2 = c10.D(descriptor2, 2, b1.f43830a, null);
                    obj3 = c10.D(descriptor2, 3, f2Var, null);
                    obj4 = c10.D(descriptor2, 4, f2Var, null);
                    obj5 = c10.D(descriptor2, 5, f2Var, null);
                    i10 = 63;
                } else {
                    boolean z10 = true;
                    int i12 = 0;
                    Object obj8 = null;
                    Object obj9 = null;
                    Object obj10 = null;
                    Object obj11 = null;
                    Object obj12 = null;
                    while (z10) {
                        int E = c10.E(descriptor2);
                        switch (E) {
                            case -1:
                                z10 = false;
                                i11 = 5;
                            case 0:
                                obj7 = c10.D(descriptor2, 0, new gl.f(f2.f43867a), obj7);
                                i12 |= 1;
                                i11 = 5;
                            case 1:
                                obj8 = c10.D(descriptor2, 1, b.a.INSTANCE, obj8);
                                i12 |= 2;
                            case 2:
                                obj9 = c10.D(descriptor2, 2, b1.f43830a, obj9);
                                i12 |= 4;
                            case 3:
                                obj10 = c10.D(descriptor2, 3, f2.f43867a, obj10);
                                i12 |= 8;
                            case 4:
                                obj11 = c10.D(descriptor2, 4, f2.f43867a, obj11);
                                i12 |= 16;
                            case 5:
                                obj12 = c10.D(descriptor2, i11, f2.f43867a, obj12);
                                i12 |= 32;
                            default:
                                throw new UnknownFieldException(E);
                        }
                    }
                    obj = obj8;
                    obj2 = obj9;
                    obj3 = obj10;
                    obj4 = obj11;
                    obj5 = obj12;
                    Object obj13 = obj7;
                    i10 = i12;
                    obj6 = obj13;
                }
                c10.b(descriptor2);
                return new i(i10, (List) obj6, (b) obj, (Long) obj2, (String) obj3, (String) obj4, (String) obj5, (a2) null);
            }

            @Override // cl.c, cl.i, cl.b
            public el.f getDescriptor() {
                return descriptor;
            }

            @Override // cl.i
            public void serialize(fl.f encoder, i value) {
                r.g(encoder, "encoder");
                r.g(value, "value");
                el.f descriptor2 = getDescriptor();
                fl.d c10 = encoder.c(descriptor2);
                i.write$Self(value, c10, descriptor2);
                c10.b(descriptor2);
            }

            @Override // gl.i0
            public cl.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }
        }

        /* compiled from: CommonRequestBody.kt */
        /* loaded from: classes5.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<i> serializer() {
                return a.INSTANCE;
            }
        }

        public i() {
            this((List) null, (b) null, (Long) null, (String) null, (String) null, (String) null, 63, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ i copy$default(i iVar, List list, b bVar, Long l10, String str, String str2, String str3, int i10, Object obj) {
            List<String> list2 = list;
            if ((i10 & 1) != 0) {
                list2 = iVar.placements;
            }
            if ((i10 & 2) != 0) {
                bVar = iVar.adSize;
            }
            b bVar2 = bVar;
            if ((i10 & 4) != 0) {
                l10 = iVar.adStartTime;
            }
            Long l11 = l10;
            if ((i10 & 8) != 0) {
                str = iVar.advAppId;
            }
            String str4 = str;
            if ((i10 & 16) != 0) {
                str2 = iVar.placementReferenceId;
            }
            String str5 = str2;
            if ((i10 & 32) != 0) {
                str3 = iVar.user;
            }
            return iVar.copy(list2, bVar2, l11, str4, str5, str3);
        }

        public static final void write$Self(i self, fl.d output, el.f serialDesc) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z15 = false;
            if (output.m(serialDesc, 0) || self.placements != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, new gl.f(f2.f43867a), self.placements);
            }
            if (output.m(serialDesc, 1) || self.adSize != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                output.k(serialDesc, 1, b.a.INSTANCE, self.adSize);
            }
            if (output.m(serialDesc, 2) || self.adStartTime != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                output.k(serialDesc, 2, b1.f43830a, self.adStartTime);
            }
            if (output.m(serialDesc, 3) || self.advAppId != null) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z13) {
                output.k(serialDesc, 3, f2.f43867a, self.advAppId);
            }
            if (output.m(serialDesc, 4) || self.placementReferenceId != null) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z14) {
                output.k(serialDesc, 4, f2.f43867a, self.placementReferenceId);
            }
            if (output.m(serialDesc, 5) || self.user != null) {
                z15 = true;
            }
            if (z15) {
                output.k(serialDesc, 5, f2.f43867a, self.user);
            }
        }

        public final List<String> component1() {
            return this.placements;
        }

        public final b component2() {
            return this.adSize;
        }

        public final Long component3() {
            return this.adStartTime;
        }

        public final String component4() {
            return this.advAppId;
        }

        public final String component5() {
            return this.placementReferenceId;
        }

        public final String component6() {
            return this.user;
        }

        public final i copy(List<String> list, b bVar, Long l10, String str, String str2, String str3) {
            return new i(list, bVar, l10, str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (r.b(this.placements, iVar.placements) && r.b(this.adSize, iVar.adSize) && r.b(this.adStartTime, iVar.adStartTime) && r.b(this.advAppId, iVar.advAppId) && r.b(this.placementReferenceId, iVar.placementReferenceId) && r.b(this.user, iVar.user)) {
                return true;
            }
            return false;
        }

        public final b getAdSize() {
            return this.adSize;
        }

        public final Long getAdStartTime() {
            return this.adStartTime;
        }

        public final String getAdvAppId() {
            return this.advAppId;
        }

        public final String getPlacementReferenceId() {
            return this.placementReferenceId;
        }

        public final List<String> getPlacements() {
            return this.placements;
        }

        public final String getUser() {
            return this.user;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4;
            int hashCode5;
            List<String> list = this.placements;
            int i10 = 0;
            if (list == null) {
                hashCode = 0;
            } else {
                hashCode = list.hashCode();
            }
            int i11 = hashCode * 31;
            b bVar = this.adSize;
            if (bVar == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = bVar.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            Long l10 = this.adStartTime;
            if (l10 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = l10.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            String str = this.advAppId;
            if (str == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = str.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            String str2 = this.placementReferenceId;
            if (str2 == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = str2.hashCode();
            }
            int i15 = (i14 + hashCode5) * 31;
            String str3 = this.user;
            if (str3 != null) {
                i10 = str3.hashCode();
            }
            return i15 + i10;
        }

        public final void setAdSize(b bVar) {
            this.adSize = bVar;
        }

        public String toString() {
            return "RequestParam(placements=" + this.placements + ", adSize=" + this.adSize + ", adStartTime=" + this.adStartTime + ", advAppId=" + this.advAppId + ", placementReferenceId=" + this.placementReferenceId + ", user=" + this.user + ')';
        }

        public /* synthetic */ i(int i10, List list, b bVar, Long l10, String str, String str2, String str3, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.placements = null;
            } else {
                this.placements = list;
            }
            if ((i10 & 2) == 0) {
                this.adSize = null;
            } else {
                this.adSize = bVar;
            }
            if ((i10 & 4) == 0) {
                this.adStartTime = null;
            } else {
                this.adStartTime = l10;
            }
            if ((i10 & 8) == 0) {
                this.advAppId = null;
            } else {
                this.advAppId = str;
            }
            if ((i10 & 16) == 0) {
                this.placementReferenceId = null;
            } else {
                this.placementReferenceId = str2;
            }
            if ((i10 & 32) == 0) {
                this.user = null;
            } else {
                this.user = str3;
            }
        }

        public i(List<String> list, b bVar, Long l10, String str, String str2, String str3) {
            this.placements = list;
            this.adSize = bVar;
            this.adStartTime = l10;
            this.advAppId = str;
            this.placementReferenceId = str2;
            this.user = str3;
        }

        public /* synthetic */ i(List list, b bVar, Long l10, String str, String str2, String str3, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : bVar, (i10 & 4) != 0 ? null : l10, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : str3);
        }

        public static /* synthetic */ void getAdSize$annotations() {
        }

        public static /* synthetic */ void getAdStartTime$annotations() {
        }

        public static /* synthetic */ void getAdvAppId$annotations() {
        }

        public static /* synthetic */ void getPlacementReferenceId$annotations() {
        }
    }

    /* compiled from: CommonRequestBody.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class j {
        public static final b Companion = new b(null);
        private c ccpa;
        private d coppa;
        private ki.b fpd;
        private f gdpr;
        private g iab;

        /* compiled from: CommonRequestBody.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<j> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.CommonRequestBody.User", aVar, 5);
                q1Var.l(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES, true);
                q1Var.l("ccpa", true);
                q1Var.l("coppa", true);
                q1Var.l("fpd", true);
                q1Var.l("iab", true);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                return new cl.c[]{dl.a.s(f.a.INSTANCE), dl.a.s(c.a.INSTANCE), dl.a.s(d.a.INSTANCE), dl.a.s(b.a.INSTANCE), dl.a.s(g.a.INSTANCE)};
            }

            @Override // cl.b
            public j deserialize(fl.e decoder) {
                Object obj;
                Object obj2;
                Object obj3;
                Object obj4;
                int i10;
                Object obj5;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                Object obj6 = null;
                if (c10.n()) {
                    obj5 = c10.D(descriptor2, 0, f.a.INSTANCE, null);
                    obj = c10.D(descriptor2, 1, c.a.INSTANCE, null);
                    obj2 = c10.D(descriptor2, 2, d.a.INSTANCE, null);
                    obj3 = c10.D(descriptor2, 3, b.a.INSTANCE, null);
                    obj4 = c10.D(descriptor2, 4, g.a.INSTANCE, null);
                    i10 = 31;
                } else {
                    boolean z10 = true;
                    int i11 = 0;
                    Object obj7 = null;
                    Object obj8 = null;
                    Object obj9 = null;
                    Object obj10 = null;
                    while (z10) {
                        int E = c10.E(descriptor2);
                        if (E == -1) {
                            z10 = false;
                        } else if (E == 0) {
                            obj6 = c10.D(descriptor2, 0, f.a.INSTANCE, obj6);
                            i11 |= 1;
                        } else if (E == 1) {
                            obj7 = c10.D(descriptor2, 1, c.a.INSTANCE, obj7);
                            i11 |= 2;
                        } else if (E == 2) {
                            obj8 = c10.D(descriptor2, 2, d.a.INSTANCE, obj8);
                            i11 |= 4;
                        } else if (E == 3) {
                            obj9 = c10.D(descriptor2, 3, b.a.INSTANCE, obj9);
                            i11 |= 8;
                        } else if (E != 4) {
                            throw new UnknownFieldException(E);
                        } else {
                            obj10 = c10.D(descriptor2, 4, g.a.INSTANCE, obj10);
                            i11 |= 16;
                        }
                    }
                    obj = obj7;
                    obj2 = obj8;
                    obj3 = obj9;
                    obj4 = obj10;
                    Object obj11 = obj6;
                    i10 = i11;
                    obj5 = obj11;
                }
                c10.b(descriptor2);
                return new j(i10, (f) obj5, (c) obj, (d) obj2, (ki.b) obj3, (g) obj4, (a2) null);
            }

            @Override // cl.c, cl.i, cl.b
            public el.f getDescriptor() {
                return descriptor;
            }

            @Override // cl.i
            public void serialize(fl.f encoder, j value) {
                r.g(encoder, "encoder");
                r.g(value, "value");
                el.f descriptor2 = getDescriptor();
                fl.d c10 = encoder.c(descriptor2);
                j.write$Self(value, c10, descriptor2);
                c10.b(descriptor2);
            }

            @Override // gl.i0
            public cl.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }
        }

        /* compiled from: CommonRequestBody.kt */
        /* loaded from: classes5.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<j> serializer() {
                return a.INSTANCE;
            }
        }

        public j() {
            this((f) null, (c) null, (d) null, (ki.b) null, (g) null, 31, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ j copy$default(j jVar, f fVar, c cVar, d dVar, ki.b bVar, g gVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                fVar = jVar.gdpr;
            }
            if ((i10 & 2) != 0) {
                cVar = jVar.ccpa;
            }
            c cVar2 = cVar;
            if ((i10 & 4) != 0) {
                dVar = jVar.coppa;
            }
            d dVar2 = dVar;
            if ((i10 & 8) != 0) {
                bVar = jVar.fpd;
            }
            ki.b bVar2 = bVar;
            if ((i10 & 16) != 0) {
                gVar = jVar.iab;
            }
            return jVar.copy(fVar, cVar2, dVar2, bVar2, gVar);
        }

        public static final void write$Self(j self, fl.d output, el.f serialDesc) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z14 = false;
            if (output.m(serialDesc, 0) || self.gdpr != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, f.a.INSTANCE, self.gdpr);
            }
            if (output.m(serialDesc, 1) || self.ccpa != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                output.k(serialDesc, 1, c.a.INSTANCE, self.ccpa);
            }
            if (output.m(serialDesc, 2) || self.coppa != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                output.k(serialDesc, 2, d.a.INSTANCE, self.coppa);
            }
            if (output.m(serialDesc, 3) || self.fpd != null) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z13) {
                output.k(serialDesc, 3, b.a.INSTANCE, self.fpd);
            }
            if (output.m(serialDesc, 4) || self.iab != null) {
                z14 = true;
            }
            if (z14) {
                output.k(serialDesc, 4, g.a.INSTANCE, self.iab);
            }
        }

        public final f component1() {
            return this.gdpr;
        }

        public final c component2() {
            return this.ccpa;
        }

        public final d component3() {
            return this.coppa;
        }

        public final ki.b component4() {
            return this.fpd;
        }

        public final g component5() {
            return this.iab;
        }

        public final j copy(f fVar, c cVar, d dVar, ki.b bVar, g gVar) {
            return new j(fVar, cVar, dVar, bVar, gVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            if (r.b(this.gdpr, jVar.gdpr) && r.b(this.ccpa, jVar.ccpa) && r.b(this.coppa, jVar.coppa) && r.b(this.fpd, jVar.fpd) && r.b(this.iab, jVar.iab)) {
                return true;
            }
            return false;
        }

        public final c getCcpa() {
            return this.ccpa;
        }

        public final d getCoppa() {
            return this.coppa;
        }

        public final ki.b getFpd() {
            return this.fpd;
        }

        public final f getGdpr() {
            return this.gdpr;
        }

        public final g getIab() {
            return this.iab;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4;
            f fVar = this.gdpr;
            int i10 = 0;
            if (fVar == null) {
                hashCode = 0;
            } else {
                hashCode = fVar.hashCode();
            }
            int i11 = hashCode * 31;
            c cVar = this.ccpa;
            if (cVar == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = cVar.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            d dVar = this.coppa;
            if (dVar == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = dVar.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            ki.b bVar = this.fpd;
            if (bVar == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = bVar.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            g gVar = this.iab;
            if (gVar != null) {
                i10 = gVar.hashCode();
            }
            return i14 + i10;
        }

        public final void setCcpa(c cVar) {
            this.ccpa = cVar;
        }

        public final void setCoppa(d dVar) {
            this.coppa = dVar;
        }

        public final void setFpd(ki.b bVar) {
            this.fpd = bVar;
        }

        public final void setGdpr(f fVar) {
            this.gdpr = fVar;
        }

        public final void setIab(g gVar) {
            this.iab = gVar;
        }

        public String toString() {
            return "User(gdpr=" + this.gdpr + ", ccpa=" + this.ccpa + ", coppa=" + this.coppa + ", fpd=" + this.fpd + ", iab=" + this.iab + ')';
        }

        public /* synthetic */ j(int i10, f fVar, c cVar, d dVar, ki.b bVar, g gVar, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.gdpr = null;
            } else {
                this.gdpr = fVar;
            }
            if ((i10 & 2) == 0) {
                this.ccpa = null;
            } else {
                this.ccpa = cVar;
            }
            if ((i10 & 4) == 0) {
                this.coppa = null;
            } else {
                this.coppa = dVar;
            }
            if ((i10 & 8) == 0) {
                this.fpd = null;
            } else {
                this.fpd = bVar;
            }
            if ((i10 & 16) == 0) {
                this.iab = null;
            } else {
                this.iab = gVar;
            }
        }

        public j(f fVar, c cVar, d dVar, ki.b bVar, g gVar) {
            this.gdpr = fVar;
            this.ccpa = cVar;
            this.coppa = dVar;
            this.fpd = bVar;
            this.iab = gVar;
        }

        public /* synthetic */ j(f fVar, c cVar, d dVar, ki.b bVar, g gVar, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : fVar, (i10 & 2) != 0 ? null : cVar, (i10 & 4) != 0 ? null : dVar, (i10 & 8) != 0 ? null : bVar, (i10 & 16) != 0 ? null : gVar);
        }
    }

    public /* synthetic */ e(int i10, com.vungle.ads.internal.model.f fVar, com.vungle.ads.internal.model.c cVar, j jVar, h hVar, i iVar, a2 a2Var) {
        if (1 != (i10 & 1)) {
            p1.a(i10, 1, a.INSTANCE.getDescriptor());
        }
        this.device = fVar;
        if ((i10 & 2) == 0) {
            this.app = null;
        } else {
            this.app = cVar;
        }
        if ((i10 & 4) == 0) {
            this.user = null;
        } else {
            this.user = jVar;
        }
        if ((i10 & 8) == 0) {
            this.ext = null;
        } else {
            this.ext = hVar;
        }
        if ((i10 & 16) == 0) {
            this.request = null;
        } else {
            this.request = iVar;
        }
    }

    public static /* synthetic */ e copy$default(e eVar, com.vungle.ads.internal.model.f fVar, com.vungle.ads.internal.model.c cVar, j jVar, h hVar, i iVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fVar = eVar.device;
        }
        if ((i10 & 2) != 0) {
            cVar = eVar.app;
        }
        com.vungle.ads.internal.model.c cVar2 = cVar;
        if ((i10 & 4) != 0) {
            jVar = eVar.user;
        }
        j jVar2 = jVar;
        if ((i10 & 8) != 0) {
            hVar = eVar.ext;
        }
        h hVar2 = hVar;
        if ((i10 & 16) != 0) {
            iVar = eVar.request;
        }
        return eVar.copy(fVar, cVar2, jVar2, hVar2, iVar);
    }

    public static final void write$Self(e self, fl.d output, el.f serialDesc) {
        boolean z10;
        boolean z11;
        boolean z12;
        r.g(self, "self");
        r.g(output, "output");
        r.g(serialDesc, "serialDesc");
        boolean z13 = false;
        output.z(serialDesc, 0, f.a.INSTANCE, self.device);
        if (output.m(serialDesc, 1) || self.app != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            output.k(serialDesc, 1, c.a.INSTANCE, self.app);
        }
        if (output.m(serialDesc, 2) || self.user != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            output.k(serialDesc, 2, j.a.INSTANCE, self.user);
        }
        if (output.m(serialDesc, 3) || self.ext != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            output.k(serialDesc, 3, h.a.INSTANCE, self.ext);
        }
        if (output.m(serialDesc, 4) || self.request != null) {
            z13 = true;
        }
        if (z13) {
            output.k(serialDesc, 4, i.a.INSTANCE, self.request);
        }
    }

    public final com.vungle.ads.internal.model.f component1() {
        return this.device;
    }

    public final com.vungle.ads.internal.model.c component2() {
        return this.app;
    }

    public final j component3() {
        return this.user;
    }

    public final h component4() {
        return this.ext;
    }

    public final i component5() {
        return this.request;
    }

    public final e copy(com.vungle.ads.internal.model.f device, com.vungle.ads.internal.model.c cVar, j jVar, h hVar, i iVar) {
        r.g(device, "device");
        return new e(device, cVar, jVar, hVar, iVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (r.b(this.device, eVar.device) && r.b(this.app, eVar.app) && r.b(this.user, eVar.user) && r.b(this.ext, eVar.ext) && r.b(this.request, eVar.request)) {
            return true;
        }
        return false;
    }

    public final com.vungle.ads.internal.model.c getApp() {
        return this.app;
    }

    public final com.vungle.ads.internal.model.f getDevice() {
        return this.device;
    }

    public final h getExt() {
        return this.ext;
    }

    public final i getRequest() {
        return this.request;
    }

    public final j getUser() {
        return this.user;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = this.device.hashCode() * 31;
        com.vungle.ads.internal.model.c cVar = this.app;
        int i10 = 0;
        if (cVar == null) {
            hashCode = 0;
        } else {
            hashCode = cVar.hashCode();
        }
        int i11 = (hashCode4 + hashCode) * 31;
        j jVar = this.user;
        if (jVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = jVar.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        h hVar = this.ext;
        if (hVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = hVar.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        i iVar = this.request;
        if (iVar != null) {
            i10 = iVar.hashCode();
        }
        return i13 + i10;
    }

    public final void setExt(h hVar) {
        this.ext = hVar;
    }

    public final void setRequest(i iVar) {
        this.request = iVar;
    }

    public String toString() {
        return "CommonRequestBody(device=" + this.device + ", app=" + this.app + ", user=" + this.user + ", ext=" + this.ext + ", request=" + this.request + ')';
    }

    /* compiled from: CommonRequestBody.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class b {
        public static final C0483b Companion = new C0483b(null);
        private final int height;
        private final int width;

        /* compiled from: CommonRequestBody.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<b> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.CommonRequestBody.AdSizeParam", aVar, 2);
                q1Var.l("w", false);
                q1Var.l("h", false);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                r0 r0Var = r0.f43954a;
                return new cl.c[]{r0Var, r0Var};
            }

            @Override // cl.b
            public b deserialize(fl.e decoder) {
                int i10;
                int i11;
                int i12;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                if (c10.n()) {
                    i10 = c10.y(descriptor2, 0);
                    i11 = c10.y(descriptor2, 1);
                    i12 = 3;
                } else {
                    boolean z10 = true;
                    i10 = 0;
                    int i13 = 0;
                    int i14 = 0;
                    while (z10) {
                        int E = c10.E(descriptor2);
                        if (E == -1) {
                            z10 = false;
                        } else if (E == 0) {
                            i10 = c10.y(descriptor2, 0);
                            i14 |= 1;
                        } else if (E != 1) {
                            throw new UnknownFieldException(E);
                        } else {
                            i13 = c10.y(descriptor2, 1);
                            i14 |= 2;
                        }
                    }
                    i11 = i13;
                    i12 = i14;
                }
                c10.b(descriptor2);
                return new b(i12, i10, i11, null);
            }

            @Override // cl.c, cl.i, cl.b
            public el.f getDescriptor() {
                return descriptor;
            }

            @Override // cl.i
            public void serialize(fl.f encoder, b value) {
                r.g(encoder, "encoder");
                r.g(value, "value");
                el.f descriptor2 = getDescriptor();
                fl.d c10 = encoder.c(descriptor2);
                b.write$Self(value, c10, descriptor2);
                c10.b(descriptor2);
            }

            @Override // gl.i0
            public cl.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }
        }

        /* compiled from: CommonRequestBody.kt */
        /* renamed from: com.vungle.ads.internal.model.e$b$b  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0483b {
            private C0483b() {
            }

            public /* synthetic */ C0483b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<b> serializer() {
                return a.INSTANCE;
            }
        }

        public b(int i10, int i11) {
            this.width = i10;
            this.height = i11;
        }

        public static /* synthetic */ b copy$default(b bVar, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = bVar.width;
            }
            if ((i12 & 2) != 0) {
                i11 = bVar.height;
            }
            return bVar.copy(i10, i11);
        }

        public static final void write$Self(b self, fl.d output, el.f serialDesc) {
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            output.i(serialDesc, 0, self.width);
            output.i(serialDesc, 1, self.height);
        }

        public final int component1() {
            return this.width;
        }

        public final int component2() {
            return this.height;
        }

        public final b copy(int i10, int i11) {
            return new b(i10, i11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.width == bVar.width && this.height == bVar.height) {
                return true;
            }
            return false;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }

        public int hashCode() {
            return (Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height);
        }

        public String toString() {
            return "AdSizeParam(width=" + this.width + ", height=" + this.height + ')';
        }

        public /* synthetic */ b(int i10, int i11, int i12, a2 a2Var) {
            if (3 != (i10 & 3)) {
                p1.a(i10, 3, a.INSTANCE.getDescriptor());
            }
            this.width = i11;
            this.height = i12;
        }

        public static /* synthetic */ void getHeight$annotations() {
        }

        public static /* synthetic */ void getWidth$annotations() {
        }
    }

    public e(com.vungle.ads.internal.model.f device, com.vungle.ads.internal.model.c cVar, j jVar, h hVar, i iVar) {
        r.g(device, "device");
        this.device = device;
        this.app = cVar;
        this.user = jVar;
        this.ext = hVar;
        this.request = iVar;
    }

    public /* synthetic */ e(com.vungle.ads.internal.model.f fVar, com.vungle.ads.internal.model.c cVar, j jVar, h hVar, i iVar, int i10, kotlin.jvm.internal.j jVar2) {
        this(fVar, (i10 & 2) != 0 ? null : cVar, (i10 & 4) != 0 ? null : jVar, (i10 & 8) != 0 ? null : hVar, (i10 & 16) != 0 ? null : iVar);
    }
}
