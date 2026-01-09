package com.vungle.ads.internal.signals;

import cl.h;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import com.vungle.ads.internal.model.l;
import com.vungle.ads.internal.signals.c;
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
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlinx.serialization.UnknownFieldException;
/* compiled from: SessionData.kt */
@h
/* loaded from: classes5.dex */
public final class a {
    public static final b Companion = new b(null);
    private final int sessionCount;
    private long sessionCreationTime;
    private int sessionDepthCounter;
    private long sessionDuration;
    private final String sessionId;
    private List<c> signaledAd;
    private List<l> unclosedAd;

    /* compiled from: SessionData.kt */
    /* renamed from: com.vungle.ads.internal.signals.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0489a implements i0<a> {
        public static final C0489a INSTANCE;
        public static final /* synthetic */ f descriptor;

        static {
            C0489a c0489a = new C0489a();
            INSTANCE = c0489a;
            q1 q1Var = new q1("com.vungle.ads.internal.signals.SessionData", c0489a, 7);
            q1Var.l(TelemetryEventStrings.Api.LOCAL_ACQUIRE_TOKEN_SILENT, false);
            q1Var.l("101", true);
            q1Var.l("100", true);
            q1Var.l(TelemetryEventStrings.Api.LOCAL_GET_ACCOUNTS, true);
            q1Var.l("102", true);
            q1Var.l("104", true);
            q1Var.l("105", true);
            descriptor = q1Var;
        }

