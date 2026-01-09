package com.vungle.ads.internal.network;

import com.ironsource.b9;
import com.vungle.ads.internal.network.HttpMethod;
import gl.a2;
import gl.f2;
import gl.i0;
import gl.p1;
import gl.q1;
import gl.r0;
import gl.v0;
import java.util.Map;
import kotlin.jvm.internal.r;
import kotlinx.serialization.UnknownFieldException;
/* compiled from: TpatSender.kt */
@cl.h
/* loaded from: classes5.dex */
public final class c {
    public static final b Companion = new b(null);
    private final String body;
    private final Map<String, String> headers;
    private final HttpMethod method;
    private int retryAttempt;
    private int retryCount;
    private String tpatKey;

    /* compiled from: TpatSender.kt */
    /* loaded from: classes5.dex */
    public static final class a implements i0<c> {
        public static final a INSTANCE;
        public static final /* synthetic */ el.f descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            q1 q1Var = new q1("com.vungle.ads.internal.network.FailedTpat", aVar, 6);
            q1Var.l("method", true);
            q1Var.l("headers", true);
            q1Var.l(b9.h.E0, true);
            q1Var.l("retryAttempt", true);
            q1Var.l("retryCount", false);
            q1Var.l("tpatKey", true);
            descriptor = q1Var;
        }

