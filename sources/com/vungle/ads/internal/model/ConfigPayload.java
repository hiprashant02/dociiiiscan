package com.vungle.ads.internal.model;

import com.box.androidsdk.content.models.BoxUser;
import com.facebook.spectrum.image.ImageSize;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.inmobi.sdk.InMobiSdk;
import com.ironsource.tp;
import com.vungle.ads.internal.model.i;
import gl.a2;
import gl.b1;
import gl.f2;
import gl.i0;
import gl.p1;
import gl.q1;
import gl.r0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.r;
import kotlinx.serialization.UnknownFieldException;
import okhttp3.internal.http2.Http2;
import yj.l0;
/* compiled from: ConfigPayload.kt */
@cl.h
/* loaded from: classes5.dex */
public final class ConfigPayload {
    public static final d Companion = new d(null);
    private b autoRedirect;
    private final c cleverCache;
    private final String configExtension;
    private Long configLastValidatedTimestamp;
    private final e configSettings;
    private final Boolean disableAdId;
    private Boolean enableOT;
    private final f endpoints;
    private final Boolean fpdEnabled;
    private final Boolean isReportIncentivizedEnabled;
    private final h logMetricsSettings;
    private final List<com.vungle.ads.internal.model.i> placements;
    private Boolean retryPriorityTPATs;
    private final Boolean rtaDebugging;
    private final Integer sessionTimeout;
    private final Integer signalSessionTimeout;
    private final Boolean signalsDisabled;
    private final i userPrivacy;
    private final Boolean waitForConnectivityForTPAT;

    /* compiled from: ConfigPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class IABSettings {
        public static final b Companion = new b(null);
        private final Integer tcfStatus;

        /* compiled from: ConfigPayload.kt */
        /* loaded from: classes5.dex */
        public enum TcfStatus {
            ALLOW_ID(0),
            DISABLE_ID(1),
            LEGACY(2);
            
            public static final a Companion = new a(null);
            private static final Map<Integer, TcfStatus> rawValueMap;
            private final int rawValue;

            /* compiled from: ConfigPayload.kt */
            /* loaded from: classes5.dex */
            public static final class a {
                private a() {
                }

                public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
                    this();
                }

                public final TcfStatus fromRawValue(Integer num) {
                    return (TcfStatus) TcfStatus.rawValueMap.get(num);
                }
            }

            static {
                int d10;
                int b10;
                TcfStatus[] values = values();
                d10 = l0.d(values.length);
                b10 = ok.g.b(d10, 16);
                LinkedHashMap linkedHashMap = new LinkedHashMap(b10);
                for (TcfStatus tcfStatus : values) {
                    linkedHashMap.put(Integer.valueOf(tcfStatus.rawValue), tcfStatus);
                }
                rawValueMap = linkedHashMap;
            }

            TcfStatus(int i10) {
                this.rawValue = i10;
            }

