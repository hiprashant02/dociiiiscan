package com.vungle.ads.internal.model;

import com.box.androidsdk.content.models.BoxUser;
import com.facebook.spectrum.image.ImageSize;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.ironsource.ge;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import gl.a2;
import gl.b1;
import gl.f2;
import gl.h0;
import gl.i0;
import gl.p1;
import gl.q1;
import gl.r0;
import kotlin.jvm.internal.r;
import kotlinx.serialization.UnknownFieldException;
import okhttp3.internal.http2.Http2;
/* compiled from: DeviceNode.kt */
@cl.h
/* loaded from: classes5.dex */
public final class f {
    public static final b Companion = new b(null);
    private final String carrier;
    private c ext;

    /* renamed from: h */
    private int f41045h;
    private String ifa;
    private Integer lmt;
    private final String make;
    private final String model;
    private final String os;
    private final String osv;

    /* renamed from: ua */
    private String f41046ua;

    /* renamed from: w */
    private int f41047w;

    /* compiled from: DeviceNode.kt */
    /* loaded from: classes5.dex */
    public static final class a implements i0<f> {
        public static final a INSTANCE;
        public static final /* synthetic */ el.f descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            q1 q1Var = new q1("com.vungle.ads.internal.model.DeviceNode", aVar, 11);
            q1Var.l(ge.f24556t, false);
            q1Var.l(ge.B, false);
            q1Var.l(ge.F, false);
            q1Var.l(ge.N0, true);
            q1Var.l(ge.E, false);
            q1Var.l("w", false);
            q1Var.l("h", false);
            q1Var.l(ge.f24506c0, true);
            q1Var.l("ifa", true);
            q1Var.l("lmt", true);
            q1Var.l("ext", true);
            descriptor = q1Var;
        }