        private a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            f2 f2Var = f2.f43867a;
            r0 r0Var = r0.f43954a;
            return new cl.c[]{HttpMethod.a.INSTANCE, dl.a.s(new v0(f2Var, f2Var)), dl.a.s(f2Var), r0Var, r0Var, dl.a.s(f2Var)};
        }

        @Override // cl.b
        public c deserialize(fl.e decoder) {
            int i10;
            Object obj;
            Object obj2;
            Object obj3;
            int i11;
            int i12;
            Object obj4;
            r.g(decoder, "decoder");
            el.f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            int i13 = 5;
            if (c10.n()) {
                obj4 = c10.G(descriptor2, 0, HttpMethod.a.INSTANCE, null);
                f2 f2Var = f2.f43867a;
                obj = c10.D(descriptor2, 1, new v0(f2Var, f2Var), null);
                obj2 = c10.D(descriptor2, 2, f2Var, null);
                int y10 = c10.y(descriptor2, 3);
                int y11 = c10.y(descriptor2, 4);
                obj3 = c10.D(descriptor2, 5, f2Var, null);
                i12 = y10;
                i11 = y11;
                i10 = 63;
            } else {
                boolean z10 = true;
                int i14 = 0;
                int i15 = 0;
                Object obj5 = null;
                Object obj6 = null;
                Object obj7 = null;
                Object obj8 = null;
                int i16 = 0;
                while (z10) {
                    int E = c10.E(descriptor2);
                    switch (E) {
                        case -1:
                            z10 = false;
                            continue;
                        case 0:
                            obj5 = c10.G(descriptor2, 0, HttpMethod.a.INSTANCE, obj5);
                            i15 |= 1;
                            i13 = 5;
                            continue;
                        case 1:
                            f2 f2Var2 = f2.f43867a;
                            obj6 = c10.D(descriptor2, 1, new v0(f2Var2, f2Var2), obj6);
                            i15 |= 2;
                            i13 = 5;
                            break;
                        case 2:
                            obj7 = c10.D(descriptor2, 2, f2.f43867a, obj7);
                            i15 |= 4;
                            break;
                        case 3:
                            i14 = c10.y(descriptor2, 3);
                            i15 |= 8;
                            break;
                        case 4:
                            i16 = c10.y(descriptor2, 4);
                            i15 |= 16;
                            break;
                        case 5:
                            obj8 = c10.D(descriptor2, i13, f2.f43867a, obj8);
                            i15 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(E);
                    }
                }
                i10 = i15;
                obj = obj6;
                obj2 = obj7;
                obj3 = obj8;
                i11 = i16;
                i12 = i14;
                obj4 = obj5;
            }
            c10.b(descriptor2);
            return new c(i10, (HttpMethod) obj4, (Map) obj, (String) obj2, i12, i11, (String) obj3, (a2) null);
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

    /* compiled from: TpatSender.kt */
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

    public /* synthetic */ c(int i10, HttpMethod httpMethod, Map map, String str, int i11, int i12, String str2, a2 a2Var) {
        if (16 != (i10 & 16)) {
            p1.a(i10, 16, a.INSTANCE.getDescriptor());
        }
        this.method = (i10 & 1) == 0 ? HttpMethod.GET : httpMethod;
        if ((i10 & 2) == 0) {
            this.headers = null;
        } else {
            this.headers = map;
        }
        if ((i10 & 4) == 0) {
            this.body = null;
        } else {
            this.body = str;
        }
        if ((i10 & 8) == 0) {
            this.retryAttempt = 0;
        } else {
            this.retryAttempt = i11;
        }
        this.retryCount = i12;
        if ((i10 & 32) == 0) {
            this.tpatKey = null;
        } else {
            this.tpatKey = str2;
        }
    }

    public static /* synthetic */ c copy$default(c cVar, HttpMethod httpMethod, Map map, String str, int i10, int i11, String str2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            httpMethod = cVar.method;
        }
        Map<String, String> map2 = map;
        if ((i12 & 2) != 0) {
            map2 = cVar.headers;
        }
        Map map3 = map2;
        if ((i12 & 4) != 0) {
            str = cVar.body;
        }
        String str3 = str;
        if ((i12 & 8) != 0) {
            i10 = cVar.retryAttempt;
        }
        int i13 = i10;
        if ((i12 & 16) != 0) {
            i11 = cVar.retryCount;
        }
        int i14 = i11;
        if ((i12 & 32) != 0) {
            str2 = cVar.tpatKey;
        }
        return cVar.copy(httpMethod, map3, str3, i13, i14, str2);
    }

    public static final void write$Self(c self, fl.d output, el.f serialDesc) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        r.g(self, "self");
        r.g(output, "output");
        r.g(serialDesc, "serialDesc");
        boolean z14 = false;
        if (output.m(serialDesc, 0) || self.method != HttpMethod.GET) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            output.z(serialDesc, 0, HttpMethod.a.INSTANCE, self.method);
        }
        if (output.m(serialDesc, 1) || self.headers != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            f2 f2Var = f2.f43867a;
            output.k(serialDesc, 1, new v0(f2Var, f2Var), self.headers);
        }
        if (output.m(serialDesc, 2) || self.body != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            output.k(serialDesc, 2, f2.f43867a, self.body);
        }
        if (output.m(serialDesc, 3) || self.retryAttempt != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13) {
            output.i(serialDesc, 3, self.retryAttempt);
        }
        output.i(serialDesc, 4, self.retryCount);
        if (output.m(serialDesc, 5) || self.tpatKey != null) {
            z14 = true;
        }
        if (z14) {
            output.k(serialDesc, 5, f2.f43867a, self.tpatKey);
        }
    }

    public final HttpMethod component1() {
        return this.method;
    }

    public final Map<String, String> component2() {
        return this.headers;
    }

    public final String component3() {
        return this.body;
    }

    public final int component4() {
        return this.retryAttempt;
    }

    public final int component5() {
        return this.retryCount;
    }

    public final String component6() {
        return this.tpatKey;
    }

    public final c copy(HttpMethod method, Map<String, String> map, String str, int i10, int i11, String str2) {
        r.g(method, "method");
        return new c(method, map, str, i10, i11, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.method == cVar.method && r.b(this.headers, cVar.headers) && r.b(this.body, cVar.body) && this.retryAttempt == cVar.retryAttempt && this.retryCount == cVar.retryCount && r.b(this.tpatKey, cVar.tpatKey)) {
            return true;
        }
        return false;
    }

    public final String getBody() {
        return this.body;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final HttpMethod getMethod() {
        return this.method;
    }

    public final int getRetryAttempt() {
        return this.retryAttempt;
    }

    public final int getRetryCount() {
        return this.retryCount;
    }

    public final String getTpatKey() {
        return this.tpatKey;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = this.method.hashCode() * 31;
        Map<String, String> map = this.headers;
        int i10 = 0;
        if (map == null) {
            hashCode = 0;
        } else {
            hashCode = map.hashCode();
        }
        int i11 = (hashCode3 + hashCode) * 31;
        String str = this.body;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int hashCode4 = (((((i11 + hashCode2) * 31) + Integer.hashCode(this.retryAttempt)) * 31) + Integer.hashCode(this.retryCount)) * 31;
        String str2 = this.tpatKey;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode4 + i10;
    }

    public final void setRetryAttempt(int i10) {
        this.retryAttempt = i10;
    }

    public final void setRetryCount(int i10) {
        this.retryCount = i10;
    }

    public final void setTpatKey(String str) {
        this.tpatKey = str;
    }

    public String toString() {
        return "FailedTpat(method=" + this.method + ", headers=" + this.headers + ", body=" + this.body + ", retryAttempt=" + this.retryAttempt + ", retryCount=" + this.retryCount + ", tpatKey=" + this.tpatKey + ')';
    }

    public c(HttpMethod method, Map<String, String> map, String str, int i10, int i11, String str2) {
        r.g(method, "method");
        this.method = method;
        this.headers = map;
        this.body = str;
        this.retryAttempt = i10;
        this.retryCount = i11;
        this.tpatKey = str2;
    }

    public /* synthetic */ c(HttpMethod httpMethod, Map map, String str, int i10, int i11, String str2, int i12, kotlin.jvm.internal.j jVar) {
        this((i12 & 1) != 0 ? HttpMethod.GET : httpMethod, (i12 & 2) != 0 ? null : map, (i12 & 4) != 0 ? null : str, (i12 & 8) != 0 ? 0 : i10, i11, (i12 & 32) != 0 ? null : str2);
    }
}
