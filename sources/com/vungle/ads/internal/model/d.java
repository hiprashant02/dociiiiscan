package com.vungle.ads.internal.model;

import android.util.Base64;
import com.vungle.ads.internal.model.a;
import gl.a2;
import gl.f2;
import gl.i0;
import gl.p1;
import gl.q1;
import gl.r0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.zip.GZIPInputStream;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.json.o;
import xj.e0;
/* compiled from: BidPayload.kt */
@cl.h
/* loaded from: classes5.dex */
public final class d {
    public static final c Companion = new c(null);

    /* renamed from: ad  reason: collision with root package name */
    private final com.vungle.ads.internal.model.a f41044ad;
    private final String adunit;
    private final List<String> impression;
    private final kotlinx.serialization.json.a json;
    private final Integer version;

    /* compiled from: BidPayload.kt */
    /* loaded from: classes5.dex */
    public static final class a implements i0<d> {
        public static final a INSTANCE;
        public static final /* synthetic */ el.f descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            q1 q1Var = new q1("com.vungle.ads.internal.model.BidPayload", aVar, 4);
            q1Var.l("version", true);
            q1Var.l("adunit", true);
            q1Var.l("impression", true);
            q1Var.l("ad", true);
            descriptor = q1Var;
        }

        private a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            f2 f2Var = f2.f43867a;
            return new cl.c[]{dl.a.s(r0.f43954a), dl.a.s(f2Var), dl.a.s(new gl.f(f2Var)), dl.a.s(a.C0472a.INSTANCE)};
        }

        @Override // cl.b
        public d deserialize(fl.e decoder) {
            Object obj;
            Object obj2;
            Object obj3;
            int i10;
            Object obj4;
            r.g(decoder, "decoder");
            el.f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            Object obj5 = null;
            if (c10.n()) {
                obj4 = c10.D(descriptor2, 0, r0.f43954a, null);
                f2 f2Var = f2.f43867a;
                obj = c10.D(descriptor2, 1, f2Var, null);
                obj2 = c10.D(descriptor2, 2, new gl.f(f2Var), null);
                obj3 = c10.D(descriptor2, 3, a.C0472a.INSTANCE, null);
                i10 = 15;
            } else {
                boolean z10 = true;
                int i11 = 0;
                Object obj6 = null;
                Object obj7 = null;
                Object obj8 = null;
                while (z10) {
                    int E = c10.E(descriptor2);
                    if (E == -1) {
                        z10 = false;
                    } else if (E == 0) {
                        obj5 = c10.D(descriptor2, 0, r0.f43954a, obj5);
                        i11 |= 1;
                    } else if (E == 1) {
                        obj6 = c10.D(descriptor2, 1, f2.f43867a, obj6);
                        i11 |= 2;
                    } else if (E == 2) {
                        obj7 = c10.D(descriptor2, 2, new gl.f(f2.f43867a), obj7);
                        i11 |= 4;
                    } else if (E != 3) {
                        throw new UnknownFieldException(E);
                    } else {
                        obj8 = c10.D(descriptor2, 3, a.C0472a.INSTANCE, obj8);
                        i11 |= 8;
                    }
                }
                obj = obj6;
                obj2 = obj7;
                obj3 = obj8;
                Object obj9 = obj5;
                i10 = i11;
                obj4 = obj9;
            }
            c10.b(descriptor2);
            return new d(i10, (Integer) obj4, (String) obj, (List) obj2, (com.vungle.ads.internal.model.a) obj3, null);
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BidPayload.kt */
    /* loaded from: classes5.dex */
    public static final class b extends s implements jk.l<kotlinx.serialization.json.d, e0> {
        public static final b INSTANCE = new b();

        b() {
            super(1);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(kotlinx.serialization.json.d dVar) {
            invoke2(dVar);
            return e0.f54843a;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(kotlinx.serialization.json.d Json) {
            r.g(Json, "$this$Json");
            Json.f(true);
            Json.d(true);
            Json.e(false);
        }
    }

    /* compiled from: BidPayload.kt */
    /* loaded from: classes5.dex */
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final cl.c<d> serializer() {
            return a.INSTANCE;
        }
    }

    /* compiled from: BidPayload.kt */
    /* renamed from: com.vungle.ads.internal.model.d$d  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    static final class C0482d extends s implements jk.l<kotlinx.serialization.json.d, e0> {
        public static final C0482d INSTANCE = new C0482d();

        C0482d() {
            super(1);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(kotlinx.serialization.json.d dVar) {
            invoke2(dVar);
            return e0.f54843a;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(kotlinx.serialization.json.d Json) {
            r.g(Json, "$this$Json");
            Json.f(true);
            Json.d(true);
            Json.e(false);
        }
    }

    public d() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ d copy$default(d dVar, Integer num, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = dVar.version;
        }
        if ((i10 & 2) != 0) {
            str = dVar.adunit;
        }
        if ((i10 & 4) != 0) {
            list = dVar.impression;
        }
        return dVar.copy(num, str, list);
    }

    private final String gzipDecode(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream, 1024);
            byte[] bArr2 = new byte[1024];
            while (true) {
                int read = gZIPInputStream.read(bArr2);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr2, 0, read);
                } else {
                    e0 e0Var = e0.f54843a;
                    hk.b.a(gZIPInputStream, null);
                    hk.b.a(byteArrayInputStream, null);
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString();
                    r.f(byteArrayOutputStream2, "result.toString()");
                    return byteArrayOutputStream2;
                }
            }
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
        if (kotlin.jvm.internal.r.b(r3, r5) == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void write$Self(com.vungle.ads.internal.model.d r8, fl.d r9, el.f r10) {
        /*
            java.lang.String r0 = "self"
            kotlin.jvm.internal.r.g(r8, r0)
            java.lang.String r0 = "output"
            kotlin.jvm.internal.r.g(r9, r0)
            java.lang.String r0 = "serialDesc"
            kotlin.jvm.internal.r.g(r10, r0)
            r0 = 0
            boolean r1 = r9.m(r10, r0)
            r2 = 1
            if (r1 == 0) goto L19
        L17:
            r1 = r2
            goto L1f
        L19:
            java.lang.Integer r1 = r8.version
            if (r1 == 0) goto L1e
            goto L17
        L1e:
            r1 = r0
        L1f:
            if (r1 == 0) goto L28
            gl.r0 r1 = gl.r0.f43954a
            java.lang.Integer r3 = r8.version
            r9.k(r10, r0, r1, r3)
        L28:
            boolean r1 = r9.m(r10, r2)
            if (r1 == 0) goto L30
        L2e:
            r1 = r2
            goto L36
        L30:
            java.lang.String r1 = r8.adunit
            if (r1 == 0) goto L35
            goto L2e
        L35:
            r1 = r0
        L36:
            if (r1 == 0) goto L3f
            gl.f2 r1 = gl.f2.f43867a
            java.lang.String r3 = r8.adunit
            r9.k(r10, r2, r1, r3)
        L3f:
            r1 = 2
            boolean r3 = r9.m(r10, r1)
            if (r3 == 0) goto L48
        L46:
            r3 = r2
            goto L4e
        L48:
            java.util.List<java.lang.String> r3 = r8.impression
            if (r3 == 0) goto L4d
            goto L46
        L4d:
            r3 = r0
        L4e:
            if (r3 == 0) goto L5c
            gl.f r3 = new gl.f
            gl.f2 r4 = gl.f2.f43867a
            r3.<init>(r4)
            java.util.List<java.lang.String> r4 = r8.impression
            r9.k(r10, r1, r3, r4)
        L5c:
            r1 = 3
            boolean r3 = r9.m(r10, r1)
            if (r3 == 0) goto L65
        L63:
            r0 = r2
            goto L95
        L65:
            com.vungle.ads.internal.model.a r3 = r8.f41044ad
            java.lang.String r4 = r8.adunit
            r5 = 0
            if (r4 == 0) goto L8e
            java.lang.String r4 = r8.getDecodedAdsResponse()
            if (r4 == 0) goto L8e
            kotlinx.serialization.json.a r5 = r8.json
            il.c r6 = r5.a()
            java.lang.Class<com.vungle.ads.internal.model.a> r7 = com.vungle.ads.internal.model.a.class
            pk.k r7 = kotlin.jvm.internal.g0.j(r7)
            cl.c r6 = cl.k.b(r6, r7)
            java.lang.String r7 = "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>"
            kotlin.jvm.internal.r.e(r6, r7)
            java.lang.Object r4 = r5.b(r6, r4)
            com.vungle.ads.internal.model.a r4 = (com.vungle.ads.internal.model.a) r4
            r5 = r4
        L8e:
            boolean r3 = kotlin.jvm.internal.r.b(r3, r5)
            if (r3 != 0) goto L95
            goto L63
        L95:
            if (r0 == 0) goto L9e
            com.vungle.ads.internal.model.a$a r0 = com.vungle.ads.internal.model.a.C0472a.INSTANCE
            com.vungle.ads.internal.model.a r8 = r8.f41044ad
            r9.k(r10, r1, r0, r8)
        L9e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.model.d.write$Self(com.vungle.ads.internal.model.d, fl.d, el.f):void");
    }

    public final Integer component1() {
        return this.version;
    }

    public final String component2() {
        return this.adunit;
    }

    public final List<String> component3() {
        return this.impression;
    }

    public final d copy(Integer num, String str, List<String> list) {
        return new d(num, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (r.b(this.version, dVar.version) && r.b(this.adunit, dVar.adunit) && r.b(this.impression, dVar.impression)) {
            return true;
        }
        return false;
    }

    public final com.vungle.ads.internal.model.a getAdPayload() {
        return this.f41044ad;
    }

    public final String getAdunit() {
        return this.adunit;
    }

    public final String getCreativeId() {
        com.vungle.ads.internal.model.a aVar = this.f41044ad;
        if (aVar != null) {
            return aVar.getCreativeId();
        }
        return null;
    }

    public final String getDecodedAdsResponse() {
        byte[] decode = Base64.decode(this.adunit, 0);
        if (decode != null) {
            return gzipDecode(decode);
        }
        return null;
    }

    public final String getEventId() {
        com.vungle.ads.internal.model.a aVar = this.f41044ad;
        if (aVar != null) {
            return aVar.eventId();
        }
        return null;
    }

    public final List<String> getImpression() {
        return this.impression;
    }

    public final String getPlacementId() {
        com.vungle.ads.internal.model.a aVar = this.f41044ad;
        if (aVar != null) {
            return aVar.placementId();
        }
        return null;
    }

    public final Integer getVersion() {
        return this.version;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        Integer num = this.version;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.adunit;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<String> list = this.impression;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i12 + i10;
    }

    public String toString() {
        return "BidPayload(version=" + this.version + ", adunit=" + this.adunit + ", impression=" + this.impression + ')';
    }

    public /* synthetic */ d(int i10, Integer num, String str, List list, com.vungle.ads.internal.model.a aVar, a2 a2Var) {
        String decodedAdsResponse;
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.INSTANCE.getDescriptor());
        }
        com.vungle.ads.internal.model.a aVar2 = null;
        if ((i10 & 1) == 0) {
            this.version = null;
        } else {
            this.version = num;
        }
        if ((i10 & 2) == 0) {
            this.adunit = null;
        } else {
            this.adunit = str;
        }
        if ((i10 & 4) == 0) {
            this.impression = null;
        } else {
            this.impression = list;
        }
        kotlinx.serialization.json.a b10 = o.b(null, b.INSTANCE, 1, null);
        this.json = b10;
        if ((i10 & 8) != 0) {
            this.f41044ad = aVar;
            return;
        }
        if (this.adunit != null && (decodedAdsResponse = getDecodedAdsResponse()) != null) {
            cl.c<Object> b11 = cl.k.b(b10.a(), g0.j(com.vungle.ads.internal.model.a.class));
            r.e(b11, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            aVar2 = (com.vungle.ads.internal.model.a) b10.b(b11, decodedAdsResponse);
        }
        this.f41044ad = aVar2;
    }

    public d(Integer num, String str, List<String> list) {
        String decodedAdsResponse;
        this.version = num;
        this.adunit = str;
        this.impression = list;
        com.vungle.ads.internal.model.a aVar = null;
        kotlinx.serialization.json.a b10 = o.b(null, C0482d.INSTANCE, 1, null);
        this.json = b10;
        if (str != null && (decodedAdsResponse = getDecodedAdsResponse()) != null) {
            cl.c<Object> b11 = cl.k.b(b10.a(), g0.j(com.vungle.ads.internal.model.a.class));
            r.e(b11, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            aVar = (com.vungle.ads.internal.model.a) b10.b(b11, decodedAdsResponse);
        }
        this.f41044ad = aVar;
    }

    public /* synthetic */ d(Integer num, String str, List list, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : list);
    }

    private static /* synthetic */ void getJson$annotations() {
    }
}
