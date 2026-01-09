package com.vungle.ads.internal.signals;

import cl.h;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import el.f;
import fl.d;
import fl.e;
import gl.a2;
import gl.b1;
import gl.f2;
import gl.i0;
import gl.p1;
import gl.q1;
import gl.r0;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlinx.serialization.UnknownFieldException;
/* compiled from: SignaledAd.kt */
@h
/* loaded from: classes5.dex */
public final class c {
    public static final b Companion = new b(null);
    private long adAvailabilityCallbackTime;
    private String eventId;
    private final Long lastAdLoadTime;
    private final long loadAdTime;
    private long playAdTime;
    private int screenOrientation;
    private String templateSignals;
    private long timeBetweenAdAvailabilityAndPlayAd;
    private final long timeSinceLastAdLoad;

    /* compiled from: SignaledAd.kt */
    /* loaded from: classes5.dex */
    public static final class a implements i0<c> {
        public static final a INSTANCE;
        public static final /* synthetic */ f descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            q1 q1Var = new q1("com.vungle.ads.internal.signals.SignaledAd", aVar, 5);
            q1Var.l("500", true);
            q1Var.l(TelemetryEventStrings.Api.LOCAL_DEVICE_CODE_FLOW_POLLING, false);
            q1Var.l(TelemetryEventStrings.Api.LOCAL_REMOVE_ACCOUNT, true);
            q1Var.l("110", true);
            q1Var.l(TelemetryEventStrings.Api.LOCAL_DEVICE_CODE_FLOW_ACQUIRE_URL_AND_CODE, true);
            descriptor = q1Var;
        }