        private a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            f2 f2Var = f2.f43867a;
            r0 r0Var = r0.f43954a;
            return new cl.c[]{f2Var, f2Var, f2Var, dl.a.s(f2Var), f2Var, r0Var, r0Var, dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(r0Var), dl.a.s(c.a.INSTANCE)};
        }

        @Override // cl.b
        public f deserialize(fl.e decoder) {
            Object obj;
            String str;
            Object obj2;
            Object obj3;
            Object obj4;
            Object obj5;
            int i10;
            String str2;
            String str3;
            int i11;
            int i12;
            String str4;
            r.g(decoder, "decoder");
            el.f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            int i13 = 10;
            int i14 = 9;
            if (c10.n()) {
                String k10 = c10.k(descriptor2, 0);
                String k11 = c10.k(descriptor2, 1);
                String k12 = c10.k(descriptor2, 2);
                f2 f2Var = f2.f43867a;
                obj5 = c10.D(descriptor2, 3, f2Var, null);
                String k13 = c10.k(descriptor2, 4);
                int y10 = c10.y(descriptor2, 5);
                int y11 = c10.y(descriptor2, 6);
                obj4 = c10.D(descriptor2, 7, f2Var, null);
                Object D = c10.D(descriptor2, 8, f2Var, null);
                obj2 = c10.D(descriptor2, 9, r0.f43954a, null);
                obj3 = c10.D(descriptor2, 10, c.a.INSTANCE, null);
                i11 = y11;
                i12 = y10;
                str4 = k13;
                str = k11;
                str2 = k10;
                str3 = k12;
                obj = D;
                i10 = 2047;
            } else {
                boolean z10 = true;
                int i15 = 0;
                int i16 = 0;
                Object obj6 = null;
                Object obj7 = null;
                obj = null;
                Object obj8 = null;
                String str5 = null;
                str = null;
                String str6 = null;
                String str7 = null;
                Object obj9 = null;
                int i17 = 0;
                while (z10) {
                    int E = c10.E(descriptor2);
                    switch (E) {
                        case -1:
                            z10 = false;
                            i13 = 10;
                            break;
                        case 0:
                            str5 = c10.k(descriptor2, 0);
                            i16 |= 1;
                            i13 = 10;
                            i14 = 9;
                            break;
                        case 1:
                            str = c10.k(descriptor2, 1);
                            i16 |= 2;
                            i13 = 10;
                            i14 = 9;
                            break;
                        case 2:
                            str6 = c10.k(descriptor2, 2);
                            i16 |= 4;
                            i13 = 10;
                            i14 = 9;
                            break;
                        case 3:
                            obj9 = c10.D(descriptor2, 3, f2.f43867a, obj9);
                            i16 |= 8;
                            i13 = 10;
                            i14 = 9;
                            break;
                        case 4:
                            str7 = c10.k(descriptor2, 4);
                            i16 |= 16;
                            i13 = 10;
                            break;
                        case 5:
                            i17 = c10.y(descriptor2, 5);
                            i16 |= 32;
                            break;
                        case 6:
                            i15 = c10.y(descriptor2, 6);
                            i16 |= 64;
                            break;
                        case 7:
                            obj8 = c10.D(descriptor2, 7, f2.f43867a, obj8);
                            i16 |= 128;
                            break;
                        case 8:
                            obj = c10.D(descriptor2, 8, f2.f43867a, obj);
                            i16 |= 256;
                            break;
                        case 9:
                            obj6 = c10.D(descriptor2, i14, r0.f43954a, obj6);
                            i16 |= 512;
                            break;
                        case 10:
                            obj7 = c10.D(descriptor2, i13, c.a.INSTANCE, obj7);
                            i16 |= 1024;
                            break;
                        default:
                            throw new UnknownFieldException(E);
                    }
                }
                obj2 = obj6;
                obj3 = obj7;
                obj4 = obj8;
                obj5 = obj9;
                i10 = i16;
                str2 = str5;
                str3 = str6;
                i11 = i15;
                i12 = i17;
                str4 = str7;
            }
            c10.b(descriptor2);
            return new f(i10, str2, str, str3, (String) obj5, str4, i12, i11, (String) obj4, (String) obj, (Integer) obj2, (c) obj3, (a2) null);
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

    /* compiled from: DeviceNode.kt */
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

    /* compiled from: DeviceNode.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class c {
        public static final b Companion = new b(null);
        private String amazonAdvertisingId;
        private String appSetId;
        private Integer appSetIdScope;
        private float batteryLevel;
        private int batterySaverEnabled;
        private String batteryState;
        private String connectionType;
        private String connectionTypeDetail;
        private String gaid;
        private boolean isGooglePlayServicesAvailable;
        private boolean isSideloadEnabled;
        private boolean isTv;
        private String language;
        private String locale;
        private Long obt;
        private Long oit;
        private Long ort;
        private int sdCardAvailable;
        private int soundEnabled;
        private String timeZone;
        private float volumeLevel;

        /* compiled from: DeviceNode.kt */
        /* loaded from: classes5.dex */
        public static final class a implements i0<c> {
            public static final a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                q1 q1Var = new q1("com.vungle.ads.internal.model.DeviceNode.VungleExt", aVar, 21);
                q1Var.l("is_google_play_services_available", true);
                q1Var.l("app_set_id", true);
                q1Var.l("app_set_id_scope", true);
                q1Var.l("battery_level", true);
                q1Var.l("battery_state", true);
                q1Var.l("battery_saver_enabled", true);
                q1Var.l("connection_type", true);
                q1Var.l("connection_type_detail", true);
                q1Var.l(IDToken.LOCALE, true);
                q1Var.l(BoxUser.FIELD_LANGUAGE, true);
                q1Var.l("time_zone", true);
                q1Var.l("volume_level", true);
                q1Var.l("sound_enabled", true);
                q1Var.l("is_tv", true);
                q1Var.l("sd_card_available", true);
                q1Var.l("is_sideload_enabled", true);
                q1Var.l(ge.S0, true);
                q1Var.l("amazon_advertising_id", true);
                q1Var.l("oit", true);
                q1Var.l("ort", true);
                q1Var.l("obt", true);
                descriptor = q1Var;
            }

            private a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                gl.i iVar = gl.i.f43886a;
                f2 f2Var = f2.f43867a;
                r0 r0Var = r0.f43954a;
                h0 h0Var = h0.f43881a;
                b1 b1Var = b1.f43830a;
                return new cl.c[]{iVar, dl.a.s(f2Var), dl.a.s(r0Var), h0Var, dl.a.s(f2Var), r0Var, dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(f2Var), h0Var, r0Var, iVar, r0Var, iVar, dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(b1Var), dl.a.s(b1Var), dl.a.s(b1Var)};
            }

            @Override // cl.b
            public c deserialize(fl.e decoder) {
                Object obj;
                int i10;
                int i11;
                float f10;
                Object obj2;
                Object obj3;
                int i12;
                Object obj4;
                Object obj5;
                Object obj6;
                Object obj7;
                int i13;
                Object obj8;
                Object obj9;
                Object obj10;
                Object obj11;
                boolean z10;
                boolean z11;
                boolean z12;
                float f11;
                String str;
                Object obj12;
                Object obj13;
                Object obj14;
                int i14;
                int i15;
                Object obj15;
                Object obj16;
                String str2;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                int i16 = 0;
                if (c10.n()) {
                    boolean m10 = c10.m(descriptor2, 0);
                    f2 f2Var = f2.f43867a;
                    Object D = c10.D(descriptor2, 1, f2Var, null);
                    obj7 = c10.D(descriptor2, 2, r0.f43954a, null);
                    float A = c10.A(descriptor2, 3);
                    obj6 = c10.D(descriptor2, 4, f2Var, null);
                    int y10 = c10.y(descriptor2, 5);
                    Object D2 = c10.D(descriptor2, 6, f2Var, null);
                    Object D3 = c10.D(descriptor2, 7, f2Var, null);
                    obj11 = c10.D(descriptor2, 8, f2Var, null);
                    Object D4 = c10.D(descriptor2, 9, f2Var, null);
                    Object D5 = c10.D(descriptor2, 10, f2Var, null);
                    float A2 = c10.A(descriptor2, 11);
                    int y11 = c10.y(descriptor2, 12);
                    boolean m11 = c10.m(descriptor2, 13);
                    int y12 = c10.y(descriptor2, 14);
                    boolean m12 = c10.m(descriptor2, 15);
                    Object D6 = c10.D(descriptor2, 16, f2Var, null);
                    Object D7 = c10.D(descriptor2, 17, f2Var, null);
                    b1 b1Var = b1.f43830a;
                    obj8 = c10.D(descriptor2, 18, b1Var, null);
                    Object D8 = c10.D(descriptor2, 19, b1Var, null);
                    Object D9 = c10.D(descriptor2, 20, b1Var, null);
                    f10 = A;
                    i10 = y11;
                    i11 = y10;
                    obj9 = D5;
                    obj4 = D3;
                    obj3 = D2;
                    f11 = A2;
                    z10 = m12;
                    i12 = y12;
                    z12 = m11;
                    z11 = m10;
                    obj12 = D8;
                    obj2 = D9;
                    i13 = 2097151;
                    str = D;
                    obj5 = D6;
                    obj10 = D4;
                    obj = D7;
                } else {
                    Object obj17 = null;
                    boolean z13 = true;
                    Object obj18 = null;
                    Object obj19 = null;
                    Object obj20 = null;
                    Object obj21 = null;
                    Object obj22 = null;
                    Object obj23 = null;
                    obj = null;
                    Object obj24 = null;
                    Object obj25 = null;
                    Object obj26 = null;
                    String str3 = null;
                    int i17 = 0;
                    boolean z14 = false;
                    i10 = 0;
                    boolean z15 = false;
                    boolean z16 = false;
                    i11 = 0;
                    f10 = 0.0f;
                    float f12 = 0.0f;
                    obj2 = null;
                    while (z13) {
                        int i18 = i17;
                        int E = c10.E(descriptor2);
                        switch (E) {
                            case -1:
                                obj15 = obj19;
                                obj16 = obj17;
                                str2 = str3;
                                z13 = false;
                                obj18 = obj18;
                                i17 = i18;
                                obj17 = obj16;
                                str3 = str2;
                                obj19 = obj15;
                                break;
                            case 0:
                                obj15 = obj19;
                                obj16 = obj17;
                                str2 = str3;
                                z15 = c10.m(descriptor2, 0);
                                i16 |= 1;
                                obj18 = obj18;
                                obj20 = obj20;
                                i17 = i18;
                                obj17 = obj16;
                                str3 = str2;
                                obj19 = obj15;
                                break;
                            case 1:
                                Object obj27 = obj17;
                                Object obj28 = obj18;
                                i16 |= 2;
                                obj20 = obj20;
                                obj19 = obj19;
                                i17 = i18;
                                str3 = c10.D(descriptor2, 1, f2.f43867a, str3);
                                obj18 = obj28;
                                obj17 = obj27;
                                break;
                            case 2:
                                obj18 = c10.D(descriptor2, 2, r0.f43954a, obj18);
                                i16 |= 4;
                                obj17 = obj17;
                                obj19 = obj19;
                                i17 = i18;
                                break;
                            case 3:
                                obj13 = obj18;
                                obj14 = obj17;
                                f10 = c10.A(descriptor2, 3);
                                i16 |= 8;
                                obj17 = obj14;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 4:
                                obj13 = obj18;
                                obj14 = obj17;
                                obj22 = c10.D(descriptor2, 4, f2.f43867a, obj22);
                                i16 |= 16;
                                obj17 = obj14;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 5:
                                obj13 = obj18;
                                obj14 = obj17;
                                i11 = c10.y(descriptor2, 5);
                                i16 |= 32;
                                obj17 = obj14;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 6:
                                obj13 = obj18;
                                obj14 = obj17;
                                obj19 = c10.D(descriptor2, 6, f2.f43867a, obj19);
                                i16 |= 64;
                                obj17 = obj14;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 7:
                                obj13 = obj18;
                                obj14 = obj17;
                                obj20 = c10.D(descriptor2, 7, f2.f43867a, obj20);
                                i16 |= 128;
                                obj17 = obj14;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 8:
                                obj13 = obj18;
                                obj14 = obj17;
                                obj26 = c10.D(descriptor2, 8, f2.f43867a, obj26);
                                i16 |= 256;
                                obj17 = obj14;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 9:
                                obj13 = obj18;
                                obj14 = obj17;
                                obj25 = c10.D(descriptor2, 9, f2.f43867a, obj25);
                                i16 |= 512;
                                obj17 = obj14;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 10:
                                obj13 = obj18;
                                obj14 = obj17;
                                obj24 = c10.D(descriptor2, 10, f2.f43867a, obj24);
                                i16 |= 1024;
                                obj17 = obj14;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 11:
                                obj13 = obj18;
                                obj14 = obj17;
                                f12 = c10.A(descriptor2, 11);
                                i16 |= 2048;
                                obj17 = obj14;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 12:
                                obj13 = obj18;
                                obj14 = obj17;
                                i10 = c10.y(descriptor2, 12);
                                i16 |= 4096;
                                obj17 = obj14;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 13:
                                obj13 = obj18;
                                obj14 = obj17;
                                z16 = c10.m(descriptor2, 13);
                                i16 |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
                                obj17 = obj14;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 14:
                                obj13 = obj18;
                                int y13 = c10.y(descriptor2, 14);
                                i16 |= Http2.INITIAL_MAX_FRAME_SIZE;
                                obj17 = obj17;
                                i17 = y13;
                                obj18 = obj13;
                                break;
                            case 15:
                                obj13 = obj18;
                                obj14 = obj17;
                                z14 = c10.m(descriptor2, 15);
                                i16 |= 32768;
                                obj17 = obj14;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 16:
                                obj13 = obj18;
                                obj14 = obj17;
                                obj21 = c10.D(descriptor2, 16, f2.f43867a, obj21);
                                i14 = ImageSize.MAX_IMAGE_SIDE_DIMENSION;
                                i16 |= i14;
                                obj17 = obj14;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 17:
                                obj13 = obj18;
                                obj14 = obj17;
                                obj = c10.D(descriptor2, 17, f2.f43867a, obj);
                                i14 = 131072;
                                i16 |= i14;
                                obj17 = obj14;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 18:
                                obj13 = obj18;
                                obj14 = obj17;
                                obj23 = c10.D(descriptor2, 18, b1.f43830a, obj23);
                                i14 = MediaHttpUploader.MINIMUM_CHUNK_SIZE;
                                i16 |= i14;
                                obj17 = obj14;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 19:
                                obj13 = obj18;
                                obj17 = c10.D(descriptor2, 19, b1.f43830a, obj17);
                                i15 = 524288;
                                i16 |= i15;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            case 20:
                                obj13 = obj18;
                                obj2 = c10.D(descriptor2, 20, b1.f43830a, obj2);
                                i15 = 1048576;
                                i16 |= i15;
                                i17 = i18;
                                obj18 = obj13;
                                break;
                            default:
                                throw new UnknownFieldException(E);
                        }
                    }
                    obj3 = obj19;
                    Object obj29 = obj17;
                    i12 = i17;
                    String str4 = str3;
                    Object obj30 = obj18;
                    obj4 = obj20;
                    obj5 = obj21;
                    obj6 = obj22;
                    obj7 = obj30;
                    i13 = i16;
                    obj8 = obj23;
                    obj9 = obj24;
                    obj10 = obj25;
                    obj11 = obj26;
                    z10 = z14;
                    z11 = z15;
                    z12 = z16;
                    f11 = f12;
                    str = str4;
                    obj12 = obj29;
                }
                c10.b(descriptor2);
                return new c(i13, z11, str, (Integer) obj7, f10, (String) obj6, i11, (String) obj3, (String) obj4, (String) obj11, (String) obj10, (String) obj9, f11, i10, z12, i12, z10, (String) obj5, (String) obj, (Long) obj8, (Long) obj12, (Long) obj2, (a2) null);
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

        /* compiled from: DeviceNode.kt */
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
            this(false, (String) null, (Integer) null, 0.0f, (String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, 0.0f, 0, false, 0, false, (String) null, (String) null, (Long) null, (Long) null, (Long) null, 2097151, (kotlin.jvm.internal.j) null);
        }

        public static final void write$Self(c self, fl.d output, el.f serialDesc) {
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
            boolean z28;
            boolean z29;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z30 = false;
            if (output.m(serialDesc, 0) || self.isGooglePlayServicesAvailable) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.f(serialDesc, 0, self.isGooglePlayServicesAvailable);
            }
            if (output.m(serialDesc, 1) || self.appSetId != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                output.k(serialDesc, 1, f2.f43867a, self.appSetId);
            }
            if (output.m(serialDesc, 2) || self.appSetIdScope != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                output.k(serialDesc, 2, r0.f43954a, self.appSetIdScope);
            }
            if (output.m(serialDesc, 3) || !r.b(Float.valueOf(self.batteryLevel), Float.valueOf(0.0f))) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z13) {
                output.e(serialDesc, 3, self.batteryLevel);
            }
            if (output.m(serialDesc, 4) || self.batteryState != null) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z14) {
                output.k(serialDesc, 4, f2.f43867a, self.batteryState);
            }
            if (output.m(serialDesc, 5) || self.batterySaverEnabled != 0) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (z15) {
                output.i(serialDesc, 5, self.batterySaverEnabled);
            }
            if (output.m(serialDesc, 6) || self.connectionType != null) {
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                output.k(serialDesc, 6, f2.f43867a, self.connectionType);
            }
            if (output.m(serialDesc, 7) || self.connectionTypeDetail != null) {
                z17 = true;
            } else {
                z17 = false;
            }
            if (z17) {
                output.k(serialDesc, 7, f2.f43867a, self.connectionTypeDetail);
            }
            if (output.m(serialDesc, 8) || self.locale != null) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (z18) {
                output.k(serialDesc, 8, f2.f43867a, self.locale);
            }
            if (output.m(serialDesc, 9) || self.language != null) {
                z19 = true;
            } else {
                z19 = false;
            }
            if (z19) {
                output.k(serialDesc, 9, f2.f43867a, self.language);
            }
            if (output.m(serialDesc, 10) || self.timeZone != null) {
                z20 = true;
            } else {
                z20 = false;
            }
            if (z20) {
                output.k(serialDesc, 10, f2.f43867a, self.timeZone);
            }
            if (output.m(serialDesc, 11) || !r.b(Float.valueOf(self.volumeLevel), Float.valueOf(0.0f))) {
                z21 = true;
            } else {
                z21 = false;
            }
            if (z21) {
                output.e(serialDesc, 11, self.volumeLevel);
            }
            if (output.m(serialDesc, 12) || self.soundEnabled != 1) {
                z22 = true;
            } else {
                z22 = false;
            }
            if (z22) {
                output.i(serialDesc, 12, self.soundEnabled);
            }
            if (output.m(serialDesc, 13) || self.isTv) {
                z23 = true;
            } else {
                z23 = false;
            }
            if (z23) {
                output.f(serialDesc, 13, self.isTv);
            }
            if (output.m(serialDesc, 14) || self.sdCardAvailable != 1) {
                z24 = true;
            } else {
                z24 = false;
            }
            if (z24) {
                output.i(serialDesc, 14, self.sdCardAvailable);
            }
            if (output.m(serialDesc, 15) || self.isSideloadEnabled) {
                z25 = true;
            } else {
                z25 = false;
            }
            if (z25) {
                output.f(serialDesc, 15, self.isSideloadEnabled);
            }
            if (output.m(serialDesc, 16) || self.gaid != null) {
                z26 = true;
            } else {
                z26 = false;
            }
            if (z26) {
                output.k(serialDesc, 16, f2.f43867a, self.gaid);
            }
            if (output.m(serialDesc, 17) || self.amazonAdvertisingId != null) {
                z27 = true;
            } else {
                z27 = false;
            }
            if (z27) {
                output.k(serialDesc, 17, f2.f43867a, self.amazonAdvertisingId);
            }
            if (output.m(serialDesc, 18) || self.oit != null) {
                z28 = true;
            } else {
                z28 = false;
            }
            if (z28) {
                output.k(serialDesc, 18, b1.f43830a, self.oit);
            }
            if (output.m(serialDesc, 19) || self.ort != null) {
                z29 = true;
            } else {
                z29 = false;
            }
            if (z29) {
                output.k(serialDesc, 19, b1.f43830a, self.ort);
            }
            if (output.m(serialDesc, 20) || self.obt != null) {
                z30 = true;
            }
            if (z30) {
                output.k(serialDesc, 20, b1.f43830a, self.obt);
            }
        }

        public final boolean component1() {
            return this.isGooglePlayServicesAvailable;
        }

        public final String component10() {
            return this.language;
        }

        public final String component11() {
            return this.timeZone;
        }

        public final float component12() {
            return this.volumeLevel;
        }

        public final int component13() {
            return this.soundEnabled;
        }

        public final boolean component14() {
            return this.isTv;
        }

        public final int component15() {
            return this.sdCardAvailable;
        }

        public final boolean component16() {
            return this.isSideloadEnabled;
        }

        public final String component17() {
            return this.gaid;
        }

        public final String component18() {
            return this.amazonAdvertisingId;
        }

        public final Long component19() {
            return this.oit;
        }

        public final String component2() {
            return this.appSetId;
        }

        public final Long component20() {
            return this.ort;
        }

        public final Long component21() {
            return this.obt;
        }

        public final Integer component3() {
            return this.appSetIdScope;
        }

        public final float component4() {
            return this.batteryLevel;
        }

        public final String component5() {
            return this.batteryState;
        }

        public final int component6() {
            return this.batterySaverEnabled;
        }

        public final String component7() {
            return this.connectionType;
        }

        public final String component8() {
            return this.connectionTypeDetail;
        }

        public final String component9() {
            return this.locale;
        }

        public final c copy(boolean z10, String str, Integer num, float f10, String str2, int i10, String str3, String str4, String str5, String str6, String str7, float f11, int i11, boolean z11, int i12, boolean z12, String str8, String str9, Long l10, Long l11, Long l12) {
            return new c(z10, str, num, f10, str2, i10, str3, str4, str5, str6, str7, f11, i11, z11, i12, z12, str8, str9, l10, l11, l12);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.isGooglePlayServicesAvailable == cVar.isGooglePlayServicesAvailable && r.b(this.appSetId, cVar.appSetId) && r.b(this.appSetIdScope, cVar.appSetIdScope) && r.b(Float.valueOf(this.batteryLevel), Float.valueOf(cVar.batteryLevel)) && r.b(this.batteryState, cVar.batteryState) && this.batterySaverEnabled == cVar.batterySaverEnabled && r.b(this.connectionType, cVar.connectionType) && r.b(this.connectionTypeDetail, cVar.connectionTypeDetail) && r.b(this.locale, cVar.locale) && r.b(this.language, cVar.language) && r.b(this.timeZone, cVar.timeZone) && r.b(Float.valueOf(this.volumeLevel), Float.valueOf(cVar.volumeLevel)) && this.soundEnabled == cVar.soundEnabled && this.isTv == cVar.isTv && this.sdCardAvailable == cVar.sdCardAvailable && this.isSideloadEnabled == cVar.isSideloadEnabled && r.b(this.gaid, cVar.gaid) && r.b(this.amazonAdvertisingId, cVar.amazonAdvertisingId) && r.b(this.oit, cVar.oit) && r.b(this.ort, cVar.ort) && r.b(this.obt, cVar.obt)) {
                return true;
            }
            return false;
        }

        public final String getAmazonAdvertisingId() {
            return this.amazonAdvertisingId;
        }

        public final String getAppSetId() {
            return this.appSetId;
        }

        public final Integer getAppSetIdScope() {
            return this.appSetIdScope;
        }

        public final float getBatteryLevel() {
            return this.batteryLevel;
        }

        public final int getBatterySaverEnabled() {
            return this.batterySaverEnabled;
        }

        public final String getBatteryState() {
            return this.batteryState;
        }

        public final String getConnectionType() {
            return this.connectionType;
        }

        public final String getConnectionTypeDetail() {
            return this.connectionTypeDetail;
        }

        public final String getGaid() {
            return this.gaid;
        }

        public final String getLanguage() {
            return this.language;
        }

        public final String getLocale() {
            return this.locale;
        }

        public final Long getObt() {
            return this.obt;
        }

        public final Long getOit() {
            return this.oit;
        }

        public final Long getOrt() {
            return this.ort;
        }

        public final int getSdCardAvailable() {
            return this.sdCardAvailable;
        }

        public final int getSoundEnabled() {
            return this.soundEnabled;
        }

        public final String getTimeZone() {
            return this.timeZone;
        }

        public final float getVolumeLevel() {
            return this.volumeLevel;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v42 */
        /* JADX WARN: Type inference failed for: r0v43 */
        /* JADX WARN: Type inference failed for: r2v32, types: [boolean] */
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
            boolean z10 = this.isGooglePlayServicesAvailable;
            int i10 = 1;
            ?? r02 = z10;
            if (z10) {
                r02 = 1;
            }
            int i11 = r02 * 31;
            String str = this.appSetId;
            int i12 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i13 = (i11 + hashCode) * 31;
            Integer num = this.appSetIdScope;
            if (num == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = num.hashCode();
            }
            int hashCode13 = (((i13 + hashCode2) * 31) + Float.hashCode(this.batteryLevel)) * 31;
            String str2 = this.batteryState;
            if (str2 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str2.hashCode();
            }
            int hashCode14 = (((hashCode13 + hashCode3) * 31) + Integer.hashCode(this.batterySaverEnabled)) * 31;
            String str3 = this.connectionType;
            if (str3 == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = str3.hashCode();
            }
            int i14 = (hashCode14 + hashCode4) * 31;
            String str4 = this.connectionTypeDetail;
            if (str4 == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = str4.hashCode();
            }
            int i15 = (i14 + hashCode5) * 31;
            String str5 = this.locale;
            if (str5 == null) {
                hashCode6 = 0;
            } else {
                hashCode6 = str5.hashCode();
            }
            int i16 = (i15 + hashCode6) * 31;
            String str6 = this.language;
            if (str6 == null) {
                hashCode7 = 0;
            } else {
                hashCode7 = str6.hashCode();
            }
            int i17 = (i16 + hashCode7) * 31;
            String str7 = this.timeZone;
            if (str7 == null) {
                hashCode8 = 0;
            } else {
                hashCode8 = str7.hashCode();
            }
            int hashCode15 = (((((i17 + hashCode8) * 31) + Float.hashCode(this.volumeLevel)) * 31) + Integer.hashCode(this.soundEnabled)) * 31;
            ?? r22 = this.isTv;
            int i18 = r22;
            if (r22 != 0) {
                i18 = 1;
            }
            int hashCode16 = (((hashCode15 + i18) * 31) + Integer.hashCode(this.sdCardAvailable)) * 31;
            boolean z11 = this.isSideloadEnabled;
            if (!z11) {
                i10 = z11 ? 1 : 0;
            }
            int i19 = (hashCode16 + i10) * 31;
            String str8 = this.gaid;
            if (str8 == null) {
                hashCode9 = 0;
            } else {
                hashCode9 = str8.hashCode();
            }
            int i20 = (i19 + hashCode9) * 31;
            String str9 = this.amazonAdvertisingId;
            if (str9 == null) {
                hashCode10 = 0;
            } else {
                hashCode10 = str9.hashCode();
            }
            int i21 = (i20 + hashCode10) * 31;
            Long l10 = this.oit;
            if (l10 == null) {
                hashCode11 = 0;
            } else {
                hashCode11 = l10.hashCode();
            }
            int i22 = (i21 + hashCode11) * 31;
            Long l11 = this.ort;
            if (l11 == null) {
                hashCode12 = 0;
            } else {
                hashCode12 = l11.hashCode();
            }
            int i23 = (i22 + hashCode12) * 31;
            Long l12 = this.obt;
            if (l12 != null) {
                i12 = l12.hashCode();
            }
            return i23 + i12;
        }

        public final boolean isGooglePlayServicesAvailable() {
            return this.isGooglePlayServicesAvailable;
        }

        public final boolean isSideloadEnabled() {
            return this.isSideloadEnabled;
        }

        public final boolean isTv() {
            return this.isTv;
        }

        public final void setAmazonAdvertisingId(String str) {
            this.amazonAdvertisingId = str;
        }

        public final void setAppSetId(String str) {
            this.appSetId = str;
        }

        public final void setAppSetIdScope(Integer num) {
            this.appSetIdScope = num;
        }

        public final void setBatteryLevel(float f10) {
            this.batteryLevel = f10;
        }

        public final void setBatterySaverEnabled(int i10) {
            this.batterySaverEnabled = i10;
        }

        public final void setBatteryState(String str) {
            this.batteryState = str;
        }

        public final void setConnectionType(String str) {
            this.connectionType = str;
        }

        public final void setConnectionTypeDetail(String str) {
            this.connectionTypeDetail = str;
        }

        public final void setGaid(String str) {
            this.gaid = str;
        }

        public final void setGooglePlayServicesAvailable(boolean z10) {
            this.isGooglePlayServicesAvailable = z10;
        }

        public final void setLanguage(String str) {
            this.language = str;
        }

        public final void setLocale(String str) {
            this.locale = str;
        }

        public final void setObt(Long l10) {
            this.obt = l10;
        }

        public final void setOit(Long l10) {
            this.oit = l10;
        }

        public final void setOrt(Long l10) {
            this.ort = l10;
        }

        public final void setSdCardAvailable(int i10) {
            this.sdCardAvailable = i10;
        }

        public final void setSideloadEnabled(boolean z10) {
            this.isSideloadEnabled = z10;
        }

        public final void setSoundEnabled(int i10) {
            this.soundEnabled = i10;
        }

        public final void setTimeZone(String str) {
            this.timeZone = str;
        }

        public final void setTv(boolean z10) {
            this.isTv = z10;
        }

        public final void setVolumeLevel(float f10) {
            this.volumeLevel = f10;
        }

        public String toString() {
            return "VungleExt(isGooglePlayServicesAvailable=" + this.isGooglePlayServicesAvailable + ", appSetId=" + this.appSetId + ", appSetIdScope=" + this.appSetIdScope + ", batteryLevel=" + this.batteryLevel + ", batteryState=" + this.batteryState + ", batterySaverEnabled=" + this.batterySaverEnabled + ", connectionType=" + this.connectionType + ", connectionTypeDetail=" + this.connectionTypeDetail + ", locale=" + this.locale + ", language=" + this.language + ", timeZone=" + this.timeZone + ", volumeLevel=" + this.volumeLevel + ", soundEnabled=" + this.soundEnabled + ", isTv=" + this.isTv + ", sdCardAvailable=" + this.sdCardAvailable + ", isSideloadEnabled=" + this.isSideloadEnabled + ", gaid=" + this.gaid + ", amazonAdvertisingId=" + this.amazonAdvertisingId + ", oit=" + this.oit + ", ort=" + this.ort + ", obt=" + this.obt + ')';
        }

        public /* synthetic */ c(int i10, boolean z10, String str, Integer num, float f10, String str2, int i11, String str3, String str4, String str5, String str6, String str7, float f11, int i12, boolean z11, int i13, boolean z12, String str8, String str9, Long l10, Long l11, Long l12, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.isGooglePlayServicesAvailable = false;
            } else {
                this.isGooglePlayServicesAvailable = z10;
            }
            if ((i10 & 2) == 0) {
                this.appSetId = null;
            } else {
                this.appSetId = str;
            }
            if ((i10 & 4) == 0) {
                this.appSetIdScope = null;
            } else {
                this.appSetIdScope = num;
            }
            if ((i10 & 8) == 0) {
                this.batteryLevel = 0.0f;
            } else {
                this.batteryLevel = f10;
            }
            if ((i10 & 16) == 0) {
                this.batteryState = null;
            } else {
                this.batteryState = str2;
            }
            if ((i10 & 32) == 0) {
                this.batterySaverEnabled = 0;
            } else {
                this.batterySaverEnabled = i11;
            }
            if ((i10 & 64) == 0) {
                this.connectionType = null;
            } else {
                this.connectionType = str3;
            }
            if ((i10 & 128) == 0) {
                this.connectionTypeDetail = null;
            } else {
                this.connectionTypeDetail = str4;
            }
            if ((i10 & 256) == 0) {
                this.locale = null;
            } else {
                this.locale = str5;
            }
            if ((i10 & 512) == 0) {
                this.language = null;
            } else {
                this.language = str6;
            }
            if ((i10 & 1024) == 0) {
                this.timeZone = null;
            } else {
                this.timeZone = str7;
            }
            if ((i10 & 2048) == 0) {
                this.volumeLevel = 0.0f;
            } else {
                this.volumeLevel = f11;
            }
            if ((i10 & 4096) == 0) {
                this.soundEnabled = 1;
            } else {
                this.soundEnabled = i12;
            }
            if ((i10 & UserMetadata.MAX_INTERNAL_KEY_SIZE) == 0) {
                this.isTv = false;
            } else {
                this.isTv = z11;
            }
            if ((i10 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                this.sdCardAvailable = 1;
            } else {
                this.sdCardAvailable = i13;
            }
            if ((32768 & i10) == 0) {
                this.isSideloadEnabled = false;
            } else {
                this.isSideloadEnabled = z12;
            }
            if ((65536 & i10) == 0) {
                this.gaid = null;
            } else {
                this.gaid = str8;
            }
            if ((131072 & i10) == 0) {
                this.amazonAdvertisingId = null;
            } else {
                this.amazonAdvertisingId = str9;
            }
            if ((262144 & i10) == 0) {
                this.oit = null;
            } else {
                this.oit = l10;
            }
            if ((524288 & i10) == 0) {
                this.ort = null;
            } else {
                this.ort = l11;
            }
            if ((i10 & 1048576) == 0) {
                this.obt = null;
            } else {
                this.obt = l12;
            }
        }

        public c(boolean z10, String str, Integer num, float f10, String str2, int i10, String str3, String str4, String str5, String str6, String str7, float f11, int i11, boolean z11, int i12, boolean z12, String str8, String str9, Long l10, Long l11, Long l12) {
            this.isGooglePlayServicesAvailable = z10;
            this.appSetId = str;
            this.appSetIdScope = num;
            this.batteryLevel = f10;
            this.batteryState = str2;
            this.batterySaverEnabled = i10;
            this.connectionType = str3;
            this.connectionTypeDetail = str4;
            this.locale = str5;
            this.language = str6;
            this.timeZone = str7;
            this.volumeLevel = f11;
            this.soundEnabled = i11;
            this.isTv = z11;
            this.sdCardAvailable = i12;
            this.isSideloadEnabled = z12;
            this.gaid = str8;
            this.amazonAdvertisingId = str9;
            this.oit = l10;
            this.ort = l11;
            this.obt = l12;
        }

        public /* synthetic */ c(boolean z10, String str, Integer num, float f10, String str2, int i10, String str3, String str4, String str5, String str6, String str7, float f11, int i11, boolean z11, int i12, boolean z12, String str8, String str9, Long l10, Long l11, Long l12, int i13, kotlin.jvm.internal.j jVar) {
            this((i13 & 1) != 0 ? false : z10, (i13 & 2) != 0 ? null : str, (i13 & 4) != 0 ? null : num, (i13 & 8) != 0 ? 0.0f : f10, (i13 & 16) != 0 ? null : str2, (i13 & 32) != 0 ? 0 : i10, (i13 & 64) != 0 ? null : str3, (i13 & 128) != 0 ? null : str4, (i13 & 256) != 0 ? null : str5, (i13 & 512) != 0 ? null : str6, (i13 & 1024) != 0 ? null : str7, (i13 & 2048) == 0 ? f11 : 0.0f, (i13 & 4096) != 0 ? 1 : i11, (i13 & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0 ? false : z11, (i13 & Http2.INITIAL_MAX_FRAME_SIZE) == 0 ? i12 : 1, (32768 & i13) != 0 ? false : z12, (i13 & ImageSize.MAX_IMAGE_SIDE_DIMENSION) != 0 ? null : str8, (i13 & 131072) != 0 ? null : str9, (i13 & MediaHttpUploader.MINIMUM_CHUNK_SIZE) != 0 ? null : l10, (i13 & 524288) != 0 ? null : l11, (i13 & 1048576) != 0 ? null : l12);
        }

        public static /* synthetic */ void getAmazonAdvertisingId$annotations() {
        }

        public static /* synthetic */ void getAppSetId$annotations() {
        }

        public static /* synthetic */ void getAppSetIdScope$annotations() {
        }

        public static /* synthetic */ void getBatteryLevel$annotations() {
        }

        public static /* synthetic */ void getBatterySaverEnabled$annotations() {
        }

        public static /* synthetic */ void getBatteryState$annotations() {
        }

        public static /* synthetic */ void getConnectionType$annotations() {
        }

        public static /* synthetic */ void getConnectionTypeDetail$annotations() {
        }

        public static /* synthetic */ void getGaid$annotations() {
        }

        public static /* synthetic */ void getLanguage$annotations() {
        }

        public static /* synthetic */ void getLocale$annotations() {
        }

        public static /* synthetic */ void getObt$annotations() {
        }

        public static /* synthetic */ void getOit$annotations() {
        }

        public static /* synthetic */ void getOrt$annotations() {
        }

        public static /* synthetic */ void getSdCardAvailable$annotations() {
        }

        public static /* synthetic */ void getSoundEnabled$annotations() {
        }

        public static /* synthetic */ void getTimeZone$annotations() {
        }

        public static /* synthetic */ void getVolumeLevel$annotations() {
        }

        public static /* synthetic */ void isGooglePlayServicesAvailable$annotations() {
        }

        public static /* synthetic */ void isSideloadEnabled$annotations() {
        }

        public static /* synthetic */ void isTv$annotations() {
        }
    }

    public /* synthetic */ f(int i10, String str, String str2, String str3, String str4, String str5, int i11, int i12, String str6, String str7, Integer num, c cVar, a2 a2Var) {
        if (119 != (i10 & 119)) {
            p1.a(i10, 119, a.INSTANCE.getDescriptor());
        }
        this.make = str;
        this.model = str2;
        this.osv = str3;
        if ((i10 & 8) == 0) {
            this.carrier = null;
        } else {
            this.carrier = str4;
        }
        this.os = str5;
        this.f41047w = i11;
        this.f41045h = i12;
        if ((i10 & 128) == 0) {
            this.f41046ua = null;
        } else {
            this.f41046ua = str6;
        }
        if ((i10 & 256) == 0) {
            this.ifa = null;
        } else {
            this.ifa = str7;
        }
        if ((i10 & 512) == 0) {
            this.lmt = null;
        } else {
            this.lmt = num;
        }
        if ((i10 & 1024) == 0) {
            this.ext = null;
        } else {
            this.ext = cVar;
        }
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
        output.l(serialDesc, 0, self.make);
        output.l(serialDesc, 1, self.model);
        output.l(serialDesc, 2, self.osv);
        if (output.m(serialDesc, 3) || self.carrier != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            output.k(serialDesc, 3, f2.f43867a, self.carrier);
        }
        output.l(serialDesc, 4, self.os);
        output.i(serialDesc, 5, self.f41047w);
        output.i(serialDesc, 6, self.f41045h);
        if (output.m(serialDesc, 7) || self.f41046ua != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            output.k(serialDesc, 7, f2.f43867a, self.f41046ua);
        }
        if (output.m(serialDesc, 8) || self.ifa != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            output.k(serialDesc, 8, f2.f43867a, self.ifa);
        }
        if (output.m(serialDesc, 9) || self.lmt != null) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13) {
            output.k(serialDesc, 9, r0.f43954a, self.lmt);
        }
        if (output.m(serialDesc, 10) || self.ext != null) {
            z14 = true;
        }
        if (z14) {
            output.k(serialDesc, 10, c.a.INSTANCE, self.ext);
        }
    }

    public final String component1() {
        return this.make;
    }

    public final Integer component10() {
        return this.lmt;
    }

    public final c component11() {
        return this.ext;
    }

    public final String component2() {
        return this.model;
    }

    public final String component3() {
        return this.osv;
    }

    public final String component4() {
        return this.carrier;
    }

    public final String component5() {
        return this.os;
    }

    public final int component6() {
        return this.f41047w;
    }

    public final int component7() {
        return this.f41045h;
    }

    public final String component8() {
        return this.f41046ua;
    }

    public final String component9() {
        return this.ifa;
    }

    public final f copy(String make, String model, String osv, String str, String os, int i10, int i11, String str2, String str3, Integer num, c cVar) {
        r.g(make, "make");
        r.g(model, "model");
        r.g(osv, "osv");
        r.g(os, "os");
        return new f(make, model, osv, str, os, i10, i11, str2, str3, num, cVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (r.b(this.make, fVar.make) && r.b(this.model, fVar.model) && r.b(this.osv, fVar.osv) && r.b(this.carrier, fVar.carrier) && r.b(this.os, fVar.os) && this.f41047w == fVar.f41047w && this.f41045h == fVar.f41045h && r.b(this.f41046ua, fVar.f41046ua) && r.b(this.ifa, fVar.ifa) && r.b(this.lmt, fVar.lmt) && r.b(this.ext, fVar.ext)) {
            return true;
        }
        return false;
    }

    public final String getCarrier() {
        return this.carrier;
    }

    public final c getExt() {
        return this.ext;
    }

    public final int getH() {
        return this.f41045h;
    }

    public final String getIfa() {
        return this.ifa;
    }

    public final Integer getLmt() {
        return this.lmt;
    }

    public final String getMake() {
        return this.make;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getOs() {
        return this.os;
    }

    public final String getOsv() {
        return this.osv;
    }

    public final String getUa() {
        return this.f41046ua;
    }

    public final int getW() {
        return this.f41047w;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5 = ((((this.make.hashCode() * 31) + this.model.hashCode()) * 31) + this.osv.hashCode()) * 31;
        String str = this.carrier;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode6 = (((((((hashCode5 + hashCode) * 31) + this.os.hashCode()) * 31) + Integer.hashCode(this.f41047w)) * 31) + Integer.hashCode(this.f41045h)) * 31;
        String str2 = this.f41046ua;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (hashCode6 + hashCode2) * 31;
        String str3 = this.ifa;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        Integer num = this.lmt;
        if (num == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = num.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        c cVar = this.ext;
        if (cVar != null) {
            i10 = cVar.hashCode();
        }
        return i13 + i10;
    }

    public final void setExt(c cVar) {
        this.ext = cVar;
    }

    public final void setH(int i10) {
        this.f41045h = i10;
    }

    public final void setIfa(String str) {
        this.ifa = str;
    }

    public final void setLmt(Integer num) {
        this.lmt = num;
    }

    public final void setUa(String str) {
        this.f41046ua = str;
    }

    public final void setW(int i10) {
        this.f41047w = i10;
    }

    public String toString() {
        return "DeviceNode(make=" + this.make + ", model=" + this.model + ", osv=" + this.osv + ", carrier=" + this.carrier + ", os=" + this.os + ", w=" + this.f41047w + ", h=" + this.f41045h + ", ua=" + this.f41046ua + ", ifa=" + this.ifa + ", lmt=" + this.lmt + ", ext=" + this.ext + ')';
    }

    public f(String make, String model, String osv, String str, String os, int i10, int i11, String str2, String str3, Integer num, c cVar) {
        r.g(make, "make");
        r.g(model, "model");
        r.g(osv, "osv");
        r.g(os, "os");
        this.make = make;
        this.model = model;
        this.osv = osv;
        this.carrier = str;
        this.os = os;
        this.f41047w = i10;
        this.f41045h = i11;
        this.f41046ua = str2;
        this.ifa = str3;
        this.lmt = num;
        this.ext = cVar;
    }

    public /* synthetic */ f(String str, String str2, String str3, String str4, String str5, int i10, int i11, String str6, String str7, Integer num, c cVar, int i12, kotlin.jvm.internal.j jVar) {
        this(str, str2, str3, (i12 & 8) != 0 ? null : str4, str5, i10, i11, (i12 & 128) != 0 ? null : str6, (i12 & 256) != 0 ? null : str7, (i12 & 512) != 0 ? null : num, (i12 & 1024) != 0 ? null : cVar);
    }
}
