package com.vungle.ads.internal.model;

import gl.a2;
import gl.f2;
import gl.i0;
import gl.p1;
import gl.q1;
import kotlin.jvm.internal.r;
import kotlinx.serialization.UnknownFieldException;
/* compiled from: ConfigPayload.kt */
@cl.h
/* loaded from: classes5.dex */
public final class i {
    public static final b Companion = new b(null);
    private final boolean headerBidding;
    private final String referenceId;
    private final String type;
    private Long wakeupTime;

    /* compiled from: ConfigPayload.kt */
    /* loaded from: classes5.dex */
    public static final class a implements i0<i> {
        public static final a INSTANCE;
        public static final /* synthetic */ el.f descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            q1 q1Var = new q1("com.vungle.ads.internal.model.Placement", aVar, 3);
            q1Var.l("placement_ref_id", false);
            q1Var.l("is_hb", true);
            q1Var.l("type", true);
            descriptor = q1Var;
        }

        private a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            f2 f2Var = f2.f43867a;
            return new cl.c[]{f2Var, gl.i.f43886a, dl.a.s(f2Var)};
        }

        @Override // cl.b
        public i deserialize(fl.e decoder) {
            boolean z10;
            int i10;
            String str;
            Object obj;
            r.g(decoder, "decoder");
            el.f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            if (c10.n()) {
                String k10 = c10.k(descriptor2, 0);
                boolean m10 = c10.m(descriptor2, 1);
                obj = c10.D(descriptor2, 2, f2.f43867a, null);
                str = k10;
                z10 = m10;
                i10 = 7;
            } else {
                boolean z11 = true;
                boolean z12 = false;
                String str2 = null;
                Object obj2 = null;
                int i11 = 0;
                while (z11) {
                    int E = c10.E(descriptor2);
                    if (E == -1) {
                        z11 = false;
                    } else if (E == 0) {
                        str2 = c10.k(descriptor2, 0);
                        i11 |= 1;
                    } else if (E == 1) {
                        z12 = c10.m(descriptor2, 1);
                        i11 |= 2;
                    } else if (E != 2) {
                        throw new UnknownFieldException(E);
                    } else {
                        obj2 = c10.D(descriptor2, 2, f2.f43867a, obj2);
                        i11 |= 4;
                    }
                }
                z10 = z12;
                i10 = i11;
                str = str2;
                obj = obj2;
            }
            c10.b(descriptor2);
            return new i(i10, str, z10, (String) obj, (a2) null);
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

    /* compiled from: ConfigPayload.kt */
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

    public /* synthetic */ i(int i10, String str, boolean z10, String str2, a2 a2Var) {
        if (1 != (i10 & 1)) {
            p1.a(i10, 1, a.INSTANCE.getDescriptor());
        }
        this.referenceId = str;
        if ((i10 & 2) == 0) {
            this.headerBidding = false;
        } else {
            this.headerBidding = z10;
        }
        if ((i10 & 4) == 0) {
            this.type = null;
        } else {
            this.type = str2;
        }
        this.wakeupTime = null;
    }

    public static /* synthetic */ i copy$default(i iVar, String str, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iVar.referenceId;
        }
        if ((i10 & 2) != 0) {
            z10 = iVar.headerBidding;
        }
        if ((i10 & 4) != 0) {
            str2 = iVar.type;
        }
        return iVar.copy(str, z10, str2);
    }

    public static final void write$Self(i self, fl.d output, el.f serialDesc) {
        boolean z10;
        r.g(self, "self");
        r.g(output, "output");
        r.g(serialDesc, "serialDesc");
        boolean z11 = false;
        output.l(serialDesc, 0, self.referenceId);
        if (output.m(serialDesc, 1) || self.headerBidding) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            output.f(serialDesc, 1, self.headerBidding);
        }
        if (output.m(serialDesc, 2) || self.type != null) {
            z11 = true;
        }
        if (z11) {
            output.k(serialDesc, 2, f2.f43867a, self.type);
        }
    }

    public final String component1() {
        return this.referenceId;
    }

    public final boolean component2() {
        return this.headerBidding;
    }

    public final String component3() {
        return this.type;
    }

    public final i copy(String referenceId, boolean z10, String str) {
        r.g(referenceId, "referenceId");
        return new i(referenceId, z10, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (r.b(this.referenceId, iVar.referenceId) && this.headerBidding == iVar.headerBidding && r.b(this.type, iVar.type)) {
            return true;
        }
        return false;
    }

    public final boolean getHeaderBidding() {
        return this.headerBidding;
    }

    public final String getReferenceId() {
        return this.referenceId;
    }

    public final String getType() {
        return this.type;
    }

    public final Long getWakeupTime() {
        return this.wakeupTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode;
        int hashCode2 = this.referenceId.hashCode() * 31;
        boolean z10 = this.headerBidding;
        int i10 = z10;
        if (z10 != 0) {
            i10 = 1;
        }
        int i11 = (hashCode2 + i10) * 31;
        String str = this.type;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return i11 + hashCode;
    }

    public final boolean isAppOpen() {
        return r.b(this.type, com.vungle.ads.internal.e.PLACEMENT_TYPE_APP_OPEN);
    }

    public final boolean isBanner() {
        return r.b(this.type, "banner");
    }

    public final boolean isInline() {
        return r.b(this.type, "in_line");
    }

    public final boolean isInterstitial() {
        return r.b(this.type, "interstitial");
    }

    public final boolean isMREC() {
        return r.b(this.type, "mrec");
    }

    public final boolean isNative() {
        return r.b(this.type, "native");
    }

    public final boolean isRewardedVideo() {
        return r.b(this.type, "rewarded");
    }

    public final void setWakeupTime(Long l10) {
        this.wakeupTime = l10;
    }

    public final void snooze(long j10) {
        this.wakeupTime = Long.valueOf(System.currentTimeMillis() + (j10 * 1000));
    }

    public String toString() {
        return "Placement(referenceId=" + this.referenceId + ", headerBidding=" + this.headerBidding + ", type=" + this.type + ')';
    }

    public i(String referenceId, boolean z10, String str) {
        r.g(referenceId, "referenceId");
        this.referenceId = referenceId;
        this.headerBidding = z10;
        this.type = str;
    }

    public /* synthetic */ i(String str, boolean z10, String str2, int i10, kotlin.jvm.internal.j jVar) {
        this(str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ void getHeaderBidding$annotations() {
    }

    public static /* synthetic */ void getReferenceId$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static /* synthetic */ void getWakeupTime$annotations() {
    }
}