        private a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            f2 f2Var = f2.f43867a;
            b1 b1Var = b1.f43830a;
            return new cl.c[]{dl.a.s(f2Var), b1Var, dl.a.s(f2Var), b1Var, r0.f43954a};
        }

        @Override // cl.b
        public c deserialize(e decoder) {
            long j10;
            int i10;
            Object obj;
            long j11;
            int i11;
            Object obj2;
            r.g(decoder, "decoder");
            f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            int i12 = 3;
            if (c10.n()) {
                f2 f2Var = f2.f43867a;
                Object D = c10.D(descriptor2, 0, f2Var, null);
                long H = c10.H(descriptor2, 1);
                obj2 = c10.D(descriptor2, 2, f2Var, null);
                long H2 = c10.H(descriptor2, 3);
                i10 = 31;
                i11 = c10.y(descriptor2, 4);
                obj = D;
                j11 = H;
                j10 = H2;
            } else {
                j10 = 0;
                boolean z10 = true;
                int i13 = 0;
                Object obj3 = null;
                Object obj4 = null;
                long j12 = 0;
                int i14 = 0;
                while (z10) {
                    int E = c10.E(descriptor2);
                    if (E == -1) {
                        z10 = false;
                    } else if (E == 0) {
                        obj3 = c10.D(descriptor2, 0, f2.f43867a, obj3);
                        i14 |= 1;
                    } else if (E == 1) {
                        j12 = c10.H(descriptor2, 1);
                        i14 |= 2;
                    } else if (E == 2) {
                        obj4 = c10.D(descriptor2, 2, f2.f43867a, obj4);
                        i14 |= 4;
                    } else if (E == i12) {
                        j10 = c10.H(descriptor2, i12);
                        i14 |= 8;
                    } else if (E != 4) {
                        throw new UnknownFieldException(E);
                    } else {
                        i13 = c10.y(descriptor2, 4);
                        i14 |= 16;
                    }
                    i12 = 3;
                }
                i10 = i14;
                obj = obj3;
                j11 = j12;
                i11 = i13;
                obj2 = obj4;
            }
            c10.b(descriptor2);
            return new c(i10, (String) obj, j11, (String) obj2, j10, i11, null);
        }

        @Override // cl.c, cl.i, cl.b
        public f getDescriptor() {
            return descriptor;
        }

        @Override // cl.i
        public void serialize(fl.f encoder, c value) {
            r.g(encoder, "encoder");
            r.g(value, "value");
            f descriptor2 = getDescriptor();
            d c10 = encoder.c(descriptor2);
            c.write$Self(value, c10, descriptor2);
            c10.b(descriptor2);
        }

        @Override // gl.i0
        public cl.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    /* compiled from: SignaledAd.kt */
    /* loaded from: classes5.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(j jVar) {
            this();
        }

        public final cl.c<c> serializer() {
            return a.INSTANCE;
        }
    }

    public c() {
        this(null, 0L, 3, null);
    }

    public static /* synthetic */ c copy$default(c cVar, Long l10, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = cVar.lastAdLoadTime;
        }
        if ((i10 & 2) != 0) {
            j10 = cVar.loadAdTime;
        }
        return cVar.copy(l10, j10);
    }

    private final long getTimeDifference(Long l10, long j10) {
        if (l10 == null) {
            return -1L;
        }
        long longValue = j10 - l10.longValue();
        if (longValue < 0) {
            return -1L;
        }
        return longValue;
    }

    public static final void write$Self(c self, d output, f serialDesc) {
        boolean z10;
        boolean z11;
        boolean z12;
        r.g(self, "self");
        r.g(output, "output");
        r.g(serialDesc, "serialDesc");
        boolean z13 = false;
        if (output.m(serialDesc, 0) || self.templateSignals != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            output.k(serialDesc, 0, f2.f43867a, self.templateSignals);
        }
        output.F(serialDesc, 1, self.timeSinceLastAdLoad);
        if (output.m(serialDesc, 2) || self.eventId != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            output.k(serialDesc, 2, f2.f43867a, self.eventId);
        }
        if (output.m(serialDesc, 3) || self.timeBetweenAdAvailabilityAndPlayAd != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            output.F(serialDesc, 3, self.timeBetweenAdAvailabilityAndPlayAd);
        }
        if (output.m(serialDesc, 4) || self.screenOrientation != 0) {
            z13 = true;
        }
        if (z13) {
            output.i(serialDesc, 4, self.screenOrientation);
        }
    }

    public final void calculateTimeBetweenAdAvailabilityAndPlayAd() {
        this.timeBetweenAdAvailabilityAndPlayAd = getTimeDifference(Long.valueOf(this.adAvailabilityCallbackTime), this.playAdTime);
    }

    public final Long component1() {
        return this.lastAdLoadTime;
    }

    public final long component2() {
        return this.loadAdTime;
    }

    public final c copy(Long l10, long j10) {
        return new c(l10, j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (r.b(this.lastAdLoadTime, cVar.lastAdLoadTime) && this.loadAdTime == cVar.loadAdTime) {
            return true;
        }
        return false;
    }

    public final long getAdAvailabilityCallbackTime() {
        return this.adAvailabilityCallbackTime;
    }

    public final String getEventId() {
        return this.eventId;
    }

    public final Long getLastAdLoadTime() {
        return this.lastAdLoadTime;
    }

    public final long getLoadAdTime() {
        return this.loadAdTime;
    }

    public final long getPlayAdTime() {
        return this.playAdTime;
    }

    public final int getScreenOrientation() {
        return this.screenOrientation;
    }

    public final String getTemplateSignals() {
        return this.templateSignals;
    }

    public final long getTimeBetweenAdAvailabilityAndPlayAd() {
        return this.timeBetweenAdAvailabilityAndPlayAd;
    }

    public final long getTimeSinceLastAdLoad() {
        return this.timeSinceLastAdLoad;
    }

    public int hashCode() {
        int hashCode;
        Long l10 = this.lastAdLoadTime;
        if (l10 == null) {
            hashCode = 0;
        } else {
            hashCode = l10.hashCode();
        }
        return (hashCode * 31) + Long.hashCode(this.loadAdTime);
    }

    public final void setAdAvailabilityCallbackTime(long j10) {
        this.adAvailabilityCallbackTime = j10;
    }

    public final void setEventId(String str) {
        this.eventId = str;
    }

    public final void setPlayAdTime(long j10) {
        this.playAdTime = j10;
    }

    public final void setScreenOrientation(int i10) {
        this.screenOrientation = i10;
    }

    public final void setTemplateSignals(String str) {
        this.templateSignals = str;
    }

    public final void setTimeBetweenAdAvailabilityAndPlayAd(long j10) {
        this.timeBetweenAdAvailabilityAndPlayAd = j10;
    }

    public String toString() {
        return "SignaledAd(lastAdLoadTime=" + this.lastAdLoadTime + ", loadAdTime=" + this.loadAdTime + ')';
    }

    public /* synthetic */ c(int i10, String str, long j10, String str2, long j11, int i11, a2 a2Var) {
        if (2 != (i10 & 2)) {
            p1.a(i10, 2, a.INSTANCE.getDescriptor());
        }
        this.lastAdLoadTime = 0L;
        this.loadAdTime = 0L;
        if ((i10 & 1) == 0) {
            this.templateSignals = null;
        } else {
            this.templateSignals = str;
        }
        this.timeSinceLastAdLoad = j10;
        if ((i10 & 4) == 0) {
            this.eventId = null;
        } else {
            this.eventId = str2;
        }
        if ((i10 & 8) == 0) {
            this.timeBetweenAdAvailabilityAndPlayAd = 0L;
        } else {
            this.timeBetweenAdAvailabilityAndPlayAd = j11;
        }
        if ((i10 & 16) == 0) {
            this.screenOrientation = 0;
        } else {
            this.screenOrientation = i11;
        }
        this.adAvailabilityCallbackTime = 0L;
        this.playAdTime = 0L;
        this.timeSinceLastAdLoad = getTimeDifference(0L, 0L);
    }

    public c(Long l10, long j10) {
        this.lastAdLoadTime = l10;
        this.loadAdTime = j10;
        this.timeSinceLastAdLoad = getTimeDifference(l10, j10);
    }

    public /* synthetic */ c(Long l10, long j10, int i10, j jVar) {
        this((i10 & 1) != 0 ? 0L : l10, (i10 & 2) != 0 ? 0L : j10);
    }

    public static /* synthetic */ void getAdAvailabilityCallbackTime$annotations() {
    }

    public static /* synthetic */ void getEventId$annotations() {
    }

    public static /* synthetic */ void getLastAdLoadTime$annotations() {
    }

    public static /* synthetic */ void getLoadAdTime$annotations() {
    }

    public static /* synthetic */ void getPlayAdTime$annotations() {
    }

    public static /* synthetic */ void getScreenOrientation$annotations() {
    }

    public static /* synthetic */ void getTemplateSignals$annotations() {
    }

    public static /* synthetic */ void getTimeBetweenAdAvailabilityAndPlayAd$annotations() {
    }

    public static /* synthetic */ void getTimeSinceLastAdLoad$annotations() {
    }
}