            public final int getRawValue() {
                return this.rawValue;
            }
        }

        /* compiled from: ConfigPayload.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<IABSettings> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.ConfigPayload.IABSettings", aVar, 1);
                q1Var.l("tcf_status", true);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                return new cl.c[]{dl.a.s(r0.f43954a)};
            }

            @Override // cl.b
            public IABSettings deserialize(fl.e decoder) {
                Object obj;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                int i10 = 1;
                if (c10.n()) {
                    obj = c10.D(descriptor2, 0, r0.f43954a, null);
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
                            obj = c10.D(descriptor2, 0, r0.f43954a, obj);
                            i11 |= 1;
                        }
                    }
                    i10 = i11;
                }
                c10.b(descriptor2);
                return new IABSettings(i10, (Integer) obj, (a2) null);
            }

            @Override // cl.c, cl.i, cl.b
            public el.f getDescriptor() {
                return descriptor;
            }

            @Override // cl.i
            public void serialize(fl.f encoder, IABSettings value) {
                r.g(encoder, "encoder");
                r.g(value, "value");
                el.f descriptor2 = getDescriptor();
                fl.d c10 = encoder.c(descriptor2);
                IABSettings.write$Self(value, c10, descriptor2);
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

            public final cl.c<IABSettings> serializer() {
                return a.INSTANCE;
            }
        }

        public IABSettings() {
            this((Integer) null, 1, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ IABSettings copy$default(IABSettings iABSettings, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = iABSettings.tcfStatus;
            }
            return iABSettings.copy(num);
        }

        public static final void write$Self(IABSettings self, fl.d output, el.f serialDesc) {
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z10 = true;
            if (!output.m(serialDesc, 0) && self.tcfStatus == null) {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, r0.f43954a, self.tcfStatus);
            }
        }

        public final Integer component1() {
            return this.tcfStatus;
        }

        public final IABSettings copy(Integer num) {
            return new IABSettings(num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof IABSettings) && r.b(this.tcfStatus, ((IABSettings) obj).tcfStatus)) {
                return true;
            }
            return false;
        }

        public final Integer getTcfStatus() {
            return this.tcfStatus;
        }

        public int hashCode() {
            Integer num = this.tcfStatus;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "IABSettings(tcfStatus=" + this.tcfStatus + ')';
        }

        public /* synthetic */ IABSettings(int i10, Integer num, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.tcfStatus = null;
            } else {
                this.tcfStatus = num;
            }
        }

        public IABSettings(Integer num) {
            this.tcfStatus = num;
        }

        public /* synthetic */ IABSettings(Integer num, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : num);
        }

        public static /* synthetic */ void getTcfStatus$annotations() {
        }
    }

    /* compiled from: ConfigPayload.kt */
    /* loaded from: classes5.dex */
    public static final class a implements i0<ConfigPayload> {
        public static final a INSTANCE;
        public static final /* synthetic */ el.f descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            q1 q1Var = new q1("com.vungle.ads.internal.model.ConfigPayload", aVar, 19);
            q1Var.l("reuse_assets", true);
            q1Var.l("config", true);
            q1Var.l("endpoints", true);
            q1Var.l("log_metrics", true);
            q1Var.l(tp.f27829c, true);
            q1Var.l(BoxUser.TYPE, true);
            q1Var.l("config_extension", true);
            q1Var.l("disable_ad_id", true);
            q1Var.l("ri_enabled", true);
            q1Var.l("session_timeout", true);
            q1Var.l("wait_for_connectivity_for_tpat", true);
            q1Var.l("sdk_session_timeout", true);
            q1Var.l("signals_disabled", true);
            q1Var.l("fpd_enabled", true);
            q1Var.l("rta_debugging", true);
            q1Var.l("config_last_validated_ts", true);
            q1Var.l("auto_redirect", true);
            q1Var.l("retry_prioritized_tpat", true);
            q1Var.l("enable_ot", true);
            descriptor = q1Var;
        }

        private a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            gl.i iVar = gl.i.f43886a;
            r0 r0Var = r0.f43954a;
            return new cl.c[]{dl.a.s(c.a.INSTANCE), dl.a.s(e.a.INSTANCE), dl.a.s(f.a.INSTANCE), dl.a.s(h.a.INSTANCE), dl.a.s(new gl.f(i.a.INSTANCE)), dl.a.s(i.a.INSTANCE), dl.a.s(f2.f43867a), dl.a.s(iVar), dl.a.s(iVar), dl.a.s(r0Var), dl.a.s(iVar), dl.a.s(r0Var), dl.a.s(iVar), dl.a.s(iVar), dl.a.s(iVar), dl.a.s(b1.f43830a), dl.a.s(b.a.INSTANCE), dl.a.s(iVar), dl.a.s(iVar)};
        }

        @Override // cl.b
        public ConfigPayload deserialize(fl.e decoder) {
            Object obj;
            Boolean bool;
            Object obj2;
            Object obj3;
            Object obj4;
            Object obj5;
            Object obj6;
            Object obj7;
            Object obj8;
            Object obj9;
            Object obj10;
            int i10;
            Object obj11;
            Object obj12;
            Object obj13;
            Object obj14;
            Object obj15;
            Object obj16;
            Object obj17;
            Object obj18;
            Object obj19;
            Object obj20;
            Boolean bool2;
            Object obj21;
            Boolean bool3;
            r.g(decoder, "decoder");
            el.f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            if (c10.n()) {
                Object D = c10.D(descriptor2, 0, c.a.INSTANCE, null);
                obj10 = c10.D(descriptor2, 1, e.a.INSTANCE, null);
                obj5 = c10.D(descriptor2, 2, f.a.INSTANCE, null);
                Object D2 = c10.D(descriptor2, 3, h.a.INSTANCE, null);
                Object D3 = c10.D(descriptor2, 4, new gl.f(i.a.INSTANCE), null);
                obj14 = c10.D(descriptor2, 5, i.a.INSTANCE, null);
                obj18 = c10.D(descriptor2, 6, f2.f43867a, null);
                gl.i iVar = gl.i.f43886a;
                obj17 = c10.D(descriptor2, 7, iVar, null);
                obj16 = c10.D(descriptor2, 8, iVar, null);
                r0 r0Var = r0.f43954a;
                obj15 = c10.D(descriptor2, 9, r0Var, null);
                obj13 = c10.D(descriptor2, 10, iVar, null);
                Object D4 = c10.D(descriptor2, 11, r0Var, null);
                Object D5 = c10.D(descriptor2, 12, iVar, null);
                obj12 = D4;
                obj9 = c10.D(descriptor2, 13, iVar, null);
                obj8 = c10.D(descriptor2, 14, iVar, null);
                obj7 = c10.D(descriptor2, 15, b1.f43830a, null);
                Object D6 = c10.D(descriptor2, 16, b.a.INSTANCE, null);
                obj2 = c10.D(descriptor2, 17, iVar, null);
                obj6 = D6;
                obj3 = D;
                i10 = 524287;
                obj11 = D5;
                obj = D3;
                bool = c10.D(descriptor2, 18, iVar, null);
                obj4 = D2;
            } else {
                boolean z10 = true;
                Object obj22 = null;
                Object obj23 = null;
                Object obj24 = null;
                Object obj25 = null;
                Boolean bool4 = null;
                Object obj26 = null;
                Object obj27 = null;
                Object obj28 = null;
                Object obj29 = null;
                Object obj30 = null;
                obj = null;
                Object obj31 = null;
                Object obj32 = null;
                Object obj33 = null;
                Object obj34 = null;
                Object obj35 = null;
                Object obj36 = null;
                Object obj37 = null;
                int i11 = 0;
                Object obj38 = null;
                while (z10) {
                    int E = c10.E(descriptor2);
                    switch (E) {
                        case -1:
                            obj19 = obj38;
                            obj20 = obj22;
                            bool2 = bool4;
                            z10 = false;
                            bool4 = bool2;
                            obj38 = obj19;
                            obj22 = obj20;
                            break;
                        case 0:
                            obj20 = obj22;
                            bool2 = bool4;
                            obj19 = obj38;
                            obj37 = c10.D(descriptor2, 0, c.a.INSTANCE, obj37);
                            i11 |= 1;
                            bool4 = bool2;
                            obj38 = obj19;
                            obj22 = obj20;
                            break;
                        case 1:
                            obj20 = obj22;
                            obj38 = c10.D(descriptor2, 1, e.a.INSTANCE, obj38);
                            i11 |= 2;
                            bool4 = bool4;
                            obj22 = obj20;
                            break;
                        case 2:
                            obj21 = obj38;
                            bool3 = bool4;
                            obj25 = c10.D(descriptor2, 2, f.a.INSTANCE, obj25);
                            i11 |= 4;
                            bool4 = bool3;
                            obj38 = obj21;
                            break;
                        case 3:
                            obj21 = obj38;
                            bool3 = bool4;
                            obj24 = c10.D(descriptor2, 3, h.a.INSTANCE, obj24);
                            i11 |= 8;
                            bool4 = bool3;
                            obj38 = obj21;
                            break;
                        case 4:
                            obj21 = obj38;
                            bool3 = bool4;
                            obj = c10.D(descriptor2, 4, new gl.f(i.a.INSTANCE), obj);
                            i11 |= 16;
                            bool4 = bool3;
                            obj38 = obj21;
                            break;
                        case 5:
                            obj21 = obj38;
                            bool3 = bool4;
                            obj22 = c10.D(descriptor2, 5, i.a.INSTANCE, obj22);
                            i11 |= 32;
                            bool4 = bool3;
                            obj38 = obj21;
                            break;
                        case 6:
                            obj21 = obj38;
                            bool3 = bool4;
                            obj30 = c10.D(descriptor2, 6, f2.f43867a, obj30);
                            i11 |= 64;
                            bool4 = bool3;
                            obj38 = obj21;
                            break;
                        case 7:
                            obj21 = obj38;
                            bool3 = bool4;
                            obj29 = c10.D(descriptor2, 7, gl.i.f43886a, obj29);
                            i11 |= 128;
                            bool4 = bool3;
                            obj38 = obj21;
                            break;
                        case 8:
                            obj21 = obj38;
                            bool3 = bool4;
                            obj28 = c10.D(descriptor2, 8, gl.i.f43886a, obj28);
                            i11 |= 256;
                            bool4 = bool3;
                            obj38 = obj21;
                            break;
                        case 9:
                            obj21 = obj38;
                            bool3 = bool4;
                            obj23 = c10.D(descriptor2, 9, r0.f43954a, obj23);
                            i11 |= 512;
                            bool4 = bool3;
                            obj38 = obj21;
                            break;
                        case 10:
                            obj21 = obj38;
                            bool3 = bool4;
                            obj27 = c10.D(descriptor2, 10, gl.i.f43886a, obj27);
                            i11 |= 1024;
                            bool4 = bool3;
                            obj38 = obj21;
                            break;
                        case 11:
                            obj21 = obj38;
                            bool3 = bool4;
                            obj26 = c10.D(descriptor2, 11, r0.f43954a, obj26);
                            i11 |= 2048;
                            bool4 = bool3;
                            obj38 = obj21;
                            break;
                        case 12:
                            obj21 = obj38;
                            obj31 = c10.D(descriptor2, 12, gl.i.f43886a, obj31);
                            i11 |= 4096;
                            bool4 = bool4;
                            obj32 = obj32;
                            obj38 = obj21;
                            break;
                        case 13:
                            obj21 = obj38;
                            obj32 = c10.D(descriptor2, 13, gl.i.f43886a, obj32);
                            i11 |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
                            bool4 = bool4;
                            obj33 = obj33;
                            obj38 = obj21;
                            break;
                        case 14:
                            obj21 = obj38;
                            obj33 = c10.D(descriptor2, 14, gl.i.f43886a, obj33);
                            i11 |= Http2.INITIAL_MAX_FRAME_SIZE;
                            bool4 = bool4;
                            obj34 = obj34;
                            obj38 = obj21;
                            break;
                        case 15:
                            obj21 = obj38;
                            obj34 = c10.D(descriptor2, 15, b1.f43830a, obj34);
                            i11 |= 32768;
                            bool4 = bool4;
                            obj35 = obj35;
                            obj38 = obj21;
                            break;
                        case 16:
                            obj21 = obj38;
                            obj35 = c10.D(descriptor2, 16, b.a.INSTANCE, obj35);
                            i11 |= ImageSize.MAX_IMAGE_SIDE_DIMENSION;
                            bool4 = bool4;
                            obj36 = obj36;
                            obj38 = obj21;
                            break;
                        case 17:
                            obj21 = obj38;
                            bool3 = bool4;
                            obj36 = c10.D(descriptor2, 17, gl.i.f43886a, obj36);
                            i11 |= 131072;
                            bool4 = bool3;
                            obj38 = obj21;
                            break;
                        case 18:
                            bool4 = c10.D(descriptor2, 18, gl.i.f43886a, bool4);
                            i11 |= MediaHttpUploader.MINIMUM_CHUNK_SIZE;
                            obj38 = obj38;
                            break;
                        default:
                            throw new UnknownFieldException(E);
                    }
                }
                Object obj39 = obj38;
                Object obj40 = obj22;
                bool = bool4;
                obj2 = obj36;
                obj3 = obj37;
                obj4 = obj24;
                obj5 = obj25;
                obj6 = obj35;
                obj7 = obj34;
                obj8 = obj33;
                obj9 = obj32;
                obj10 = obj39;
                i10 = i11;
                obj11 = obj31;
                obj12 = obj26;
                obj13 = obj27;
                obj14 = obj40;
                obj15 = obj23;
                obj16 = obj28;
                obj17 = obj29;
                obj18 = obj30;
            }
            c10.b(descriptor2);
            return new ConfigPayload(i10, (c) obj3, (e) obj10, (f) obj5, (h) obj4, (List) obj, (i) obj14, (String) obj18, (Boolean) obj17, (Boolean) obj16, (Integer) obj15, (Boolean) obj13, (Integer) obj12, (Boolean) obj11, (Boolean) obj9, (Boolean) obj8, (Long) obj7, (b) obj6, (Boolean) obj2, bool, (a2) null);
        }

        @Override // cl.c, cl.i, cl.b
        public el.f getDescriptor() {
            return descriptor;
        }

        @Override // cl.i
        public void serialize(fl.f encoder, ConfigPayload value) {
            r.g(encoder, "encoder");
            r.g(value, "value");
            el.f descriptor2 = getDescriptor();
            fl.d c10 = encoder.c(descriptor2);
            ConfigPayload.write$Self(value, c10, descriptor2);
            c10.b(descriptor2);
        }

        @Override // gl.i0
        public cl.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    /* compiled from: ConfigPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class b {
        public static final C0471b Companion = new C0471b(null);
        private final Long afterClickDuration;
        private final Boolean allowAutoRedirect;

        /* compiled from: ConfigPayload.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<b> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.ConfigPayload.AutoRedirect", aVar, 2);
                q1Var.l("allow_auto_redirect", true);
                q1Var.l("after_click_ms", true);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                return new cl.c[]{dl.a.s(gl.i.f43886a), dl.a.s(b1.f43830a)};
            }

            @Override // cl.b
            public b deserialize(fl.e decoder) {
                Object obj;
                Object obj2;
                int i10;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                if (c10.n()) {
                    obj = c10.D(descriptor2, 0, gl.i.f43886a, null);
                    obj2 = c10.D(descriptor2, 1, b1.f43830a, null);
                    i10 = 3;
                } else {
                    boolean z10 = true;
                    int i11 = 0;
                    obj = null;
                    Object obj3 = null;
                    while (z10) {
                        int E = c10.E(descriptor2);
                        if (E == -1) {
                            z10 = false;
                        } else if (E == 0) {
                            obj = c10.D(descriptor2, 0, gl.i.f43886a, obj);
                            i11 |= 1;
                        } else if (E != 1) {
                            throw new UnknownFieldException(E);
                        } else {
                            obj3 = c10.D(descriptor2, 1, b1.f43830a, obj3);
                            i11 |= 2;
                        }
                    }
                    obj2 = obj3;
                    i10 = i11;
                }
                c10.b(descriptor2);
                return new b(i10, (Boolean) obj, (Long) obj2, (a2) null);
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

        /* compiled from: ConfigPayload.kt */
        /* renamed from: com.vungle.ads.internal.model.ConfigPayload$b$b  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0471b {
            private C0471b() {
            }

            public /* synthetic */ C0471b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<b> serializer() {
                return a.INSTANCE;
            }
        }

        public b() {
            this((Boolean) null, (Long) null, 3, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ b copy$default(b bVar, Boolean bool, Long l10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bool = bVar.allowAutoRedirect;
            }
            if ((i10 & 2) != 0) {
                l10 = bVar.afterClickDuration;
            }
            return bVar.copy(bool, l10);
        }

        public static final void write$Self(b self, fl.d output, el.f serialDesc) {
            boolean z10;
            Long l10;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z11 = false;
            if (output.m(serialDesc, 0) || !r.b(self.allowAutoRedirect, Boolean.FALSE)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, gl.i.f43886a, self.allowAutoRedirect);
            }
            if (output.m(serialDesc, 1) || (l10 = self.afterClickDuration) == null || l10.longValue() != Long.MAX_VALUE) {
                z11 = true;
            }
            if (z11) {
                output.k(serialDesc, 1, b1.f43830a, self.afterClickDuration);
            }
        }

        public final Boolean component1() {
            return this.allowAutoRedirect;
        }

        public final Long component2() {
            return this.afterClickDuration;
        }

        public final b copy(Boolean bool, Long l10) {
            return new b(bool, l10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (r.b(this.allowAutoRedirect, bVar.allowAutoRedirect) && r.b(this.afterClickDuration, bVar.afterClickDuration)) {
                return true;
            }
            return false;
        }

        public final Long getAfterClickDuration() {
            return this.afterClickDuration;
        }

        public final Boolean getAllowAutoRedirect() {
            return this.allowAutoRedirect;
        }

        public int hashCode() {
            int hashCode;
            Boolean bool = this.allowAutoRedirect;
            int i10 = 0;
            if (bool == null) {
                hashCode = 0;
            } else {
                hashCode = bool.hashCode();
            }
            int i11 = hashCode * 31;
            Long l10 = this.afterClickDuration;
            if (l10 != null) {
                i10 = l10.hashCode();
            }
            return i11 + i10;
        }

        public String toString() {
            return "AutoRedirect(allowAutoRedirect=" + this.allowAutoRedirect + ", afterClickDuration=" + this.afterClickDuration + ')';
        }

        public /* synthetic */ b(int i10, Boolean bool, Long l10, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, a.INSTANCE.getDescriptor());
            }
            this.allowAutoRedirect = (i10 & 1) == 0 ? Boolean.FALSE : bool;
            if ((i10 & 2) == 0) {
                this.afterClickDuration = Long.MAX_VALUE;
            } else {
                this.afterClickDuration = l10;
            }
        }

        public b(Boolean bool, Long l10) {
            this.allowAutoRedirect = bool;
            this.afterClickDuration = l10;
        }

        public /* synthetic */ b(Boolean bool, Long l10, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? Long.MAX_VALUE : l10);
        }

        public static /* synthetic */ void getAfterClickDuration$annotations() {
        }

        public static /* synthetic */ void getAllowAutoRedirect$annotations() {
        }
    }

    /* compiled from: ConfigPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class c {
        public static final b Companion = new b(null);
        private final Integer diskPercentage;
        private final Long diskSize;
        private final Boolean enabled;

        /* compiled from: ConfigPayload.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<c> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.ConfigPayload.CleverCache", aVar, 3);
                q1Var.l("enabled", true);
                q1Var.l("disk_size", true);
                q1Var.l("disk_percentage", true);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                return new cl.c[]{dl.a.s(gl.i.f43886a), dl.a.s(b1.f43830a), dl.a.s(r0.f43954a)};
            }

            @Override // cl.b
            public c deserialize(fl.e decoder) {
                Object obj;
                Object obj2;
                int i10;
                Object obj3;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                Object obj4 = null;
                if (c10.n()) {
                    obj3 = c10.D(descriptor2, 0, gl.i.f43886a, null);
                    obj = c10.D(descriptor2, 1, b1.f43830a, null);
                    obj2 = c10.D(descriptor2, 2, r0.f43954a, null);
                    i10 = 7;
                } else {
                    boolean z10 = true;
                    int i11 = 0;
                    Object obj5 = null;
                    Object obj6 = null;
                    while (z10) {
                        int E = c10.E(descriptor2);
                        if (E == -1) {
                            z10 = false;
                        } else if (E == 0) {
                            obj4 = c10.D(descriptor2, 0, gl.i.f43886a, obj4);
                            i11 |= 1;
                        } else if (E == 1) {
                            obj5 = c10.D(descriptor2, 1, b1.f43830a, obj5);
                            i11 |= 2;
                        } else if (E != 2) {
                            throw new UnknownFieldException(E);
                        } else {
                            obj6 = c10.D(descriptor2, 2, r0.f43954a, obj6);
                            i11 |= 4;
                        }
                    }
                    obj = obj5;
                    obj2 = obj6;
                    Object obj7 = obj4;
                    i10 = i11;
                    obj3 = obj7;
                }
                c10.b(descriptor2);
                return new c(i10, (Boolean) obj3, (Long) obj, (Integer) obj2, (a2) null);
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

        /* compiled from: ConfigPayload.kt */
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

        public c() {
            this((Boolean) null, (Long) null, (Integer) null, 7, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ c copy$default(c cVar, Boolean bool, Long l10, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bool = cVar.enabled;
            }
            if ((i10 & 2) != 0) {
                l10 = cVar.diskSize;
            }
            if ((i10 & 4) != 0) {
                num = cVar.diskPercentage;
            }
            return cVar.copy(bool, l10, num);
        }

        public static final void write$Self(c self, fl.d output, el.f serialDesc) {
            boolean z10;
            Long l10;
            boolean z11;
            Integer num;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z12 = false;
            if (output.m(serialDesc, 0) || !r.b(self.enabled, Boolean.FALSE)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, gl.i.f43886a, self.enabled);
            }
            if (output.m(serialDesc, 1) || (l10 = self.diskSize) == null || l10.longValue() != 1000) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                output.k(serialDesc, 1, b1.f43830a, self.diskSize);
            }
            if (output.m(serialDesc, 2) || (num = self.diskPercentage) == null || num.intValue() != 3) {
                z12 = true;
            }
            if (z12) {
                output.k(serialDesc, 2, r0.f43954a, self.diskPercentage);
            }
        }

        public final Boolean component1() {
            return this.enabled;
        }

        public final Long component2() {
            return this.diskSize;
        }

        public final Integer component3() {
            return this.diskPercentage;
        }

        public final c copy(Boolean bool, Long l10, Integer num) {
            return new c(bool, l10, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (r.b(this.enabled, cVar.enabled) && r.b(this.diskSize, cVar.diskSize) && r.b(this.diskPercentage, cVar.diskPercentage)) {
                return true;
            }
            return false;
        }

        public final Integer getDiskPercentage() {
            return this.diskPercentage;
        }

        public final Long getDiskSize() {
            return this.diskSize;
        }

        public final Boolean getEnabled() {
            return this.enabled;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            Boolean bool = this.enabled;
            int i10 = 0;
            if (bool == null) {
                hashCode = 0;
            } else {
                hashCode = bool.hashCode();
            }
            int i11 = hashCode * 31;
            Long l10 = this.diskSize;
            if (l10 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = l10.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            Integer num = this.diskPercentage;
            if (num != null) {
                i10 = num.hashCode();
            }
            return i12 + i10;
        }

        public String toString() {
            return "CleverCache(enabled=" + this.enabled + ", diskSize=" + this.diskSize + ", diskPercentage=" + this.diskPercentage + ')';
        }

        public /* synthetic */ c(int i10, Boolean bool, Long l10, Integer num, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, a.INSTANCE.getDescriptor());
            }
            this.enabled = (i10 & 1) == 0 ? Boolean.FALSE : bool;
            if ((i10 & 2) == 0) {
                this.diskSize = 1000L;
            } else {
                this.diskSize = l10;
            }
            if ((i10 & 4) == 0) {
                this.diskPercentage = 3;
            } else {
                this.diskPercentage = num;
            }
        }

        public c(Boolean bool, Long l10, Integer num) {
            this.enabled = bool;
            this.diskSize = l10;
            this.diskPercentage = num;
        }

        public /* synthetic */ c(Boolean bool, Long l10, Integer num, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? 1000L : l10, (i10 & 4) != 0 ? 3 : num);
        }

        public static /* synthetic */ void getDiskPercentage$annotations() {
        }

        public static /* synthetic */ void getDiskSize$annotations() {
        }

        public static /* synthetic */ void getEnabled$annotations() {
        }
    }

    /* compiled from: ConfigPayload.kt */
    /* loaded from: classes5.dex */
    public static final class d {
        private d() {
        }

        public /* synthetic */ d(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final cl.c<ConfigPayload> serializer() {
            return a.INSTANCE;
        }
    }

    /* compiled from: ConfigPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class e {
        public static final b Companion = new b(null);
        private final Long refreshTime;

        /* compiled from: ConfigPayload.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<e> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.ConfigPayload.ConfigSettings", aVar, 1);
                q1Var.l("refresh_interval", true);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                return new cl.c[]{dl.a.s(b1.f43830a)};
            }

            @Override // cl.b
            public e deserialize(fl.e decoder) {
                Object obj;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                int i10 = 1;
                if (c10.n()) {
                    obj = c10.D(descriptor2, 0, b1.f43830a, null);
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
                            obj = c10.D(descriptor2, 0, b1.f43830a, obj);
                            i11 |= 1;
                        }
                    }
                    i10 = i11;
                }
                c10.b(descriptor2);
                return new e(i10, (Long) obj, (a2) null);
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

        /* compiled from: ConfigPayload.kt */
        /* loaded from: classes5.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<e> serializer() {
                return a.INSTANCE;
            }
        }

        public e() {
            this((Long) null, 1, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ e copy$default(e eVar, Long l10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                l10 = eVar.refreshTime;
            }
            return eVar.copy(l10);
        }

        public static final void write$Self(e self, fl.d output, el.f serialDesc) {
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z10 = true;
            if (!output.m(serialDesc, 0) && self.refreshTime == null) {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, b1.f43830a, self.refreshTime);
            }
        }

        public final Long component1() {
            return this.refreshTime;
        }

        public final e copy(Long l10) {
            return new e(l10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof e) && r.b(this.refreshTime, ((e) obj).refreshTime)) {
                return true;
            }
            return false;
        }

        public final Long getRefreshTime() {
            return this.refreshTime;
        }

        public int hashCode() {
            Long l10 = this.refreshTime;
            if (l10 == null) {
                return 0;
            }
            return l10.hashCode();
        }

        public String toString() {
            return "ConfigSettings(refreshTime=" + this.refreshTime + ')';
        }

        public /* synthetic */ e(int i10, Long l10, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.refreshTime = null;
            } else {
                this.refreshTime = l10;
            }
        }

        public e(Long l10) {
            this.refreshTime = l10;
        }

        public /* synthetic */ e(Long l10, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : l10);
        }

        public static /* synthetic */ void getRefreshTime$annotations() {
        }
    }

    /* compiled from: ConfigPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class f {
        public static final b Companion = new b(null);
        private final String adsEndpoint;
        private final String errorLogsEndpoint;
        private final String metricsEndpoint;
        private final String mraidEndpoint;
        private final String riEndpoint;

        /* compiled from: ConfigPayload.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<f> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.ConfigPayload.Endpoints", aVar, 5);
                q1Var.l("ads", true);
                q1Var.l("ri", true);
                q1Var.l("error_logs", true);
                q1Var.l("metrics", true);
                q1Var.l("mraid_js", true);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                f2 f2Var = f2.f43867a;
                return new cl.c[]{dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(f2Var)};
            }

            @Override // cl.b
            public f deserialize(fl.e decoder) {
                Object obj;
                int i10;
                Object obj2;
                Object obj3;
                Object obj4;
                Object obj5;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                Object obj6 = null;
                if (c10.n()) {
                    f2 f2Var = f2.f43867a;
                    obj2 = c10.D(descriptor2, 0, f2Var, null);
                    obj3 = c10.D(descriptor2, 1, f2Var, null);
                    Object D = c10.D(descriptor2, 2, f2Var, null);
                    obj4 = c10.D(descriptor2, 3, f2Var, null);
                    obj5 = c10.D(descriptor2, 4, f2Var, null);
                    obj = D;
                    i10 = 31;
                } else {
                    boolean z10 = true;
                    int i11 = 0;
                    Object obj7 = null;
                    obj = null;
                    Object obj8 = null;
                    Object obj9 = null;
                    while (z10) {
                        int E = c10.E(descriptor2);
                        if (E == -1) {
                            z10 = false;
                        } else if (E == 0) {
                            obj6 = c10.D(descriptor2, 0, f2.f43867a, obj6);
                            i11 |= 1;
                        } else if (E == 1) {
                            obj7 = c10.D(descriptor2, 1, f2.f43867a, obj7);
                            i11 |= 2;
                        } else if (E == 2) {
                            obj = c10.D(descriptor2, 2, f2.f43867a, obj);
                            i11 |= 4;
                        } else if (E == 3) {
                            obj8 = c10.D(descriptor2, 3, f2.f43867a, obj8);
                            i11 |= 8;
                        } else if (E != 4) {
                            throw new UnknownFieldException(E);
                        } else {
                            obj9 = c10.D(descriptor2, 4, f2.f43867a, obj9);
                            i11 |= 16;
                        }
                    }
                    i10 = i11;
                    obj2 = obj6;
                    obj3 = obj7;
                    obj4 = obj8;
                    obj5 = obj9;
                }
                c10.b(descriptor2);
                return new f(i10, (String) obj2, (String) obj3, (String) obj, (String) obj4, (String) obj5, (a2) null);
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

        /* compiled from: ConfigPayload.kt */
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

        public f() {
            this((String) null, (String) null, (String) null, (String) null, (String) null, 31, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ f copy$default(f fVar, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = fVar.adsEndpoint;
            }
            if ((i10 & 2) != 0) {
                str2 = fVar.riEndpoint;
            }
            String str6 = str2;
            if ((i10 & 4) != 0) {
                str3 = fVar.errorLogsEndpoint;
            }
            String str7 = str3;
            if ((i10 & 8) != 0) {
                str4 = fVar.metricsEndpoint;
            }
            String str8 = str4;
            if ((i10 & 16) != 0) {
                str5 = fVar.mraidEndpoint;
            }
            return fVar.copy(str, str6, str7, str8, str5);
        }

        public static final void write$Self(f self, fl.d output, el.f serialDesc) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z14 = false;
            if (output.m(serialDesc, 0) || self.adsEndpoint != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, f2.f43867a, self.adsEndpoint);
            }
            if (output.m(serialDesc, 1) || self.riEndpoint != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                output.k(serialDesc, 1, f2.f43867a, self.riEndpoint);
            }
            if (output.m(serialDesc, 2) || self.errorLogsEndpoint != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                output.k(serialDesc, 2, f2.f43867a, self.errorLogsEndpoint);
            }
            if (output.m(serialDesc, 3) || self.metricsEndpoint != null) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z13) {
                output.k(serialDesc, 3, f2.f43867a, self.metricsEndpoint);
            }
            if (output.m(serialDesc, 4) || self.mraidEndpoint != null) {
                z14 = true;
            }
            if (z14) {
                output.k(serialDesc, 4, f2.f43867a, self.mraidEndpoint);
            }
        }

        public final String component1() {
            return this.adsEndpoint;
        }

        public final String component2() {
            return this.riEndpoint;
        }

        public final String component3() {
            return this.errorLogsEndpoint;
        }

        public final String component4() {
            return this.metricsEndpoint;
        }

        public final String component5() {
            return this.mraidEndpoint;
        }

        public final f copy(String str, String str2, String str3, String str4, String str5) {
            return new f(str, str2, str3, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            if (r.b(this.adsEndpoint, fVar.adsEndpoint) && r.b(this.riEndpoint, fVar.riEndpoint) && r.b(this.errorLogsEndpoint, fVar.errorLogsEndpoint) && r.b(this.metricsEndpoint, fVar.metricsEndpoint) && r.b(this.mraidEndpoint, fVar.mraidEndpoint)) {
                return true;
            }
            return false;
        }

        public final String getAdsEndpoint() {
            return this.adsEndpoint;
        }

        public final String getErrorLogsEndpoint() {
            return this.errorLogsEndpoint;
        }

        public final String getMetricsEndpoint() {
            return this.metricsEndpoint;
        }

        public final String getMraidEndpoint() {
            return this.mraidEndpoint;
        }

        public final String getRiEndpoint() {
            return this.riEndpoint;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4;
            String str = this.adsEndpoint;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.riEndpoint;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.errorLogsEndpoint;
            if (str3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str3.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            String str4 = this.metricsEndpoint;
            if (str4 == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = str4.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            String str5 = this.mraidEndpoint;
            if (str5 != null) {
                i10 = str5.hashCode();
            }
            return i14 + i10;
        }

        public String toString() {
            return "Endpoints(adsEndpoint=" + this.adsEndpoint + ", riEndpoint=" + this.riEndpoint + ", errorLogsEndpoint=" + this.errorLogsEndpoint + ", metricsEndpoint=" + this.metricsEndpoint + ", mraidEndpoint=" + this.mraidEndpoint + ')';
        }

        public /* synthetic */ f(int i10, String str, String str2, String str3, String str4, String str5, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.adsEndpoint = null;
            } else {
                this.adsEndpoint = str;
            }
            if ((i10 & 2) == 0) {
                this.riEndpoint = null;
            } else {
                this.riEndpoint = str2;
            }
            if ((i10 & 4) == 0) {
                this.errorLogsEndpoint = null;
            } else {
                this.errorLogsEndpoint = str3;
            }
            if ((i10 & 8) == 0) {
                this.metricsEndpoint = null;
            } else {
                this.metricsEndpoint = str4;
            }
            if ((i10 & 16) == 0) {
                this.mraidEndpoint = null;
            } else {
                this.mraidEndpoint = str5;
            }
        }

        public f(String str, String str2, String str3, String str4, String str5) {
            this.adsEndpoint = str;
            this.riEndpoint = str2;
            this.errorLogsEndpoint = str3;
            this.metricsEndpoint = str4;
            this.mraidEndpoint = str5;
        }

        public /* synthetic */ f(String str, String str2, String str3, String str4, String str5, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
        }

        public static /* synthetic */ void getAdsEndpoint$annotations() {
        }

        public static /* synthetic */ void getErrorLogsEndpoint$annotations() {
        }

        public static /* synthetic */ void getMetricsEndpoint$annotations() {
        }

        public static /* synthetic */ void getMraidEndpoint$annotations() {
        }

        public static /* synthetic */ void getRiEndpoint$annotations() {
        }
    }

    /* compiled from: ConfigPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class g {
        public static final b Companion = new b(null);
        private final String buttonAccept;
        private final String buttonDeny;
        private final String consentMessage;
        private final String consentMessageVersion;
        private final String consentTitle;
        private final Boolean isCountryDataProtected;

        /* compiled from: ConfigPayload.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<g> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.ConfigPayload.GDPRSettings", aVar, 6);
                q1Var.l("is_country_data_protected", true);
                q1Var.l("consent_title", true);
                q1Var.l("consent_message", true);
                q1Var.l("consent_message_version", true);
                q1Var.l("button_accept", true);
                q1Var.l("button_deny", true);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                f2 f2Var = f2.f43867a;
                return new cl.c[]{dl.a.s(gl.i.f43886a), dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(f2Var)};
            }

            @Override // cl.b
            public g deserialize(fl.e decoder) {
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
                    obj6 = c10.D(descriptor2, 0, gl.i.f43886a, null);
                    f2 f2Var = f2.f43867a;
                    obj = c10.D(descriptor2, 1, f2Var, null);
                    obj2 = c10.D(descriptor2, 2, f2Var, null);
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
                                obj7 = c10.D(descriptor2, 0, gl.i.f43886a, obj7);
                                i12 |= 1;
                                i11 = 5;
                            case 1:
                                obj8 = c10.D(descriptor2, 1, f2.f43867a, obj8);
                                i12 |= 2;
                            case 2:
                                obj9 = c10.D(descriptor2, 2, f2.f43867a, obj9);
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
                return new g(i10, (Boolean) obj6, (String) obj, (String) obj2, (String) obj3, (String) obj4, (String) obj5, (a2) null);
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

        /* compiled from: ConfigPayload.kt */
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

        public g() {
            this((Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, 63, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ g copy$default(g gVar, Boolean bool, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bool = gVar.isCountryDataProtected;
            }
            if ((i10 & 2) != 0) {
                str = gVar.consentTitle;
            }
            String str6 = str;
            if ((i10 & 4) != 0) {
                str2 = gVar.consentMessage;
            }
            String str7 = str2;
            if ((i10 & 8) != 0) {
                str3 = gVar.consentMessageVersion;
            }
            String str8 = str3;
            if ((i10 & 16) != 0) {
                str4 = gVar.buttonAccept;
            }
            String str9 = str4;
            if ((i10 & 32) != 0) {
                str5 = gVar.buttonDeny;
            }
            return gVar.copy(bool, str6, str7, str8, str9, str5);
        }

        public static final void write$Self(g self, fl.d output, el.f serialDesc) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z15 = false;
            if (output.m(serialDesc, 0) || self.isCountryDataProtected != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, gl.i.f43886a, self.isCountryDataProtected);
            }
            if (output.m(serialDesc, 1) || self.consentTitle != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                output.k(serialDesc, 1, f2.f43867a, self.consentTitle);
            }
            if (output.m(serialDesc, 2) || self.consentMessage != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                output.k(serialDesc, 2, f2.f43867a, self.consentMessage);
            }
            if (output.m(serialDesc, 3) || self.consentMessageVersion != null) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z13) {
                output.k(serialDesc, 3, f2.f43867a, self.consentMessageVersion);
            }
            if (output.m(serialDesc, 4) || self.buttonAccept != null) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z14) {
                output.k(serialDesc, 4, f2.f43867a, self.buttonAccept);
            }
            if (output.m(serialDesc, 5) || self.buttonDeny != null) {
                z15 = true;
            }
            if (z15) {
                output.k(serialDesc, 5, f2.f43867a, self.buttonDeny);
            }
        }

        public final Boolean component1() {
            return this.isCountryDataProtected;
        }

        public final String component2() {
            return this.consentTitle;
        }

        public final String component3() {
            return this.consentMessage;
        }

        public final String component4() {
            return this.consentMessageVersion;
        }

        public final String component5() {
            return this.buttonAccept;
        }

        public final String component6() {
            return this.buttonDeny;
        }

        public final g copy(Boolean bool, String str, String str2, String str3, String str4, String str5) {
            return new g(bool, str, str2, str3, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            if (r.b(this.isCountryDataProtected, gVar.isCountryDataProtected) && r.b(this.consentTitle, gVar.consentTitle) && r.b(this.consentMessage, gVar.consentMessage) && r.b(this.consentMessageVersion, gVar.consentMessageVersion) && r.b(this.buttonAccept, gVar.buttonAccept) && r.b(this.buttonDeny, gVar.buttonDeny)) {
                return true;
            }
            return false;
        }

        public final String getButtonAccept() {
            return this.buttonAccept;
        }

        public final String getButtonDeny() {
            return this.buttonDeny;
        }

        public final String getConsentMessage() {
            return this.consentMessage;
        }

        public final String getConsentMessageVersion() {
            return this.consentMessageVersion;
        }

        public final String getConsentTitle() {
            return this.consentTitle;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4;
            int hashCode5;
            Boolean bool = this.isCountryDataProtected;
            int i10 = 0;
            if (bool == null) {
                hashCode = 0;
            } else {
                hashCode = bool.hashCode();
            }
            int i11 = hashCode * 31;
            String str = this.consentTitle;
            if (str == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str2 = this.consentMessage;
            if (str2 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str2.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            String str3 = this.consentMessageVersion;
            if (str3 == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = str3.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            String str4 = this.buttonAccept;
            if (str4 == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = str4.hashCode();
            }
            int i15 = (i14 + hashCode5) * 31;
            String str5 = this.buttonDeny;
            if (str5 != null) {
                i10 = str5.hashCode();
            }
            return i15 + i10;
        }

        public final Boolean isCountryDataProtected() {
            return this.isCountryDataProtected;
        }

        public String toString() {
            return "GDPRSettings(isCountryDataProtected=" + this.isCountryDataProtected + ", consentTitle=" + this.consentTitle + ", consentMessage=" + this.consentMessage + ", consentMessageVersion=" + this.consentMessageVersion + ", buttonAccept=" + this.buttonAccept + ", buttonDeny=" + this.buttonDeny + ')';
        }

        public /* synthetic */ g(int i10, Boolean bool, String str, String str2, String str3, String str4, String str5, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.isCountryDataProtected = null;
            } else {
                this.isCountryDataProtected = bool;
            }
            if ((i10 & 2) == 0) {
                this.consentTitle = null;
            } else {
                this.consentTitle = str;
            }
            if ((i10 & 4) == 0) {
                this.consentMessage = null;
            } else {
                this.consentMessage = str2;
            }
            if ((i10 & 8) == 0) {
                this.consentMessageVersion = null;
            } else {
                this.consentMessageVersion = str3;
            }
            if ((i10 & 16) == 0) {
                this.buttonAccept = null;
            } else {
                this.buttonAccept = str4;
            }
            if ((i10 & 32) == 0) {
                this.buttonDeny = null;
            } else {
                this.buttonDeny = str5;
            }
        }

        public g(Boolean bool, String str, String str2, String str3, String str4, String str5) {
            this.isCountryDataProtected = bool;
            this.consentTitle = str;
            this.consentMessage = str2;
            this.consentMessageVersion = str3;
            this.buttonAccept = str4;
            this.buttonDeny = str5;
        }

        public /* synthetic */ g(Boolean bool, String str, String str2, String str3, String str4, String str5, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5);
        }

        public static /* synthetic */ void getButtonAccept$annotations() {
        }

        public static /* synthetic */ void getButtonDeny$annotations() {
        }

        public static /* synthetic */ void getConsentMessage$annotations() {
        }

        public static /* synthetic */ void getConsentMessageVersion$annotations() {
        }

        public static /* synthetic */ void getConsentTitle$annotations() {
        }

        public static /* synthetic */ void isCountryDataProtected$annotations() {
        }
    }

    /* compiled from: ConfigPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class h {
        public static final b Companion = new b(null);
        private final Integer errorLogLevel;
        private final Boolean metricsEnabled;

        /* compiled from: ConfigPayload.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<h> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.ConfigPayload.LogMetricsSettings", aVar, 2);
                q1Var.l("error_log_level", true);
                q1Var.l("metrics_is_enabled", true);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                return new cl.c[]{dl.a.s(r0.f43954a), dl.a.s(gl.i.f43886a)};
            }

            @Override // cl.b
            public h deserialize(fl.e decoder) {
                Object obj;
                Object obj2;
                int i10;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                if (c10.n()) {
                    obj = c10.D(descriptor2, 0, r0.f43954a, null);
                    obj2 = c10.D(descriptor2, 1, gl.i.f43886a, null);
                    i10 = 3;
                } else {
                    boolean z10 = true;
                    int i11 = 0;
                    obj = null;
                    Object obj3 = null;
                    while (z10) {
                        int E = c10.E(descriptor2);
                        if (E == -1) {
                            z10 = false;
                        } else if (E == 0) {
                            obj = c10.D(descriptor2, 0, r0.f43954a, obj);
                            i11 |= 1;
                        } else if (E != 1) {
                            throw new UnknownFieldException(E);
                        } else {
                            obj3 = c10.D(descriptor2, 1, gl.i.f43886a, obj3);
                            i11 |= 2;
                        }
                    }
                    obj2 = obj3;
                    i10 = i11;
                }
                c10.b(descriptor2);
                return new h(i10, (Integer) obj, (Boolean) obj2, (a2) null);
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

        /* compiled from: ConfigPayload.kt */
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
            this((Integer) null, (Boolean) null, 3, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ h copy$default(h hVar, Integer num, Boolean bool, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = hVar.errorLogLevel;
            }
            if ((i10 & 2) != 0) {
                bool = hVar.metricsEnabled;
            }
            return hVar.copy(num, bool);
        }

        public static final void write$Self(h self, fl.d output, el.f serialDesc) {
            boolean z10;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z11 = false;
            if (output.m(serialDesc, 0) || self.errorLogLevel != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, r0.f43954a, self.errorLogLevel);
            }
            if (output.m(serialDesc, 1) || self.metricsEnabled != null) {
                z11 = true;
            }
            if (z11) {
                output.k(serialDesc, 1, gl.i.f43886a, self.metricsEnabled);
            }
        }

        public final Integer component1() {
            return this.errorLogLevel;
        }

        public final Boolean component2() {
            return this.metricsEnabled;
        }

        public final h copy(Integer num, Boolean bool) {
            return new h(num, bool);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            if (r.b(this.errorLogLevel, hVar.errorLogLevel) && r.b(this.metricsEnabled, hVar.metricsEnabled)) {
                return true;
            }
            return false;
        }

        public final Integer getErrorLogLevel() {
            return this.errorLogLevel;
        }

        public final Boolean getMetricsEnabled() {
            return this.metricsEnabled;
        }

        public int hashCode() {
            int hashCode;
            Integer num = this.errorLogLevel;
            int i10 = 0;
            if (num == null) {
                hashCode = 0;
            } else {
                hashCode = num.hashCode();
            }
            int i11 = hashCode * 31;
            Boolean bool = this.metricsEnabled;
            if (bool != null) {
                i10 = bool.hashCode();
            }
            return i11 + i10;
        }

        public String toString() {
            return "LogMetricsSettings(errorLogLevel=" + this.errorLogLevel + ", metricsEnabled=" + this.metricsEnabled + ')';
        }

        public /* synthetic */ h(int i10, Integer num, Boolean bool, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.errorLogLevel = null;
            } else {
                this.errorLogLevel = num;
            }
            if ((i10 & 2) == 0) {
                this.metricsEnabled = null;
            } else {
                this.metricsEnabled = bool;
            }
        }

        public h(Integer num, Boolean bool) {
            this.errorLogLevel = num;
            this.metricsEnabled = bool;
        }

        public /* synthetic */ h(Integer num, Boolean bool, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : bool);
        }

        public static /* synthetic */ void getErrorLogLevel$annotations() {
        }

        public static /* synthetic */ void getMetricsEnabled$annotations() {
        }
    }

    /* compiled from: ConfigPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class i {
        public static final b Companion = new b(null);
        private final g gdpr;
        private final IABSettings iab;

        /* compiled from: ConfigPayload.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<i> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.ConfigPayload.UserPrivacy", aVar, 2);
                q1Var.l(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES, true);
                q1Var.l("iab", true);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                return new cl.c[]{dl.a.s(g.a.INSTANCE), dl.a.s(IABSettings.a.INSTANCE)};
            }

            @Override // cl.b
            public i deserialize(fl.e decoder) {
                Object obj;
                Object obj2;
                int i10;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                if (c10.n()) {
                    obj = c10.D(descriptor2, 0, g.a.INSTANCE, null);
                    obj2 = c10.D(descriptor2, 1, IABSettings.a.INSTANCE, null);
                    i10 = 3;
                } else {
                    boolean z10 = true;
                    int i11 = 0;
                    obj = null;
                    Object obj3 = null;
                    while (z10) {
                        int E = c10.E(descriptor2);
                        if (E == -1) {
                            z10 = false;
                        } else if (E == 0) {
                            obj = c10.D(descriptor2, 0, g.a.INSTANCE, obj);
                            i11 |= 1;
                        } else if (E != 1) {
                            throw new UnknownFieldException(E);
                        } else {
                            obj3 = c10.D(descriptor2, 1, IABSettings.a.INSTANCE, obj3);
                            i11 |= 2;
                        }
                    }
                    obj2 = obj3;
                    i10 = i11;
                }
                c10.b(descriptor2);
                return new i(i10, (g) obj, (IABSettings) obj2, (a2) null);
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

        public i() {
            this((g) null, (IABSettings) null, 3, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ i copy$default(i iVar, g gVar, IABSettings iABSettings, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                gVar = iVar.gdpr;
            }
            if ((i10 & 2) != 0) {
                iABSettings = iVar.iab;
            }
            return iVar.copy(gVar, iABSettings);
        }

        public static final void write$Self(i self, fl.d output, el.f serialDesc) {
            boolean z10;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z11 = false;
            if (output.m(serialDesc, 0) || self.gdpr != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, g.a.INSTANCE, self.gdpr);
            }
            if (output.m(serialDesc, 1) || self.iab != null) {
                z11 = true;
            }
            if (z11) {
                output.k(serialDesc, 1, IABSettings.a.INSTANCE, self.iab);
            }
        }

        public final g component1() {
            return this.gdpr;
        }

        public final IABSettings component2() {
            return this.iab;
        }

        public final i copy(g gVar, IABSettings iABSettings) {
            return new i(gVar, iABSettings);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (r.b(this.gdpr, iVar.gdpr) && r.b(this.iab, iVar.iab)) {
                return true;
            }
            return false;
        }

        public final g getGdpr() {
            return this.gdpr;
        }

        public final IABSettings getIab() {
            return this.iab;
        }

        public int hashCode() {
            int hashCode;
            g gVar = this.gdpr;
            int i10 = 0;
            if (gVar == null) {
                hashCode = 0;
            } else {
                hashCode = gVar.hashCode();
            }
            int i11 = hashCode * 31;
            IABSettings iABSettings = this.iab;
            if (iABSettings != null) {
                i10 = iABSettings.hashCode();
            }
            return i11 + i10;
        }

        public String toString() {
            return "UserPrivacy(gdpr=" + this.gdpr + ", iab=" + this.iab + ')';
        }

        public /* synthetic */ i(int i10, g gVar, IABSettings iABSettings, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.gdpr = null;
            } else {
                this.gdpr = gVar;
            }
            if ((i10 & 2) == 0) {
                this.iab = null;
            } else {
                this.iab = iABSettings;
            }
        }

        public i(g gVar, IABSettings iABSettings) {
            this.gdpr = gVar;
            this.iab = iABSettings;
        }

        public /* synthetic */ i(g gVar, IABSettings iABSettings, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : gVar, (i10 & 2) != 0 ? null : iABSettings);
        }

        public static /* synthetic */ void getGdpr$annotations() {
        }

        public static /* synthetic */ void getIab$annotations() {
        }
    }

    public ConfigPayload() {
        this((c) null, (e) null, (f) null, (h) null, (List) null, (i) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Boolean) null, (Boolean) null, (Boolean) null, (Long) null, (b) null, (Boolean) null, (Boolean) null, 524287, (kotlin.jvm.internal.j) null);
    }

    public static final void write$Self(ConfigPayload self, fl.d output, el.f serialDesc) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        r.g(self, "self");
        r.g(output, "output");
        r.g(serialDesc, "serialDesc");
        boolean z28 = false;
        if (output.m(serialDesc, 0) || self.cleverCache != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            output.k(serialDesc, 0, c.a.INSTANCE, self.cleverCache);
        }
        if (output.m(serialDesc, 1) || self.configSettings != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            output.k(serialDesc, 1, e.a.INSTANCE, self.configSettings);
        }
        if (output.m(serialDesc, 2) || self.endpoints != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            output.k(serialDesc, 2, f.a.INSTANCE, self.endpoints);
        }
        if (output.m(serialDesc, 3) || self.logMetricsSettings != null) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13) {
            output.k(serialDesc, 3, h.a.INSTANCE, self.logMetricsSettings);
        }
        if (output.m(serialDesc, 4) || self.placements != null) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (z14) {
            output.k(serialDesc, 4, new gl.f(i.a.INSTANCE), self.placements);
        }
        if (output.m(serialDesc, 5) || self.userPrivacy != null) {
            z15 = true;
        } else {
            z15 = false;
        }
        if (z15) {
            output.k(serialDesc, 5, i.a.INSTANCE, self.userPrivacy);
        }
        if (output.m(serialDesc, 6) || self.configExtension != null) {
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            output.k(serialDesc, 6, f2.f43867a, self.configExtension);
        }
        if (output.m(serialDesc, 7) || !r.b(self.disableAdId, Boolean.TRUE)) {
            z17 = true;
        } else {
            z17 = false;
        }
        if (z17) {
            output.k(serialDesc, 7, gl.i.f43886a, self.disableAdId);
        }
        if (output.m(serialDesc, 8) || self.isReportIncentivizedEnabled != null) {
            z18 = true;
        } else {
            z18 = false;
        }
        if (z18) {
            output.k(serialDesc, 8, gl.i.f43886a, self.isReportIncentivizedEnabled);
        }
        if (output.m(serialDesc, 9) || self.sessionTimeout != null) {
            z19 = true;
        } else {
            z19 = false;
        }
        if (z19) {
            output.k(serialDesc, 9, r0.f43954a, self.sessionTimeout);
        }
        if (output.m(serialDesc, 10) || self.waitForConnectivityForTPAT != null) {
            z20 = true;
        } else {
            z20 = false;
        }
        if (z20) {
            output.k(serialDesc, 10, gl.i.f43886a, self.waitForConnectivityForTPAT);
        }
        if (output.m(serialDesc, 11) || self.signalSessionTimeout != null) {
            z21 = true;
        } else {
            z21 = false;
        }
        if (z21) {
            output.k(serialDesc, 11, r0.f43954a, self.signalSessionTimeout);
        }
        if (output.m(serialDesc, 12) || self.signalsDisabled != null) {
            z22 = true;
        } else {
            z22 = false;
        }
        if (z22) {
            output.k(serialDesc, 12, gl.i.f43886a, self.signalsDisabled);
        }
        if (output.m(serialDesc, 13) || self.fpdEnabled != null) {
            z23 = true;
        } else {
            z23 = false;
        }
        if (z23) {
            output.k(serialDesc, 13, gl.i.f43886a, self.fpdEnabled);
        }
        if (output.m(serialDesc, 14) || self.rtaDebugging != null) {
            z24 = true;
        } else {
            z24 = false;
        }
        if (z24) {
            output.k(serialDesc, 14, gl.i.f43886a, self.rtaDebugging);
        }
        if (output.m(serialDesc, 15) || self.configLastValidatedTimestamp != null) {
            z25 = true;
        } else {
            z25 = false;
        }
        if (z25) {
            output.k(serialDesc, 15, b1.f43830a, self.configLastValidatedTimestamp);
        }
        if (output.m(serialDesc, 16) || self.autoRedirect != null) {
            z26 = true;
        } else {
            z26 = false;
        }
        if (z26) {
            output.k(serialDesc, 16, b.a.INSTANCE, self.autoRedirect);
        }
        if (output.m(serialDesc, 17) || self.retryPriorityTPATs != null) {
            z27 = true;
        } else {
            z27 = false;
        }
        if (z27) {
            output.k(serialDesc, 17, gl.i.f43886a, self.retryPriorityTPATs);
        }
        if (output.m(serialDesc, 18) || self.enableOT != null) {
            z28 = true;
        }
        if (z28) {
            output.k(serialDesc, 18, gl.i.f43886a, self.enableOT);
        }
    }

    public final c component1() {
        return this.cleverCache;
    }

    public final Integer component10() {
        return this.sessionTimeout;
    }

    public final Boolean component11() {
        return this.waitForConnectivityForTPAT;
    }

    public final Integer component12() {
        return this.signalSessionTimeout;
    }

    public final Boolean component13() {
        return this.signalsDisabled;
    }

    public final Boolean component14() {
        return this.fpdEnabled;
    }

    public final Boolean component15() {
        return this.rtaDebugging;
    }

    public final Long component16() {
        return this.configLastValidatedTimestamp;
    }

    public final b component17() {
        return this.autoRedirect;
    }

    public final Boolean component18() {
        return this.retryPriorityTPATs;
    }

    public final Boolean component19() {
        return this.enableOT;
    }

    public final e component2() {
        return this.configSettings;
    }

    public final f component3() {
        return this.endpoints;
    }

    public final h component4() {
        return this.logMetricsSettings;
    }

    public final List<com.vungle.ads.internal.model.i> component5() {
        return this.placements;
    }

    public final i component6() {
        return this.userPrivacy;
    }

    public final String component7() {
        return this.configExtension;
    }

    public final Boolean component8() {
        return this.disableAdId;
    }

    public final Boolean component9() {
        return this.isReportIncentivizedEnabled;
    }

    public final ConfigPayload copy(c cVar, e eVar, f fVar, h hVar, List<com.vungle.ads.internal.model.i> list, i iVar, String str, Boolean bool, Boolean bool2, Integer num, Boolean bool3, Integer num2, Boolean bool4, Boolean bool5, Boolean bool6, Long l10, b bVar, Boolean bool7, Boolean bool8) {
        return new ConfigPayload(cVar, eVar, fVar, hVar, list, iVar, str, bool, bool2, num, bool3, num2, bool4, bool5, bool6, l10, bVar, bool7, bool8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigPayload)) {
            return false;
        }
        ConfigPayload configPayload = (ConfigPayload) obj;
        if (r.b(this.cleverCache, configPayload.cleverCache) && r.b(this.configSettings, configPayload.configSettings) && r.b(this.endpoints, configPayload.endpoints) && r.b(this.logMetricsSettings, configPayload.logMetricsSettings) && r.b(this.placements, configPayload.placements) && r.b(this.userPrivacy, configPayload.userPrivacy) && r.b(this.configExtension, configPayload.configExtension) && r.b(this.disableAdId, configPayload.disableAdId) && r.b(this.isReportIncentivizedEnabled, configPayload.isReportIncentivizedEnabled) && r.b(this.sessionTimeout, configPayload.sessionTimeout) && r.b(this.waitForConnectivityForTPAT, configPayload.waitForConnectivityForTPAT) && r.b(this.signalSessionTimeout, configPayload.signalSessionTimeout) && r.b(this.signalsDisabled, configPayload.signalsDisabled) && r.b(this.fpdEnabled, configPayload.fpdEnabled) && r.b(this.rtaDebugging, configPayload.rtaDebugging) && r.b(this.configLastValidatedTimestamp, configPayload.configLastValidatedTimestamp) && r.b(this.autoRedirect, configPayload.autoRedirect) && r.b(this.retryPriorityTPATs, configPayload.retryPriorityTPATs) && r.b(this.enableOT, configPayload.enableOT)) {
            return true;
        }
        return false;
    }

    public final b getAutoRedirect() {
        return this.autoRedirect;
    }

    public final c getCleverCache() {
        return this.cleverCache;
    }

    public final String getConfigExtension() {
        return this.configExtension;
    }

    public final Long getConfigLastValidatedTimestamp() {
        return this.configLastValidatedTimestamp;
    }

    public final e getConfigSettings() {
        return this.configSettings;
    }

    public final Boolean getDisableAdId() {
        return this.disableAdId;
    }

    public final Boolean getEnableOT() {
        return this.enableOT;
    }

    public final f getEndpoints() {
        return this.endpoints;
    }

    public final Boolean getFpdEnabled() {
        return this.fpdEnabled;
    }

    public final h getLogMetricsSettings() {
        return this.logMetricsSettings;
    }

    public final List<com.vungle.ads.internal.model.i> getPlacements() {
        return this.placements;
    }

    public final Boolean getRetryPriorityTPATs() {
        return this.retryPriorityTPATs;
    }

    public final Boolean getRtaDebugging() {
        return this.rtaDebugging;
    }

    public final Integer getSessionTimeout() {
        return this.sessionTimeout;
    }

    public final Integer getSignalSessionTimeout() {
        return this.signalSessionTimeout;
    }

    public final Boolean getSignalsDisabled() {
        return this.signalsDisabled;
    }

    public final i getUserPrivacy() {
        return this.userPrivacy;
    }

    public final Boolean getWaitForConnectivityForTPAT() {
        return this.waitForConnectivityForTPAT;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int hashCode12;
        int hashCode13;
        int hashCode14;
        int hashCode15;
        int hashCode16;
        int hashCode17;
        int hashCode18;
        c cVar = this.cleverCache;
        int i10 = 0;
        if (cVar == null) {
            hashCode = 0;
        } else {
            hashCode = cVar.hashCode();
        }
        int i11 = hashCode * 31;
        e eVar = this.configSettings;
        if (eVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = eVar.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        f fVar = this.endpoints;
        if (fVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = fVar.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        h hVar = this.logMetricsSettings;
        if (hVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = hVar.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        List<com.vungle.ads.internal.model.i> list = this.placements;
        if (list == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = list.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        i iVar = this.userPrivacy;
        if (iVar == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = iVar.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str = this.configExtension;
        if (str == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        Boolean bool = this.disableAdId;
        if (bool == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = bool.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        Boolean bool2 = this.isReportIncentivizedEnabled;
        if (bool2 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = bool2.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        Integer num = this.sessionTimeout;
        if (num == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = num.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        Boolean bool3 = this.waitForConnectivityForTPAT;
        if (bool3 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = bool3.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        Integer num2 = this.signalSessionTimeout;
        if (num2 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = num2.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        Boolean bool4 = this.signalsDisabled;
        if (bool4 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = bool4.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        Boolean bool5 = this.fpdEnabled;
        if (bool5 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = bool5.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        Boolean bool6 = this.rtaDebugging;
        if (bool6 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = bool6.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        Long l10 = this.configLastValidatedTimestamp;
        if (l10 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = l10.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        b bVar = this.autoRedirect;
        if (bVar == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = bVar.hashCode();
        }
        int i27 = (i26 + hashCode17) * 31;
        Boolean bool7 = this.retryPriorityTPATs;
        if (bool7 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = bool7.hashCode();
        }
        int i28 = (i27 + hashCode18) * 31;
        Boolean bool8 = this.enableOT;
        if (bool8 != null) {
            i10 = bool8.hashCode();
        }
        return i28 + i10;
    }

    public final Boolean isReportIncentivizedEnabled() {
        return this.isReportIncentivizedEnabled;
    }

    public final void setAutoRedirect(b bVar) {
        this.autoRedirect = bVar;
    }

    public final void setConfigLastValidatedTimestamp(Long l10) {
        this.configLastValidatedTimestamp = l10;
    }

    public final void setEnableOT(Boolean bool) {
        this.enableOT = bool;
    }

    public final void setRetryPriorityTPATs(Boolean bool) {
        this.retryPriorityTPATs = bool;
    }

    public String toString() {
        return "ConfigPayload(cleverCache=" + this.cleverCache + ", configSettings=" + this.configSettings + ", endpoints=" + this.endpoints + ", logMetricsSettings=" + this.logMetricsSettings + ", placements=" + this.placements + ", userPrivacy=" + this.userPrivacy + ", configExtension=" + this.configExtension + ", disableAdId=" + this.disableAdId + ", isReportIncentivizedEnabled=" + this.isReportIncentivizedEnabled + ", sessionTimeout=" + this.sessionTimeout + ", waitForConnectivityForTPAT=" + this.waitForConnectivityForTPAT + ", signalSessionTimeout=" + this.signalSessionTimeout + ", signalsDisabled=" + this.signalsDisabled + ", fpdEnabled=" + this.fpdEnabled + ", rtaDebugging=" + this.rtaDebugging + ", configLastValidatedTimestamp=" + this.configLastValidatedTimestamp + ", autoRedirect=" + this.autoRedirect + ", retryPriorityTPATs=" + this.retryPriorityTPATs + ", enableOT=" + this.enableOT + ')';
    }

    public /* synthetic */ ConfigPayload(int i10, c cVar, e eVar, f fVar, h hVar, List list, i iVar, String str, Boolean bool, Boolean bool2, Integer num, Boolean bool3, Integer num2, Boolean bool4, Boolean bool5, Boolean bool6, Long l10, b bVar, Boolean bool7, Boolean bool8, a2 a2Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.INSTANCE.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.cleverCache = null;
        } else {
            this.cleverCache = cVar;
        }
        if ((i10 & 2) == 0) {
            this.configSettings = null;
        } else {
            this.configSettings = eVar;
        }
        if ((i10 & 4) == 0) {
            this.endpoints = null;
        } else {
            this.endpoints = fVar;
        }
        if ((i10 & 8) == 0) {
            this.logMetricsSettings = null;
        } else {
            this.logMetricsSettings = hVar;
        }
        if ((i10 & 16) == 0) {
            this.placements = null;
        } else {
            this.placements = list;
        }
        if ((i10 & 32) == 0) {
            this.userPrivacy = null;
        } else {
            this.userPrivacy = iVar;
        }
        if ((i10 & 64) == 0) {
            this.configExtension = null;
        } else {
            this.configExtension = str;
        }
        this.disableAdId = (i10 & 128) == 0 ? Boolean.TRUE : bool;
        if ((i10 & 256) == 0) {
            this.isReportIncentivizedEnabled = null;
        } else {
            this.isReportIncentivizedEnabled = bool2;
        }
        if ((i10 & 512) == 0) {
            this.sessionTimeout = null;
        } else {
            this.sessionTimeout = num;
        }
        if ((i10 & 1024) == 0) {
            this.waitForConnectivityForTPAT = null;
        } else {
            this.waitForConnectivityForTPAT = bool3;
        }
        if ((i10 & 2048) == 0) {
            this.signalSessionTimeout = null;
        } else {
            this.signalSessionTimeout = num2;
        }
        if ((i10 & 4096) == 0) {
            this.signalsDisabled = null;
        } else {
            this.signalsDisabled = bool4;
        }
        if ((i10 & UserMetadata.MAX_INTERNAL_KEY_SIZE) == 0) {
            this.fpdEnabled = null;
        } else {
            this.fpdEnabled = bool5;
        }
        if ((i10 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
            this.rtaDebugging = null;
        } else {
            this.rtaDebugging = bool6;
        }
        if ((32768 & i10) == 0) {
            this.configLastValidatedTimestamp = null;
        } else {
            this.configLastValidatedTimestamp = l10;
        }
        if ((65536 & i10) == 0) {
            this.autoRedirect = null;
        } else {
            this.autoRedirect = bVar;
        }
        if ((131072 & i10) == 0) {
            this.retryPriorityTPATs = null;
        } else {
            this.retryPriorityTPATs = bool7;
        }
        if ((i10 & MediaHttpUploader.MINIMUM_CHUNK_SIZE) == 0) {
            this.enableOT = null;
        } else {
            this.enableOT = bool8;
        }
    }

    public ConfigPayload(c cVar, e eVar, f fVar, h hVar, List<com.vungle.ads.internal.model.i> list, i iVar, String str, Boolean bool, Boolean bool2, Integer num, Boolean bool3, Integer num2, Boolean bool4, Boolean bool5, Boolean bool6, Long l10, b bVar, Boolean bool7, Boolean bool8) {
        this.cleverCache = cVar;
        this.configSettings = eVar;
        this.endpoints = fVar;
        this.logMetricsSettings = hVar;
        this.placements = list;
        this.userPrivacy = iVar;
        this.configExtension = str;
        this.disableAdId = bool;
        this.isReportIncentivizedEnabled = bool2;
        this.sessionTimeout = num;
        this.waitForConnectivityForTPAT = bool3;
        this.signalSessionTimeout = num2;
        this.signalsDisabled = bool4;
        this.fpdEnabled = bool5;
        this.rtaDebugging = bool6;
        this.configLastValidatedTimestamp = l10;
        this.autoRedirect = bVar;
        this.retryPriorityTPATs = bool7;
        this.enableOT = bool8;
    }

    public /* synthetic */ ConfigPayload(c cVar, e eVar, f fVar, h hVar, List list, i iVar, String str, Boolean bool, Boolean bool2, Integer num, Boolean bool3, Integer num2, Boolean bool4, Boolean bool5, Boolean bool6, Long l10, b bVar, Boolean bool7, Boolean bool8, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? null : cVar, (i10 & 2) != 0 ? null : eVar, (i10 & 4) != 0 ? null : fVar, (i10 & 8) != 0 ? null : hVar, (i10 & 16) != 0 ? null : list, (i10 & 32) != 0 ? null : iVar, (i10 & 64) != 0 ? null : str, (i10 & 128) != 0 ? Boolean.TRUE : bool, (i10 & 256) != 0 ? null : bool2, (i10 & 512) != 0 ? null : num, (i10 & 1024) != 0 ? null : bool3, (i10 & 2048) != 0 ? null : num2, (i10 & 4096) != 0 ? null : bool4, (i10 & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0 ? null : bool5, (i10 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : bool6, (i10 & 32768) != 0 ? null : l10, (i10 & ImageSize.MAX_IMAGE_SIDE_DIMENSION) != 0 ? null : bVar, (i10 & 131072) != 0 ? null : bool7, (i10 & MediaHttpUploader.MINIMUM_CHUNK_SIZE) != 0 ? null : bool8);
    }

    public static /* synthetic */ void getAutoRedirect$annotations() {
    }

    public static /* synthetic */ void getCleverCache$annotations() {
    }

    public static /* synthetic */ void getConfigExtension$annotations() {
    }

    public static /* synthetic */ void getConfigLastValidatedTimestamp$annotations() {
    }

    public static /* synthetic */ void getConfigSettings$annotations() {
    }

    public static /* synthetic */ void getDisableAdId$annotations() {
    }

    public static /* synthetic */ void getEnableOT$annotations() {
    }

    public static /* synthetic */ void getEndpoints$annotations() {
    }

    public static /* synthetic */ void getFpdEnabled$annotations() {
    }

    public static /* synthetic */ void getLogMetricsSettings$annotations() {
    }

    public static /* synthetic */ void getPlacements$annotations() {
    }

    public static /* synthetic */ void getRetryPriorityTPATs$annotations() {
    }

    public static /* synthetic */ void getRtaDebugging$annotations() {
    }

    public static /* synthetic */ void getSessionTimeout$annotations() {
    }

    public static /* synthetic */ void getSignalSessionTimeout$annotations() {
    }

    public static /* synthetic */ void getSignalsDisabled$annotations() {
    }

    public static /* synthetic */ void getUserPrivacy$annotations() {
    }

    public static /* synthetic */ void getWaitForConnectivityForTPAT$annotations() {
    }

    public static /* synthetic */ void isReportIncentivizedEnabled$annotations() {
    }
}