        private C0489a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            r0 r0Var = r0.f43954a;
            b1 b1Var = b1.f43830a;
            return new cl.c[]{r0Var, f2.f43867a, b1Var, new gl.f(c.a.INSTANCE), b1Var, r0Var, new gl.f(l.a.INSTANCE)};
        }

        @Override // cl.b
        public a deserialize(e decoder) {
            Object obj;
            int i10;
            int i11;
            Object obj2;
            int i12;
            String str;
            long j10;
            long j11;
            r.g(decoder, "decoder");
            f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            int i13 = 2;
            if (c10.n()) {
                int y10 = c10.y(descriptor2, 0);
                String k10 = c10.k(descriptor2, 1);
                long H = c10.H(descriptor2, 2);
                obj2 = c10.G(descriptor2, 3, new gl.f(c.a.INSTANCE), null);
                long H2 = c10.H(descriptor2, 4);
                int y11 = c10.y(descriptor2, 5);
                obj = c10.G(descriptor2, 6, new gl.f(l.a.INSTANCE), null);
                i10 = y11;
                j11 = H2;
                i11 = 127;
                j10 = H;
                i12 = y10;
                str = k10;
            } else {
                long j12 = 0;
                boolean z10 = true;
                int i14 = 0;
                int i15 = 0;
                String str2 = null;
                Object obj3 = null;
                long j13 = 0;
                Object obj4 = null;
                int i16 = 0;
                while (z10) {
                    int E = c10.E(descriptor2);
                    switch (E) {
                        case -1:
                            z10 = false;
                            break;
                        case 0:
                            i15 |= 1;
                            i14 = c10.y(descriptor2, 0);
                            continue;
                        case 1:
                            str2 = c10.k(descriptor2, 1);
                            i15 |= 2;
                            continue;
                        case 2:
                            j13 = c10.H(descriptor2, i13);
                            i15 |= 4;
                            break;
                        case 3:
                            obj3 = c10.G(descriptor2, 3, new gl.f(c.a.INSTANCE), obj3);
                            i15 |= 8;
                            i13 = 2;
                            break;
                        case 4:
                            j12 = c10.H(descriptor2, 4);
                            i15 |= 16;
                            i13 = 2;
                            break;
                        case 5:
                            i16 = c10.y(descriptor2, 5);
                            i15 |= 32;
                            i13 = 2;
                            break;
                        case 6:
                            obj4 = c10.G(descriptor2, 6, new gl.f(l.a.INSTANCE), obj4);
                            i15 |= 64;
                            i13 = 2;
                            break;
                        default:
                            throw new UnknownFieldException(E);
                    }
                }
                obj = obj4;
                i10 = i16;
                i11 = i15;
                obj2 = obj3;
                long j14 = j12;
                i12 = i14;
                str = str2;
                j10 = j13;
                j11 = j14;
            }
            c10.b(descriptor2);
            return new a(i11, i12, str, j10, (List) obj2, j11, i10, (List) obj, null);
        }

        @Override // cl.c, cl.i, cl.b
        public f getDescriptor() {
            return descriptor;
        }

        @Override // cl.i
        public void serialize(fl.f encoder, a value) {
            r.g(encoder, "encoder");
            r.g(value, "value");
            f descriptor2 = getDescriptor();
            d c10 = encoder.c(descriptor2);
            a.write$Self(value, c10, descriptor2);
            c10.b(descriptor2);
        }

        @Override // gl.i0
        public cl.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    /* compiled from: SessionData.kt */
    /* loaded from: classes5.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(j jVar) {
            this();
        }

        public final cl.c<a> serializer() {
            return C0489a.INSTANCE;
        }
    }

    public a(int i10) {
        this.sessionCount = i10;
        String uuid = UUID.randomUUID().toString();
        r.f(uuid, "randomUUID().toString()");
        this.sessionId = uuid;
        this.sessionCreationTime = System.currentTimeMillis() / 1000;
        this.signaledAd = new ArrayList();
        this.unclosedAd = new ArrayList();
    }

    public static /* synthetic */ a copy$default(a aVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = aVar.sessionCount;
        }
        return aVar.copy(i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void write$Self(com.vungle.ads.internal.signals.a r9, fl.d r10, el.f r11) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.signals.a.write$Self(com.vungle.ads.internal.signals.a, fl.d, el.f):void");
    }

    public final int component1() {
        return this.sessionCount;
    }

    public final a copy(int i10) {
        return new a(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && this.sessionCount == ((a) obj).sessionCount) {
            return true;
        }
        return false;
    }

    public final int getSessionCount() {
        return this.sessionCount;
    }

    public final long getSessionCreationTime() {
        return this.sessionCreationTime;
    }

    public final int getSessionDepthCounter() {
        return this.sessionDepthCounter;
    }

    public final long getSessionDuration() {
        return this.sessionDuration;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final List<c> getSignaledAd() {
        return this.signaledAd;
    }

    public final List<l> getUnclosedAd() {
        return this.unclosedAd;
    }

    public int hashCode() {
        return Integer.hashCode(this.sessionCount);
    }

    public final void setSessionCreationTime(long j10) {
        this.sessionCreationTime = j10;
    }

    public final void setSessionDepthCounter(int i10) {
        this.sessionDepthCounter = i10;
    }

    public final void setSessionDuration(long j10) {
        this.sessionDuration = j10;
    }

    public final void setSignaledAd(List<c> list) {
        r.g(list, "<set-?>");
        this.signaledAd = list;
    }

    public final void setUnclosedAd(List<l> list) {
        r.g(list, "<set-?>");
        this.unclosedAd = list;
    }

    public String toString() {
        return "SessionData(sessionCount=" + this.sessionCount + ')';
    }

    public /* synthetic */ a(int i10, int i11, String str, long j10, List list, long j11, int i12, List list2, a2 a2Var) {
        if (1 != (i10 & 1)) {
            p1.a(i10, 1, C0489a.INSTANCE.getDescriptor());
        }
        this.sessionCount = i11;
        if ((i10 & 2) == 0) {
            String uuid = UUID.randomUUID().toString();
            r.f(uuid, "randomUUID().toString()");
            this.sessionId = uuid;
        } else {
            this.sessionId = str;
        }
        if ((i10 & 4) == 0) {
            this.sessionCreationTime = System.currentTimeMillis() / 1000;
        } else {
            this.sessionCreationTime = j10;
        }
        if ((i10 & 8) == 0) {
            this.signaledAd = new ArrayList();
        } else {
            this.signaledAd = list;
        }
        if ((i10 & 16) == 0) {
            this.sessionDuration = 0L;
        } else {
            this.sessionDuration = j11;
        }
        if ((i10 & 32) == 0) {
            this.sessionDepthCounter = 0;
        } else {
            this.sessionDepthCounter = i12;
        }
        if ((i10 & 64) == 0) {
            this.unclosedAd = new ArrayList();
        } else {
            this.unclosedAd = list2;
        }
    }

    public static /* synthetic */ void getSessionCount$annotations() {
    }

    public static /* synthetic */ void getSessionCreationTime$annotations() {
    }

    public static /* synthetic */ void getSessionDepthCounter$annotations() {
    }

    public static /* synthetic */ void getSessionDuration$annotations() {
    }

    public static /* synthetic */ void getSessionId$annotations() {
    }

    public static /* synthetic */ void getSignaledAd$annotations() {
    }

    public static /* synthetic */ void getUnclosedAd$annotations() {
    }
}
