package com.vungle.ads.internal.model;

import com.box.androidsdk.content.models.BoxFile;
import com.facebook.spectrum.image.ImageSize;
import com.google.api.client.googleapis.media.MediaHttpDownloader;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.model.ConfigPayload;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.util.n;
import gl.a2;
import gl.f2;
import gl.i0;
import gl.p1;
import gl.q1;
import gl.r0;
import gl.v0;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.r;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.json.a0;
import kotlinx.serialization.json.u;
import kotlinx.serialization.json.v;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import xj.e0;
import yj.s;
/* compiled from: AdPayload.kt */
@cl.h
/* loaded from: classes5.dex */
public final class a {
    public static final e Companion = new e(null);
    public static final String FILE_SCHEME = "file://";
    public static final String INCENTIVIZED_BODY_TEXT = "INCENTIVIZED_BODY_TEXT";
    public static final String INCENTIVIZED_CLOSE_TEXT = "INCENTIVIZED_CLOSE_TEXT";
    public static final String INCENTIVIZED_CONTINUE_TEXT = "INCENTIVIZED_CONTINUE_TEXT";
    public static final String INCENTIVIZED_TITLE_TEXT = "INCENTIVIZED_TITLE_TEXT";
    public static final String KEY_TEMPLATE = "template";
    public static final String KEY_VM = "vmURL";
    public static final String TPAT_CLICK_COORDINATES_URLS = "video.clickCoordinates";
    private static final String UNKNOWN = "unknown";
    private com.vungle.ads.b adConfig;
    private final List<f> ads;
    private File assetDirectory;
    private boolean assetsFullyDownloaded;
    private final ConfigPayload config;
    private Map<String, String> incentivizedTextSettings;
    private n logEntry;
    private ConcurrentHashMap<String, String> mraidFiles;

    /* compiled from: AdPayload.kt */
    /* renamed from: com.vungle.ads.internal.model.a$a */
    /* loaded from: classes5.dex */
    public static final class C0472a implements i0<a> {
        public static final C0472a INSTANCE;
        public static final /* synthetic */ el.f descriptor;

        static {
            C0472a c0472a = new C0472a();
            INSTANCE = c0472a;
            q1 q1Var = new q1("com.vungle.ads.internal.model.AdPayload", c0472a, 5);
            q1Var.l("ads", true);
            q1Var.l("config", true);
            q1Var.l("mraidFiles", true);
            q1Var.l("incentivizedTextSettings", true);
            q1Var.l("assetsFullyDownloaded", true);
            descriptor = q1Var;
        }

        private C0472a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            pk.c b10 = g0.b(ConcurrentHashMap.class);
            f2 f2Var = f2.f43867a;
            return new cl.c[]{dl.a.s(new gl.f(f.C0477a.INSTANCE)), dl.a.s(ConfigPayload.a.INSTANCE), new cl.a(b10, null, new cl.c[]{f2Var, f2Var}), new v0(f2Var, f2Var), gl.i.f43886a};
        }

        @Override // cl.b
        public a deserialize(fl.e decoder) {
            Object obj;
            Object obj2;
            Object obj3;
            boolean z10;
            int i10;
            Object obj4;
            Object obj5;
            r.g(decoder, "decoder");
            el.f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            int i11 = 3;
            int i12 = 4;
            if (c10.n()) {
                obj = c10.D(descriptor2, 0, new gl.f(f.C0477a.INSTANCE), null);
                obj4 = c10.D(descriptor2, 1, ConfigPayload.a.INSTANCE, null);
                pk.c b10 = g0.b(ConcurrentHashMap.class);
                f2 f2Var = f2.f43867a;
                obj2 = c10.G(descriptor2, 2, new cl.a(b10, null, new cl.c[]{f2Var, f2Var}), null);
                obj3 = c10.G(descriptor2, 3, new v0(f2Var, f2Var), null);
                i10 = 31;
                z10 = c10.m(descriptor2, 4);
            } else {
                boolean z11 = true;
                boolean z12 = false;
                int i13 = 0;
                obj = null;
                Object obj6 = null;
                Object obj7 = null;
                Object obj8 = null;
                while (z11) {
                    int E = c10.E(descriptor2);
                    if (E == -1) {
                        z11 = false;
                    } else if (E != 0) {
                        if (E == 1) {
                            obj5 = null;
                            obj8 = c10.D(descriptor2, 1, ConfigPayload.a.INSTANCE, obj8);
                            i13 |= 2;
                        } else if (E == 2) {
                            pk.c b11 = g0.b(ConcurrentHashMap.class);
                            f2 f2Var2 = f2.f43867a;
                            obj5 = null;
                            obj6 = c10.G(descriptor2, 2, new cl.a(b11, null, new cl.c[]{f2Var2, f2Var2}), obj6);
                            i13 |= 4;
                        } else if (E == i11) {
                            f2 f2Var3 = f2.f43867a;
                            obj7 = c10.G(descriptor2, i11, new v0(f2Var3, f2Var3), obj7);
                            i13 |= 8;
                        } else if (E != i12) {
                            throw new UnknownFieldException(E);
                        } else {
                            z12 = c10.m(descriptor2, i12);
                            i13 |= 16;
                        }
                        i11 = 3;
                        i12 = 4;
                    } else {
                        obj = c10.D(descriptor2, 0, new gl.f(f.C0477a.INSTANCE), obj);
                        i13 |= 1;
                        i11 = 3;
                        i12 = 4;
                    }
                }
                obj2 = obj6;
                obj3 = obj7;
                z10 = z12;
                i10 = i13;
                obj4 = obj8;
            }
            c10.b(descriptor2);
            return new a(i10, (List) obj, (ConfigPayload) obj4, (ConcurrentHashMap) obj2, (Map) obj3, z10, null);
        }

        @Override // cl.c, cl.i, cl.b
        public el.f getDescriptor() {
            return descriptor;
        }

        @Override // cl.i
        public void serialize(fl.f encoder, a value) {
            r.g(encoder, "encoder");
            r.g(value, "value");
            el.f descriptor2 = getDescriptor();
            fl.d c10 = encoder.c(descriptor2);
            a.write$Self(value, c10, descriptor2);
            c10.b(descriptor2);
        }

        @Override // gl.i0
        public cl.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    /* compiled from: AdPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class b {
        public static final C0474b Companion = new C0474b(null);
        private final Integer height;
        private final Integer width;

        /* compiled from: AdPayload.kt */
        /* renamed from: com.vungle.ads.internal.model.a$b$a */
        /* loaded from: classes5.dex */
        public static final class C0473a implements i0<b> {
            public static final C0473a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                C0473a c0473a = new C0473a();
                INSTANCE = c0473a;
                q1 q1Var = new q1("com.vungle.ads.internal.model.AdPayload.AdSizeInfo", c0473a, 2);
                q1Var.l("w", true);
                q1Var.l("h", true);
                descriptor = q1Var;
            }

            private C0473a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                r0 r0Var = r0.f43954a;
                return new cl.c[]{dl.a.s(r0Var), dl.a.s(r0Var)};
            }

            @Override // cl.b
            public b deserialize(fl.e decoder) {
                Object obj;
                int i10;
                Object obj2;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                if (c10.n()) {
                    r0 r0Var = r0.f43954a;
                    obj2 = c10.D(descriptor2, 0, r0Var, null);
                    obj = c10.D(descriptor2, 1, r0Var, null);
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
                            obj3 = c10.D(descriptor2, 0, r0.f43954a, obj3);
                            i11 |= 1;
                        } else if (E != 1) {
                            throw new UnknownFieldException(E);
                        } else {
                            obj = c10.D(descriptor2, 1, r0.f43954a, obj);
                            i11 |= 2;
                        }
                    }
                    i10 = i11;
                    obj2 = obj3;
                }
                c10.b(descriptor2);
                return new b(i10, (Integer) obj2, (Integer) obj, (a2) null);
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

        /* compiled from: AdPayload.kt */
        /* renamed from: com.vungle.ads.internal.model.a$b$b */
        /* loaded from: classes5.dex */
        public static final class C0474b {
            private C0474b() {
            }

            public /* synthetic */ C0474b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<b> serializer() {
                return C0473a.INSTANCE;
            }
        }

        public b() {
            this((Integer) null, (Integer) null, 3, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ b copy$default(b bVar, Integer num, Integer num2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = bVar.width;
            }
            if ((i10 & 2) != 0) {
                num2 = bVar.height;
            }
            return bVar.copy(num, num2);
        }

        public static final void write$Self(b self, fl.d output, el.f serialDesc) {
            Integer num;
            boolean z10;
            Integer num2;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z11 = false;
            if (output.m(serialDesc, 0) || (num = self.width) == null || num.intValue() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, r0.f43954a, self.width);
            }
            if (output.m(serialDesc, 1) || (num2 = self.height) == null || num2.intValue() != 0) {
                z11 = true;
            }
            if (z11) {
                output.k(serialDesc, 1, r0.f43954a, self.height);
            }
        }

        public final Integer component1() {
            return this.width;
        }

        public final Integer component2() {
            return this.height;
        }

        public final b copy(Integer num, Integer num2) {
            return new b(num, num2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (r.b(this.width, bVar.width) && r.b(this.height, bVar.height)) {
                return true;
            }
            return false;
        }

        public final Integer getHeight() {
            return this.height;
        }

        public final Integer getWidth() {
            return this.width;
        }

        public int hashCode() {
            int hashCode;
            Integer num = this.width;
            int i10 = 0;
            if (num == null) {
                hashCode = 0;
            } else {
                hashCode = num.hashCode();
            }
            int i11 = hashCode * 31;
            Integer num2 = this.height;
            if (num2 != null) {
                i10 = num2.hashCode();
            }
            return i11 + i10;
        }

        public String toString() {
            return "AdSizeInfo(width=" + this.width + ", height=" + this.height + ')';
        }

        public b(Integer num, Integer num2) {
            this.width = num;
            this.height = num2;
        }

        public /* synthetic */ b(int i10, Integer num, Integer num2, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, C0473a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.width = 0;
            } else {
                this.width = num;
            }
            if ((i10 & 2) == 0) {
                this.height = 0;
            } else {
                this.height = num2;
            }
        }

        public /* synthetic */ b(Integer num, Integer num2, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? 0 : num, (i10 & 2) != 0 ? 0 : num2);
        }

        public static /* synthetic */ void getHeight$annotations() {
        }

        public static /* synthetic */ void getWidth$annotations() {
        }
    }

    /* compiled from: AdPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class c {
        public static final b Companion = new b(null);
        private final Boolean adLoadOptimizationEnabled;
        private final String adMarketId;
        private final b adSizeInfo;
        private final String adSource;
        private final String adType;
        private final String advAppId;
        private final Boolean clickCoordinatesEnabled;
        private final String creativeId;
        private final String deeplinkUrl;
        private final Integer errorCode;
        private final Integer expiry;

        /* renamed from: id */
        private final String f41042id;
        private final String info;
        private final Boolean isCacheableAssetsRequired;
        private final List<String> loadAdUrls;
        private final String mediationName;
        private final List<String> notification;
        private final Integer showClose;
        private final Integer showCloseIncentivized;
        private final Integer sleep;
        private final Boolean templateHeartbeatCheck;
        private final g templateSettings;
        private final String templateType;
        private final String templateURL;
        private final Map<String, List<String>> tpat;
        private final i viewAbility;
        private final String vmURL;
        private final String vmVersion;
        private final k webViewSettings;

        /* compiled from: AdPayload.kt */
        /* renamed from: com.vungle.ads.internal.model.a$c$a */
        /* loaded from: classes5.dex */
        public static final class C0475a implements i0<c> {
            public static final C0475a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                C0475a c0475a = new C0475a();
                INSTANCE = c0475a;
                q1 q1Var = new q1("com.vungle.ads.internal.model.AdPayload.AdUnit", c0475a, 29);
                q1Var.l("id", true);
                q1Var.l("ad_type", true);
                q1Var.l("ad_source", true);
                q1Var.l("expiry", true);
                q1Var.l("deeplink_url", true);
                q1Var.l("click_coordinates_enabled", true);
                q1Var.l("ad_load_optimization", true);
                q1Var.l("template_heartbeat_check", true);
                q1Var.l("mediation_name", true);
                q1Var.l("info", true);
                q1Var.l("sleep", true);
                q1Var.l(AuthenticationConstants.OAuth2.ERROR_CODE, true);
                q1Var.l("tpat", true);
                q1Var.l("vm_url", true);
                q1Var.l("vm_version", true);
                q1Var.l("ad_market_id", true);
                q1Var.l("notification", true);
                q1Var.l(com.vungle.ads.internal.e.LOAD_AD, true);
                q1Var.l("viewability", true);
                q1Var.l("template_url", true);
                q1Var.l("template_type", true);
                q1Var.l("template_settings", true);
                q1Var.l("creative_id", true);
                q1Var.l("app_id", true);
                q1Var.l("show_close", true);
                q1Var.l("show_close_incentivized", true);
                q1Var.l("ad_size", true);
                q1Var.l("cacheable_assets_required", true);
                q1Var.l("webview_settings", true);
                descriptor = q1Var;
            }

            private C0475a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                f2 f2Var = f2.f43867a;
                r0 r0Var = r0.f43954a;
                gl.i iVar = gl.i.f43886a;
                return new cl.c[]{dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(r0Var), dl.a.s(f2Var), dl.a.s(iVar), dl.a.s(iVar), dl.a.s(iVar), dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(r0Var), dl.a.s(r0Var), dl.a.s(h.INSTANCE), dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(new gl.f(f2Var)), dl.a.s(new gl.f(f2Var)), dl.a.s(i.C0479a.INSTANCE), dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(g.C0478a.INSTANCE), dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(r0Var), dl.a.s(r0Var), dl.a.s(b.C0473a.INSTANCE), dl.a.s(iVar), dl.a.s(k.C0481a.INSTANCE)};
            }

            @Override // cl.b
            public c deserialize(fl.e decoder) {
                Object obj;
                Object obj2;
                Object obj3;
                k kVar;
                String str;
                String str2;
                String str3;
                Integer num;
                String str4;
                Object obj4;
                Object obj5;
                Object obj6;
                int i10;
                String str5;
                Object obj7;
                Object obj8;
                Integer num2;
                Boolean bool;
                Boolean bool2;
                Object obj9;
                Object obj10;
                Integer num3;
                Object obj11;
                List list;
                List list2;
                String str6;
                String str7;
                Map map;
                Integer num4;
                Object obj12;
                Object obj13;
                Object obj14;
                List list3;
                Object obj15;
                Object obj16;
                Integer num5;
                String str8;
                Boolean bool3;
                Boolean bool4;
                Object obj17;
                String str9;
                Object obj18;
                Integer num6;
                Integer num7;
                Map map2;
                String str10;
                String str11;
                String str12;
                List list4;
                Object obj19;
                List list5;
                int i11;
                List list6;
                int i12;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                if (c10.n()) {
                    f2 f2Var = f2.f43867a;
                    obj4 = c10.D(descriptor2, 0, f2Var, null);
                    obj7 = c10.D(descriptor2, 1, f2Var, null);
                    obj8 = c10.D(descriptor2, 2, f2Var, null);
                    r0 r0Var = r0.f43954a;
                    Object D = c10.D(descriptor2, 3, r0Var, null);
                    Object D2 = c10.D(descriptor2, 4, f2Var, null);
                    gl.i iVar = gl.i.f43886a;
                    Object D3 = c10.D(descriptor2, 5, iVar, null);
                    Object D4 = c10.D(descriptor2, 6, iVar, null);
                    obj9 = c10.D(descriptor2, 7, iVar, null);
                    Object D5 = c10.D(descriptor2, 8, f2Var, null);
                    obj12 = c10.D(descriptor2, 9, f2Var, null);
                    Object D6 = c10.D(descriptor2, 10, r0Var, null);
                    num4 = c10.D(descriptor2, 11, r0Var, null);
                    Object D7 = c10.D(descriptor2, 12, h.INSTANCE, null);
                    Object D8 = c10.D(descriptor2, 13, f2Var, null);
                    map = D7;
                    str7 = c10.D(descriptor2, 14, f2Var, null);
                    str6 = c10.D(descriptor2, 15, f2Var, null);
                    str4 = D8;
                    list2 = c10.D(descriptor2, 16, new gl.f(f2Var), null);
                    list = c10.D(descriptor2, 17, new gl.f(f2Var), null);
                    Object D9 = c10.D(descriptor2, 18, i.C0479a.INSTANCE, null);
                    Object D10 = c10.D(descriptor2, 19, f2Var, null);
                    obj6 = D9;
                    Object D11 = c10.D(descriptor2, 20, f2Var, null);
                    obj5 = D10;
                    Object D12 = c10.D(descriptor2, 21, g.C0478a.INSTANCE, null);
                    Object D13 = c10.D(descriptor2, 22, f2Var, null);
                    obj11 = D12;
                    Object D14 = c10.D(descriptor2, 23, f2Var, null);
                    Object D15 = c10.D(descriptor2, 24, r0Var, null);
                    num3 = c10.D(descriptor2, 25, r0Var, null);
                    Object D16 = c10.D(descriptor2, 26, b.C0473a.INSTANCE, null);
                    obj3 = c10.D(descriptor2, 27, iVar, null);
                    obj10 = D16;
                    kVar = c10.D(descriptor2, 28, k.C0481a.INSTANCE, null);
                    str3 = D5;
                    i10 = 536870911;
                    bool2 = D4;
                    num = D6;
                    str5 = D14;
                    obj2 = D15;
                    str = D13;
                    str2 = D2;
                    bool = D3;
                    num2 = D;
                    obj = D11;
                } else {
                    boolean z10 = true;
                    Object obj20 = null;
                    Object obj21 = null;
                    Object obj22 = null;
                    obj = null;
                    obj2 = null;
                    Object obj23 = null;
                    List list7 = null;
                    obj3 = null;
                    kVar = null;
                    Integer num8 = null;
                    String str13 = null;
                    str = null;
                    Object obj24 = null;
                    Object obj25 = null;
                    Object obj26 = null;
                    Integer num9 = null;
                    String str14 = null;
                    Boolean bool5 = null;
                    Boolean bool6 = null;
                    Object obj27 = null;
                    String str15 = null;
                    Object obj28 = null;
                    Integer num10 = null;
                    Integer num11 = null;
                    Map map3 = null;
                    String str16 = null;
                    String str17 = null;
                    String str18 = null;
                    int i13 = 0;
                    List list8 = null;
                    while (z10) {
                        List list9 = list8;
                        int E = c10.E(descriptor2);
                        switch (E) {
                            case -1:
                                obj13 = obj20;
                                obj14 = obj21;
                                list3 = list7;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                e0 e0Var = e0.f54843a;
                                z10 = false;
                                list7 = list3;
                                obj19 = obj13;
                                obj20 = obj19;
                                obj21 = obj14;
                                list8 = list4;
                                str18 = str12;
                                str17 = str11;
                                str16 = str10;
                                map3 = map2;
                                num11 = num7;
                                obj25 = obj15;
                                obj26 = obj16;
                                num9 = num5;
                                str14 = str8;
                                bool5 = bool3;
                                bool6 = bool4;
                                obj27 = obj17;
                                str15 = str9;
                                obj28 = obj18;
                                num10 = num6;
                            case 0:
                                obj13 = obj20;
                                obj14 = obj21;
                                list3 = list7;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                obj15 = obj25;
                                Object D17 = c10.D(descriptor2, 0, f2.f43867a, obj24);
                                i13 |= 1;
                                e0 e0Var2 = e0.f54843a;
                                obj24 = D17;
                                list7 = list3;
                                obj19 = obj13;
                                obj20 = obj19;
                                obj21 = obj14;
                                list8 = list4;
                                str18 = str12;
                                str17 = str11;
                                str16 = str10;
                                map3 = map2;
                                num11 = num7;
                                obj25 = obj15;
                                obj26 = obj16;
                                num9 = num5;
                                str14 = str8;
                                bool5 = bool3;
                                bool6 = bool4;
                                obj27 = obj17;
                                str15 = str9;
                                obj28 = obj18;
                                num10 = num6;
                            case 1:
                                Object obj29 = obj20;
                                obj14 = obj21;
                                List list10 = list7;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                obj16 = obj26;
                                Object D18 = c10.D(descriptor2, 1, f2.f43867a, obj25);
                                i13 |= 2;
                                e0 e0Var3 = e0.f54843a;
                                obj19 = obj29;
                                obj15 = D18;
                                list7 = list10;
                                break;
                            case 2:
                                obj13 = obj20;
                                obj14 = obj21;
                                List list11 = list7;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                num5 = num9;
                                Object D19 = c10.D(descriptor2, 2, f2.f43867a, obj26);
                                i13 |= 4;
                                e0 e0Var4 = e0.f54843a;
                                obj16 = D19;
                                list7 = list11;
                                obj15 = obj25;
                                obj19 = obj13;
                                obj20 = obj19;
                                obj21 = obj14;
                                list8 = list4;
                                str18 = str12;
                                str17 = str11;
                                str16 = str10;
                                map3 = map2;
                                num11 = num7;
                                obj25 = obj15;
                                obj26 = obj16;
                                num9 = num5;
                                str14 = str8;
                                bool5 = bool3;
                                bool6 = bool4;
                                obj27 = obj17;
                                str15 = str9;
                                obj28 = obj18;
                                num10 = num6;
                            case 3:
                                Object obj30 = obj20;
                                obj14 = obj21;
                                List list12 = list7;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                str8 = str14;
                                Object D20 = c10.D(descriptor2, 3, r0.f43954a, num9);
                                i13 |= 8;
                                e0 e0Var5 = e0.f54843a;
                                obj19 = obj30;
                                num5 = D20;
                                list7 = list12;
                                obj15 = obj25;
                                obj16 = obj26;
                                break;
                            case 4:
                                obj13 = obj20;
                                obj14 = obj21;
                                List list13 = list7;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                bool3 = bool5;
                                Object D21 = c10.D(descriptor2, 4, f2.f43867a, str14);
                                i13 |= 16;
                                e0 e0Var6 = e0.f54843a;
                                str8 = D21;
                                list7 = list13;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                obj19 = obj13;
                                obj20 = obj19;
                                obj21 = obj14;
                                list8 = list4;
                                str18 = str12;
                                str17 = str11;
                                str16 = str10;
                                map3 = map2;
                                num11 = num7;
                                obj25 = obj15;
                                obj26 = obj16;
                                num9 = num5;
                                str14 = str8;
                                bool5 = bool3;
                                bool6 = bool4;
                                obj27 = obj17;
                                str15 = str9;
                                obj28 = obj18;
                                num10 = num6;
                            case 5:
                                Object obj31 = obj20;
                                obj14 = obj21;
                                List list14 = list7;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                bool4 = bool6;
                                Object D22 = c10.D(descriptor2, 5, gl.i.f43886a, bool5);
                                i13 |= 32;
                                e0 e0Var7 = e0.f54843a;
                                obj19 = obj31;
                                bool3 = D22;
                                list7 = list14;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                break;
                            case 6:
                                obj13 = obj20;
                                obj14 = obj21;
                                List list15 = list7;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                obj17 = obj27;
                                Object D23 = c10.D(descriptor2, 6, gl.i.f43886a, bool6);
                                i13 |= 64;
                                e0 e0Var8 = e0.f54843a;
                                bool4 = D23;
                                list7 = list15;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                obj19 = obj13;
                                obj20 = obj19;
                                obj21 = obj14;
                                list8 = list4;
                                str18 = str12;
                                str17 = str11;
                                str16 = str10;
                                map3 = map2;
                                num11 = num7;
                                obj25 = obj15;
                                obj26 = obj16;
                                num9 = num5;
                                str14 = str8;
                                bool5 = bool3;
                                bool6 = bool4;
                                obj27 = obj17;
                                str15 = str9;
                                obj28 = obj18;
                                num10 = num6;
                            case 7:
                                Object obj32 = obj20;
                                obj14 = obj21;
                                List list16 = list7;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                str9 = str15;
                                Object D24 = c10.D(descriptor2, 7, gl.i.f43886a, obj27);
                                i13 |= 128;
                                e0 e0Var9 = e0.f54843a;
                                obj19 = obj32;
                                obj17 = D24;
                                list7 = list16;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                break;
                            case 8:
                                obj13 = obj20;
                                obj14 = obj21;
                                List list17 = list7;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                obj18 = obj28;
                                Object D25 = c10.D(descriptor2, 8, f2.f43867a, str15);
                                i13 |= 256;
                                e0 e0Var10 = e0.f54843a;
                                str9 = D25;
                                list7 = list17;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                obj19 = obj13;
                                obj20 = obj19;
                                obj21 = obj14;
                                list8 = list4;
                                str18 = str12;
                                str17 = str11;
                                str16 = str10;
                                map3 = map2;
                                num11 = num7;
                                obj25 = obj15;
                                obj26 = obj16;
                                num9 = num5;
                                str14 = str8;
                                bool5 = bool3;
                                bool6 = bool4;
                                obj27 = obj17;
                                str15 = str9;
                                obj28 = obj18;
                                num10 = num6;
                            case 9:
                                Object obj33 = obj20;
                                obj14 = obj21;
                                List list18 = list7;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                num6 = num10;
                                Object D26 = c10.D(descriptor2, 9, f2.f43867a, obj28);
                                i13 |= 512;
                                e0 e0Var11 = e0.f54843a;
                                obj19 = obj33;
                                obj18 = D26;
                                list7 = list18;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                break;
                            case 10:
                                obj13 = obj20;
                                obj14 = obj21;
                                List list19 = list7;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                num7 = num11;
                                Object D27 = c10.D(descriptor2, 10, r0.f43954a, num10);
                                i13 |= 1024;
                                e0 e0Var12 = e0.f54843a;
                                num6 = D27;
                                list7 = list19;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                obj19 = obj13;
                                obj20 = obj19;
                                obj21 = obj14;
                                list8 = list4;
                                str18 = str12;
                                str17 = str11;
                                str16 = str10;
                                map3 = map2;
                                num11 = num7;
                                obj25 = obj15;
                                obj26 = obj16;
                                num9 = num5;
                                str14 = str8;
                                bool5 = bool3;
                                bool6 = bool4;
                                obj27 = obj17;
                                str15 = str9;
                                obj28 = obj18;
                                num10 = num6;
                            case 11:
                                Object obj34 = obj20;
                                obj14 = obj21;
                                List list20 = list7;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                map2 = map3;
                                Object D28 = c10.D(descriptor2, 11, r0.f43954a, num11);
                                i13 |= 2048;
                                e0 e0Var13 = e0.f54843a;
                                obj19 = obj34;
                                num7 = D28;
                                list7 = list20;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                break;
                            case 12:
                                obj13 = obj20;
                                obj14 = obj21;
                                List list21 = list7;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                str10 = str16;
                                Object D29 = c10.D(descriptor2, 12, h.INSTANCE, map3);
                                i13 |= 4096;
                                e0 e0Var14 = e0.f54843a;
                                map2 = D29;
                                list7 = list21;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                obj19 = obj13;
                                obj20 = obj19;
                                obj21 = obj14;
                                list8 = list4;
                                str18 = str12;
                                str17 = str11;
                                str16 = str10;
                                map3 = map2;
                                num11 = num7;
                                obj25 = obj15;
                                obj26 = obj16;
                                num9 = num5;
                                str14 = str8;
                                bool5 = bool3;
                                bool6 = bool4;
                                obj27 = obj17;
                                str15 = str9;
                                obj28 = obj18;
                                num10 = num6;
                            case 13:
                                Object obj35 = obj20;
                                obj14 = obj21;
                                List list22 = list7;
                                str12 = str18;
                                list4 = list9;
                                str11 = str17;
                                Object D30 = c10.D(descriptor2, 13, f2.f43867a, str16);
                                i13 |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
                                e0 e0Var15 = e0.f54843a;
                                obj19 = obj35;
                                str10 = D30;
                                list7 = list22;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                break;
                            case 14:
                                obj13 = obj20;
                                obj14 = obj21;
                                List list23 = list7;
                                list4 = list9;
                                str12 = str18;
                                Object D31 = c10.D(descriptor2, 14, f2.f43867a, str17);
                                i13 |= Http2.INITIAL_MAX_FRAME_SIZE;
                                e0 e0Var16 = e0.f54843a;
                                str11 = D31;
                                list7 = list23;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                obj19 = obj13;
                                obj20 = obj19;
                                obj21 = obj14;
                                list8 = list4;
                                str18 = str12;
                                str17 = str11;
                                str16 = str10;
                                map3 = map2;
                                num11 = num7;
                                obj25 = obj15;
                                obj26 = obj16;
                                num9 = num5;
                                str14 = str8;
                                bool5 = bool3;
                                bool6 = bool4;
                                obj27 = obj17;
                                str15 = str9;
                                obj28 = obj18;
                                num10 = num6;
                            case 15:
                                Object obj36 = obj20;
                                obj14 = obj21;
                                List list24 = list7;
                                list4 = list9;
                                Object D32 = c10.D(descriptor2, 15, f2.f43867a, str18);
                                i13 |= 32768;
                                e0 e0Var17 = e0.f54843a;
                                obj19 = obj36;
                                str12 = D32;
                                list7 = list24;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                break;
                            case 16:
                                obj13 = obj20;
                                obj14 = obj21;
                                List list25 = list7;
                                Object D33 = c10.D(descriptor2, 16, new gl.f(f2.f43867a), list9);
                                i13 |= ImageSize.MAX_IMAGE_SIDE_DIMENSION;
                                e0 e0Var18 = e0.f54843a;
                                list4 = D33;
                                list7 = list25;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                obj19 = obj13;
                                obj20 = obj19;
                                obj21 = obj14;
                                list8 = list4;
                                str18 = str12;
                                str17 = str11;
                                str16 = str10;
                                map3 = map2;
                                num11 = num7;
                                obj25 = obj15;
                                obj26 = obj16;
                                num9 = num5;
                                str14 = str8;
                                bool5 = bool3;
                                bool6 = bool4;
                                obj27 = obj17;
                                str15 = str9;
                                obj28 = obj18;
                                num10 = num6;
                            case 17:
                                Object obj37 = obj20;
                                obj14 = obj21;
                                Object D34 = c10.D(descriptor2, 17, new gl.f(f2.f43867a), list7);
                                i13 |= 131072;
                                e0 e0Var19 = e0.f54843a;
                                obj19 = obj37;
                                list7 = D34;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                break;
                            case 18:
                                obj13 = obj20;
                                list5 = list7;
                                obj23 = c10.D(descriptor2, 18, i.C0479a.INSTANCE, obj23);
                                i11 = MediaHttpUploader.MINIMUM_CHUNK_SIZE;
                                i13 |= i11;
                                e0 e0Var20 = e0.f54843a;
                                obj14 = obj21;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                list7 = list5;
                                obj19 = obj13;
                                obj20 = obj19;
                                obj21 = obj14;
                                list8 = list4;
                                str18 = str12;
                                str17 = str11;
                                str16 = str10;
                                map3 = map2;
                                num11 = num7;
                                obj25 = obj15;
                                obj26 = obj16;
                                num9 = num5;
                                str14 = str8;
                                bool5 = bool3;
                                bool6 = bool4;
                                obj27 = obj17;
                                str15 = str9;
                                obj28 = obj18;
                                num10 = num6;
                            case 19:
                                list5 = list7;
                                obj13 = obj20;
                                obj22 = c10.D(descriptor2, 19, f2.f43867a, obj22);
                                i11 = 524288;
                                i13 |= i11;
                                e0 e0Var202 = e0.f54843a;
                                obj14 = obj21;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                list7 = list5;
                                obj19 = obj13;
                                obj20 = obj19;
                                obj21 = obj14;
                                list8 = list4;
                                str18 = str12;
                                str17 = str11;
                                str16 = str10;
                                map3 = map2;
                                num11 = num7;
                                obj25 = obj15;
                                obj26 = obj16;
                                num9 = num5;
                                str14 = str8;
                                bool5 = bool3;
                                bool6 = bool4;
                                obj27 = obj17;
                                str15 = str9;
                                obj28 = obj18;
                                num10 = num6;
                            case 20:
                                List list26 = list7;
                                obj = c10.D(descriptor2, 20, f2.f43867a, obj);
                                i13 |= 1048576;
                                e0 e0Var21 = e0.f54843a;
                                obj14 = obj21;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                list7 = list26;
                                obj19 = obj20;
                                break;
                            case 21:
                                list6 = list7;
                                obj21 = c10.D(descriptor2, 21, g.C0478a.INSTANCE, obj21);
                                i12 = 2097152;
                                i13 |= i12;
                                e0 e0Var22 = e0.f54843a;
                                obj14 = obj21;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                list7 = list6;
                                obj19 = obj20;
                                break;
                            case 22:
                                list6 = list7;
                                Object D35 = c10.D(descriptor2, 22, f2.f43867a, str);
                                i13 |= 4194304;
                                e0 e0Var23 = e0.f54843a;
                                obj14 = obj21;
                                str = D35;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                list7 = list6;
                                obj19 = obj20;
                                break;
                            case 23:
                                list6 = list7;
                                Object D36 = c10.D(descriptor2, 23, f2.f43867a, str13);
                                i13 |= 8388608;
                                e0 e0Var24 = e0.f54843a;
                                obj14 = obj21;
                                str13 = D36;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                list7 = list6;
                                obj19 = obj20;
                                break;
                            case 24:
                                list6 = list7;
                                obj2 = c10.D(descriptor2, 24, r0.f43954a, obj2);
                                i12 = Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
                                i13 |= i12;
                                e0 e0Var222 = e0.f54843a;
                                obj14 = obj21;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                list7 = list6;
                                obj19 = obj20;
                                break;
                            case 25:
                                list6 = list7;
                                Object D37 = c10.D(descriptor2, 25, r0.f43954a, num8);
                                i13 |= MediaHttpDownloader.MAXIMUM_CHUNK_SIZE;
                                e0 e0Var25 = e0.f54843a;
                                obj14 = obj21;
                                num8 = D37;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                list7 = list6;
                                obj19 = obj20;
                                break;
                            case 26:
                                list6 = list7;
                                obj20 = c10.D(descriptor2, 26, b.C0473a.INSTANCE, obj20);
                                i12 = 67108864;
                                i13 |= i12;
                                e0 e0Var2222 = e0.f54843a;
                                obj14 = obj21;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                list7 = list6;
                                obj19 = obj20;
                                break;
                            case 27:
                                list6 = list7;
                                Object D38 = c10.D(descriptor2, 27, gl.i.f43886a, obj3);
                                i13 |= 134217728;
                                e0 e0Var26 = e0.f54843a;
                                obj14 = obj21;
                                obj3 = D38;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                list7 = list6;
                                obj19 = obj20;
                                break;
                            case 28:
                                list6 = list7;
                                Object D39 = c10.D(descriptor2, 28, k.C0481a.INSTANCE, kVar);
                                i13 |= 268435456;
                                e0 e0Var27 = e0.f54843a;
                                obj14 = obj21;
                                kVar = D39;
                                obj15 = obj25;
                                obj16 = obj26;
                                num5 = num9;
                                str8 = str14;
                                bool3 = bool5;
                                bool4 = bool6;
                                obj17 = obj27;
                                str9 = str15;
                                obj18 = obj28;
                                num6 = num10;
                                num7 = num11;
                                map2 = map3;
                                str10 = str16;
                                str11 = str17;
                                str12 = str18;
                                list4 = list9;
                                list7 = list6;
                                obj19 = obj20;
                                break;
                            default:
                                throw new UnknownFieldException(E);
                        }
                        obj20 = obj19;
                        obj21 = obj14;
                        list8 = list4;
                        str18 = str12;
                        str17 = str11;
                        str16 = str10;
                        map3 = map2;
                        num11 = num7;
                        obj25 = obj15;
                        obj26 = obj16;
                        num9 = num5;
                        str14 = str8;
                        bool5 = bool3;
                        bool6 = bool4;
                        obj27 = obj17;
                        str15 = str9;
                        obj28 = obj18;
                        num10 = num6;
                    }
                    Object obj38 = obj20;
                    Object obj39 = obj21;
                    List list27 = list7;
                    List list28 = list8;
                    Object obj40 = obj25;
                    str2 = str14;
                    str3 = str15;
                    num = num10;
                    str4 = str16;
                    obj4 = obj24;
                    obj5 = obj22;
                    obj6 = obj23;
                    i10 = i13;
                    str5 = str13;
                    obj7 = obj40;
                    obj8 = obj26;
                    num2 = num9;
                    bool = bool5;
                    bool2 = bool6;
                    obj9 = obj27;
                    obj10 = obj38;
                    num3 = num8;
                    obj11 = obj39;
                    list = list27;
                    list2 = list28;
                    str6 = str18;
                    str7 = str17;
                    map = map3;
                    num4 = num11;
                    obj12 = obj28;
                }
                c10.b(descriptor2);
                return new c(i10, (String) obj4, (String) obj7, (String) obj8, num2, str2, bool, bool2, (Boolean) obj9, str3, (String) obj12, num, num4, map, str4, str7, str6, list2, list, (i) obj6, (String) obj5, (String) obj, (g) obj11, str, str5, (Integer) obj2, num3, (b) obj10, (Boolean) obj3, kVar, (a2) null);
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

        /* compiled from: AdPayload.kt */
        /* loaded from: classes5.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<c> serializer() {
                return C0475a.INSTANCE;
            }
        }

        public c() {
            this((String) null, (String) null, (String) null, (Integer) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Integer) null, (Integer) null, (Map) null, (String) null, (String) null, (String) null, (List) null, (List) null, (i) null, (String) null, (String) null, (g) null, (String) null, (String) null, (Integer) null, (Integer) null, (b) null, (Boolean) null, (k) null, 536870911, (kotlin.jvm.internal.j) null);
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
            boolean z30;
            boolean z31;
            boolean z32;
            boolean z33;
            Integer num;
            boolean z34;
            Integer num2;
            boolean z35;
            boolean z36;
            boolean z37;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z38 = false;
            if (output.m(serialDesc, 0) || self.f41042id != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, f2.f43867a, self.f41042id);
            }
            if (output.m(serialDesc, 1) || self.adType != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                output.k(serialDesc, 1, f2.f43867a, self.adType);
            }
            if (output.m(serialDesc, 2) || self.adSource != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                output.k(serialDesc, 2, f2.f43867a, self.adSource);
            }
            if (output.m(serialDesc, 3) || self.expiry != null) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z13) {
                output.k(serialDesc, 3, r0.f43954a, self.expiry);
            }
            if (output.m(serialDesc, 4) || self.deeplinkUrl != null) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z14) {
                output.k(serialDesc, 4, f2.f43867a, self.deeplinkUrl);
            }
            if (output.m(serialDesc, 5) || self.clickCoordinatesEnabled != null) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (z15) {
                output.k(serialDesc, 5, gl.i.f43886a, self.clickCoordinatesEnabled);
            }
            if (output.m(serialDesc, 6) || self.adLoadOptimizationEnabled != null) {
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                output.k(serialDesc, 6, gl.i.f43886a, self.adLoadOptimizationEnabled);
            }
            if (output.m(serialDesc, 7) || self.templateHeartbeatCheck != null) {
                z17 = true;
            } else {
                z17 = false;
            }
            if (z17) {
                output.k(serialDesc, 7, gl.i.f43886a, self.templateHeartbeatCheck);
            }
            if (output.m(serialDesc, 8) || self.mediationName != null) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (z18) {
                output.k(serialDesc, 8, f2.f43867a, self.mediationName);
            }
            if (output.m(serialDesc, 9) || self.info != null) {
                z19 = true;
            } else {
                z19 = false;
            }
            if (z19) {
                output.k(serialDesc, 9, f2.f43867a, self.info);
            }
            if (output.m(serialDesc, 10) || self.sleep != null) {
                z20 = true;
            } else {
                z20 = false;
            }
            if (z20) {
                output.k(serialDesc, 10, r0.f43954a, self.sleep);
            }
            if (output.m(serialDesc, 11) || self.errorCode != null) {
                z21 = true;
            } else {
                z21 = false;
            }
            if (z21) {
                output.k(serialDesc, 11, r0.f43954a, self.errorCode);
            }
            if (output.m(serialDesc, 12) || self.tpat != null) {
                z22 = true;
            } else {
                z22 = false;
            }
            if (z22) {
                output.k(serialDesc, 12, h.INSTANCE, self.tpat);
            }
            if (output.m(serialDesc, 13) || self.vmURL != null) {
                z23 = true;
            } else {
                z23 = false;
            }
            if (z23) {
                output.k(serialDesc, 13, f2.f43867a, self.vmURL);
            }
            if (output.m(serialDesc, 14) || self.vmVersion != null) {
                z24 = true;
            } else {
                z24 = false;
            }
            if (z24) {
                output.k(serialDesc, 14, f2.f43867a, self.vmVersion);
            }
            if (output.m(serialDesc, 15) || self.adMarketId != null) {
                z25 = true;
            } else {
                z25 = false;
            }
            if (z25) {
                output.k(serialDesc, 15, f2.f43867a, self.adMarketId);
            }
            if (output.m(serialDesc, 16) || self.notification != null) {
                z26 = true;
            } else {
                z26 = false;
            }
            if (z26) {
                output.k(serialDesc, 16, new gl.f(f2.f43867a), self.notification);
            }
            if (output.m(serialDesc, 17) || self.loadAdUrls != null) {
                z27 = true;
            } else {
                z27 = false;
            }
            if (z27) {
                output.k(serialDesc, 17, new gl.f(f2.f43867a), self.loadAdUrls);
            }
            if (output.m(serialDesc, 18) || self.viewAbility != null) {
                z28 = true;
            } else {
                z28 = false;
            }
            if (z28) {
                output.k(serialDesc, 18, i.C0479a.INSTANCE, self.viewAbility);
            }
            if (output.m(serialDesc, 19) || self.templateURL != null) {
                z29 = true;
            } else {
                z29 = false;
            }
            if (z29) {
                output.k(serialDesc, 19, f2.f43867a, self.templateURL);
            }
            if (output.m(serialDesc, 20) || self.templateType != null) {
                z30 = true;
            } else {
                z30 = false;
            }
            if (z30) {
                output.k(serialDesc, 20, f2.f43867a, self.templateType);
            }
            if (output.m(serialDesc, 21) || self.templateSettings != null) {
                z31 = true;
            } else {
                z31 = false;
            }
            if (z31) {
                output.k(serialDesc, 21, g.C0478a.INSTANCE, self.templateSettings);
            }
            if (output.m(serialDesc, 22) || self.creativeId != null) {
                z32 = true;
            } else {
                z32 = false;
            }
            if (z32) {
                output.k(serialDesc, 22, f2.f43867a, self.creativeId);
            }
            if (output.m(serialDesc, 23) || self.advAppId != null) {
                z33 = true;
            } else {
                z33 = false;
            }
            if (z33) {
                output.k(serialDesc, 23, f2.f43867a, self.advAppId);
            }
            if (output.m(serialDesc, 24) || (num = self.showClose) == null || num.intValue() != 0) {
                z34 = true;
            } else {
                z34 = false;
            }
            if (z34) {
                output.k(serialDesc, 24, r0.f43954a, self.showClose);
            }
            if (output.m(serialDesc, 25) || (num2 = self.showCloseIncentivized) == null || num2.intValue() != 0) {
                z35 = true;
            } else {
                z35 = false;
            }
            if (z35) {
                output.k(serialDesc, 25, r0.f43954a, self.showCloseIncentivized);
            }
            if (output.m(serialDesc, 26) || self.adSizeInfo != null) {
                z36 = true;
            } else {
                z36 = false;
            }
            if (z36) {
                output.k(serialDesc, 26, b.C0473a.INSTANCE, self.adSizeInfo);
            }
            if (output.m(serialDesc, 27) || self.isCacheableAssetsRequired != null) {
                z37 = true;
            } else {
                z37 = false;
            }
            if (z37) {
                output.k(serialDesc, 27, gl.i.f43886a, self.isCacheableAssetsRequired);
            }
            if (output.m(serialDesc, 28) || self.webViewSettings != null) {
                z38 = true;
            }
            if (z38) {
                output.k(serialDesc, 28, k.C0481a.INSTANCE, self.webViewSettings);
            }
        }

        public final String component1() {
            return this.f41042id;
        }

        public final String component10() {
            return this.info;
        }

        public final Integer component11() {
            return this.sleep;
        }

        public final Integer component12() {
            return this.errorCode;
        }

        public final Map<String, List<String>> component13() {
            return this.tpat;
        }

        public final String component14() {
            return this.vmURL;
        }

        public final String component15() {
            return this.vmVersion;
        }

        public final String component16() {
            return this.adMarketId;
        }

        public final List<String> component17() {
            return this.notification;
        }

        public final List<String> component18() {
            return this.loadAdUrls;
        }

        public final i component19() {
            return this.viewAbility;
        }

        public final String component2() {
            return this.adType;
        }

        public final String component20() {
            return this.templateURL;
        }

        public final String component21() {
            return this.templateType;
        }

        public final g component22() {
            return this.templateSettings;
        }

        public final String component23() {
            return this.creativeId;
        }

        public final String component24() {
            return this.advAppId;
        }

        public final Integer component25() {
            return this.showClose;
        }

        public final Integer component26() {
            return this.showCloseIncentivized;
        }

        public final b component27() {
            return this.adSizeInfo;
        }

        public final Boolean component28() {
            return this.isCacheableAssetsRequired;
        }

        public final k component29() {
            return this.webViewSettings;
        }

        public final String component3() {
            return this.adSource;
        }

        public final Integer component4() {
            return this.expiry;
        }

        public final String component5() {
            return this.deeplinkUrl;
        }

        public final Boolean component6() {
            return this.clickCoordinatesEnabled;
        }

        public final Boolean component7() {
            return this.adLoadOptimizationEnabled;
        }

        public final Boolean component8() {
            return this.templateHeartbeatCheck;
        }

        public final String component9() {
            return this.mediationName;
        }

        public final c copy(String str, String str2, String str3, Integer num, String str4, Boolean bool, Boolean bool2, Boolean bool3, String str5, String str6, Integer num2, Integer num3, Map<String, ? extends List<String>> map, String str7, String str8, String str9, List<String> list, List<String> list2, i iVar, String str10, String str11, g gVar, String str12, String str13, Integer num4, Integer num5, b bVar, Boolean bool4, k kVar) {
            return new c(str, str2, str3, num, str4, bool, bool2, bool3, str5, str6, num2, num3, map, str7, str8, str9, list, list2, iVar, str10, str11, gVar, str12, str13, num4, num5, bVar, bool4, kVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (r.b(this.f41042id, cVar.f41042id) && r.b(this.adType, cVar.adType) && r.b(this.adSource, cVar.adSource) && r.b(this.expiry, cVar.expiry) && r.b(this.deeplinkUrl, cVar.deeplinkUrl) && r.b(this.clickCoordinatesEnabled, cVar.clickCoordinatesEnabled) && r.b(this.adLoadOptimizationEnabled, cVar.adLoadOptimizationEnabled) && r.b(this.templateHeartbeatCheck, cVar.templateHeartbeatCheck) && r.b(this.mediationName, cVar.mediationName) && r.b(this.info, cVar.info) && r.b(this.sleep, cVar.sleep) && r.b(this.errorCode, cVar.errorCode) && r.b(this.tpat, cVar.tpat) && r.b(this.vmURL, cVar.vmURL) && r.b(this.vmVersion, cVar.vmVersion) && r.b(this.adMarketId, cVar.adMarketId) && r.b(this.notification, cVar.notification) && r.b(this.loadAdUrls, cVar.loadAdUrls) && r.b(this.viewAbility, cVar.viewAbility) && r.b(this.templateURL, cVar.templateURL) && r.b(this.templateType, cVar.templateType) && r.b(this.templateSettings, cVar.templateSettings) && r.b(this.creativeId, cVar.creativeId) && r.b(this.advAppId, cVar.advAppId) && r.b(this.showClose, cVar.showClose) && r.b(this.showCloseIncentivized, cVar.showCloseIncentivized) && r.b(this.adSizeInfo, cVar.adSizeInfo) && r.b(this.isCacheableAssetsRequired, cVar.isCacheableAssetsRequired) && r.b(this.webViewSettings, cVar.webViewSettings)) {
                return true;
            }
            return false;
        }

        public final Boolean getAdLoadOptimizationEnabled() {
            return this.adLoadOptimizationEnabled;
        }

        public final String getAdMarketId() {
            return this.adMarketId;
        }

        public final b getAdSizeInfo() {
            return this.adSizeInfo;
        }

        public final String getAdSource() {
            return this.adSource;
        }

        public final String getAdType() {
            return this.adType;
        }

        public final String getAdvAppId() {
            return this.advAppId;
        }

        public final Boolean getClickCoordinatesEnabled() {
            return this.clickCoordinatesEnabled;
        }

        public final String getCreativeId() {
            return this.creativeId;
        }

        public final String getDeeplinkUrl() {
            return this.deeplinkUrl;
        }

        public final Integer getErrorCode() {
            return this.errorCode;
        }

        public final Integer getExpiry() {
            return this.expiry;
        }

        public final String getId() {
            return this.f41042id;
        }

        public final String getInfo() {
            return this.info;
        }

        public final List<String> getLoadAdUrls() {
            return this.loadAdUrls;
        }

        public final String getMediationName() {
            return this.mediationName;
        }

        public final List<String> getNotification() {
            return this.notification;
        }

        public final Integer getShowClose() {
            return this.showClose;
        }

        public final Integer getShowCloseIncentivized() {
            return this.showCloseIncentivized;
        }

        public final Integer getSleep() {
            return this.sleep;
        }

        public final Boolean getTemplateHeartbeatCheck() {
            return this.templateHeartbeatCheck;
        }

        public final g getTemplateSettings() {
            return this.templateSettings;
        }

        public final String getTemplateType() {
            return this.templateType;
        }

        public final String getTemplateURL() {
            return this.templateURL;
        }

        public final Map<String, List<String>> getTpat() {
            return this.tpat;
        }

        public final i getViewAbility() {
            return this.viewAbility;
        }

        public final String getVmURL() {
            return this.vmURL;
        }

        public final String getVmVersion() {
            return this.vmVersion;
        }

        public final k getWebViewSettings() {
            return this.webViewSettings;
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
            int hashCode19;
            int hashCode20;
            int hashCode21;
            int hashCode22;
            int hashCode23;
            int hashCode24;
            int hashCode25;
            int hashCode26;
            int hashCode27;
            int hashCode28;
            String str = this.f41042id;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.adType;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.adSource;
            if (str3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str3.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            Integer num = this.expiry;
            if (num == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = num.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            String str4 = this.deeplinkUrl;
            if (str4 == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = str4.hashCode();
            }
            int i15 = (i14 + hashCode5) * 31;
            Boolean bool = this.clickCoordinatesEnabled;
            if (bool == null) {
                hashCode6 = 0;
            } else {
                hashCode6 = bool.hashCode();
            }
            int i16 = (i15 + hashCode6) * 31;
            Boolean bool2 = this.adLoadOptimizationEnabled;
            if (bool2 == null) {
                hashCode7 = 0;
            } else {
                hashCode7 = bool2.hashCode();
            }
            int i17 = (i16 + hashCode7) * 31;
            Boolean bool3 = this.templateHeartbeatCheck;
            if (bool3 == null) {
                hashCode8 = 0;
            } else {
                hashCode8 = bool3.hashCode();
            }
            int i18 = (i17 + hashCode8) * 31;
            String str5 = this.mediationName;
            if (str5 == null) {
                hashCode9 = 0;
            } else {
                hashCode9 = str5.hashCode();
            }
            int i19 = (i18 + hashCode9) * 31;
            String str6 = this.info;
            if (str6 == null) {
                hashCode10 = 0;
            } else {
                hashCode10 = str6.hashCode();
            }
            int i20 = (i19 + hashCode10) * 31;
            Integer num2 = this.sleep;
            if (num2 == null) {
                hashCode11 = 0;
            } else {
                hashCode11 = num2.hashCode();
            }
            int i21 = (i20 + hashCode11) * 31;
            Integer num3 = this.errorCode;
            if (num3 == null) {
                hashCode12 = 0;
            } else {
                hashCode12 = num3.hashCode();
            }
            int i22 = (i21 + hashCode12) * 31;
            Map<String, List<String>> map = this.tpat;
            if (map == null) {
                hashCode13 = 0;
            } else {
                hashCode13 = map.hashCode();
            }
            int i23 = (i22 + hashCode13) * 31;
            String str7 = this.vmURL;
            if (str7 == null) {
                hashCode14 = 0;
            } else {
                hashCode14 = str7.hashCode();
            }
            int i24 = (i23 + hashCode14) * 31;
            String str8 = this.vmVersion;
            if (str8 == null) {
                hashCode15 = 0;
            } else {
                hashCode15 = str8.hashCode();
            }
            int i25 = (i24 + hashCode15) * 31;
            String str9 = this.adMarketId;
            if (str9 == null) {
                hashCode16 = 0;
            } else {
                hashCode16 = str9.hashCode();
            }
            int i26 = (i25 + hashCode16) * 31;
            List<String> list = this.notification;
            if (list == null) {
                hashCode17 = 0;
            } else {
                hashCode17 = list.hashCode();
            }
            int i27 = (i26 + hashCode17) * 31;
            List<String> list2 = this.loadAdUrls;
            if (list2 == null) {
                hashCode18 = 0;
            } else {
                hashCode18 = list2.hashCode();
            }
            int i28 = (i27 + hashCode18) * 31;
            i iVar = this.viewAbility;
            if (iVar == null) {
                hashCode19 = 0;
            } else {
                hashCode19 = iVar.hashCode();
            }
            int i29 = (i28 + hashCode19) * 31;
            String str10 = this.templateURL;
            if (str10 == null) {
                hashCode20 = 0;
            } else {
                hashCode20 = str10.hashCode();
            }
            int i30 = (i29 + hashCode20) * 31;
            String str11 = this.templateType;
            if (str11 == null) {
                hashCode21 = 0;
            } else {
                hashCode21 = str11.hashCode();
            }
            int i31 = (i30 + hashCode21) * 31;
            g gVar = this.templateSettings;
            if (gVar == null) {
                hashCode22 = 0;
            } else {
                hashCode22 = gVar.hashCode();
            }
            int i32 = (i31 + hashCode22) * 31;
            String str12 = this.creativeId;
            if (str12 == null) {
                hashCode23 = 0;
            } else {
                hashCode23 = str12.hashCode();
            }
            int i33 = (i32 + hashCode23) * 31;
            String str13 = this.advAppId;
            if (str13 == null) {
                hashCode24 = 0;
            } else {
                hashCode24 = str13.hashCode();
            }
            int i34 = (i33 + hashCode24) * 31;
            Integer num4 = this.showClose;
            if (num4 == null) {
                hashCode25 = 0;
            } else {
                hashCode25 = num4.hashCode();
            }
            int i35 = (i34 + hashCode25) * 31;
            Integer num5 = this.showCloseIncentivized;
            if (num5 == null) {
                hashCode26 = 0;
            } else {
                hashCode26 = num5.hashCode();
            }
            int i36 = (i35 + hashCode26) * 31;
            b bVar = this.adSizeInfo;
            if (bVar == null) {
                hashCode27 = 0;
            } else {
                hashCode27 = bVar.hashCode();
            }
            int i37 = (i36 + hashCode27) * 31;
            Boolean bool4 = this.isCacheableAssetsRequired;
            if (bool4 == null) {
                hashCode28 = 0;
            } else {
                hashCode28 = bool4.hashCode();
            }
            int i38 = (i37 + hashCode28) * 31;
            k kVar = this.webViewSettings;
            if (kVar != null) {
                i10 = kVar.hashCode();
            }
            return i38 + i10;
        }

        public final Boolean isCacheableAssetsRequired() {
            return this.isCacheableAssetsRequired;
        }

        public String toString() {
            return "AdUnit(id=" + this.f41042id + ", adType=" + this.adType + ", adSource=" + this.adSource + ", expiry=" + this.expiry + ", deeplinkUrl=" + this.deeplinkUrl + ", clickCoordinatesEnabled=" + this.clickCoordinatesEnabled + ", adLoadOptimizationEnabled=" + this.adLoadOptimizationEnabled + ", templateHeartbeatCheck=" + this.templateHeartbeatCheck + ", mediationName=" + this.mediationName + ", info=" + this.info + ", sleep=" + this.sleep + ", errorCode=" + this.errorCode + ", tpat=" + this.tpat + ", vmURL=" + this.vmURL + ", vmVersion=" + this.vmVersion + ", adMarketId=" + this.adMarketId + ", notification=" + this.notification + ", loadAdUrls=" + this.loadAdUrls + ", viewAbility=" + this.viewAbility + ", templateURL=" + this.templateURL + ", templateType=" + this.templateType + ", templateSettings=" + this.templateSettings + ", creativeId=" + this.creativeId + ", advAppId=" + this.advAppId + ", showClose=" + this.showClose + ", showCloseIncentivized=" + this.showCloseIncentivized + ", adSizeInfo=" + this.adSizeInfo + ", isCacheableAssetsRequired=" + this.isCacheableAssetsRequired + ", webViewSettings=" + this.webViewSettings + ')';
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, String str2, String str3, Integer num, String str4, Boolean bool, Boolean bool2, Boolean bool3, String str5, String str6, Integer num2, Integer num3, Map<String, ? extends List<String>> map, String str7, String str8, String str9, List<String> list, List<String> list2, i iVar, String str10, String str11, g gVar, String str12, String str13, Integer num4, Integer num5, b bVar, Boolean bool4, k kVar) {
            this.f41042id = str;
            this.adType = str2;
            this.adSource = str3;
            this.expiry = num;
            this.deeplinkUrl = str4;
            this.clickCoordinatesEnabled = bool;
            this.adLoadOptimizationEnabled = bool2;
            this.templateHeartbeatCheck = bool3;
            this.mediationName = str5;
            this.info = str6;
            this.sleep = num2;
            this.errorCode = num3;
            this.tpat = map;
            this.vmURL = str7;
            this.vmVersion = str8;
            this.adMarketId = str9;
            this.notification = list;
            this.loadAdUrls = list2;
            this.viewAbility = iVar;
            this.templateURL = str10;
            this.templateType = str11;
            this.templateSettings = gVar;
            this.creativeId = str12;
            this.advAppId = str13;
            this.showClose = num4;
            this.showCloseIncentivized = num5;
            this.adSizeInfo = bVar;
            this.isCacheableAssetsRequired = bool4;
            this.webViewSettings = kVar;
        }

        public static /* synthetic */ void getAdLoadOptimizationEnabled$annotations() {
        }

        public static /* synthetic */ void getAdMarketId$annotations() {
        }

        public static /* synthetic */ void getAdSizeInfo$annotations() {
        }

        public static /* synthetic */ void getAdSource$annotations() {
        }

        public static /* synthetic */ void getAdType$annotations() {
        }

        public static /* synthetic */ void getAdvAppId$annotations() {
        }

        public static /* synthetic */ void getClickCoordinatesEnabled$annotations() {
        }

        public static /* synthetic */ void getCreativeId$annotations() {
        }

        public static /* synthetic */ void getDeeplinkUrl$annotations() {
        }

        public static /* synthetic */ void getErrorCode$annotations() {
        }

        public static /* synthetic */ void getExpiry$annotations() {
        }

        public static /* synthetic */ void getId$annotations() {
        }

        public static /* synthetic */ void getInfo$annotations() {
        }

        public static /* synthetic */ void getLoadAdUrls$annotations() {
        }

        public static /* synthetic */ void getMediationName$annotations() {
        }

        public static /* synthetic */ void getNotification$annotations() {
        }

        public static /* synthetic */ void getShowClose$annotations() {
        }

        public static /* synthetic */ void getShowCloseIncentivized$annotations() {
        }

        public static /* synthetic */ void getSleep$annotations() {
        }

        public static /* synthetic */ void getTemplateHeartbeatCheck$annotations() {
        }

        public static /* synthetic */ void getTemplateSettings$annotations() {
        }

        public static /* synthetic */ void getTemplateType$annotations() {
        }

        public static /* synthetic */ void getTemplateURL$annotations() {
        }

        @cl.h(with = h.class)
        public static /* synthetic */ void getTpat$annotations() {
        }

        public static /* synthetic */ void getViewAbility$annotations() {
        }

        public static /* synthetic */ void getVmURL$annotations() {
        }

        public static /* synthetic */ void getVmVersion$annotations() {
        }

        public static /* synthetic */ void getWebViewSettings$annotations() {
        }

        public static /* synthetic */ void isCacheableAssetsRequired$annotations() {
        }

        public /* synthetic */ c(int i10, String str, String str2, String str3, Integer num, String str4, Boolean bool, Boolean bool2, Boolean bool3, String str5, String str6, Integer num2, Integer num3, @cl.h(with = h.class) Map map, String str7, String str8, String str9, List list, List list2, i iVar, String str10, String str11, g gVar, String str12, String str13, Integer num4, Integer num5, b bVar, Boolean bool4, k kVar, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, C0475a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.f41042id = null;
            } else {
                this.f41042id = str;
            }
            if ((i10 & 2) == 0) {
                this.adType = null;
            } else {
                this.adType = str2;
            }
            if ((i10 & 4) == 0) {
                this.adSource = null;
            } else {
                this.adSource = str3;
            }
            if ((i10 & 8) == 0) {
                this.expiry = null;
            } else {
                this.expiry = num;
            }
            if ((i10 & 16) == 0) {
                this.deeplinkUrl = null;
            } else {
                this.deeplinkUrl = str4;
            }
            if ((i10 & 32) == 0) {
                this.clickCoordinatesEnabled = null;
            } else {
                this.clickCoordinatesEnabled = bool;
            }
            if ((i10 & 64) == 0) {
                this.adLoadOptimizationEnabled = null;
            } else {
                this.adLoadOptimizationEnabled = bool2;
            }
            if ((i10 & 128) == 0) {
                this.templateHeartbeatCheck = null;
            } else {
                this.templateHeartbeatCheck = bool3;
            }
            if ((i10 & 256) == 0) {
                this.mediationName = null;
            } else {
                this.mediationName = str5;
            }
            if ((i10 & 512) == 0) {
                this.info = null;
            } else {
                this.info = str6;
            }
            if ((i10 & 1024) == 0) {
                this.sleep = null;
            } else {
                this.sleep = num2;
            }
            if ((i10 & 2048) == 0) {
                this.errorCode = null;
            } else {
                this.errorCode = num3;
            }
            if ((i10 & 4096) == 0) {
                this.tpat = null;
            } else {
                this.tpat = map;
            }
            if ((i10 & UserMetadata.MAX_INTERNAL_KEY_SIZE) == 0) {
                this.vmURL = null;
            } else {
                this.vmURL = str7;
            }
            if ((i10 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                this.vmVersion = null;
            } else {
                this.vmVersion = str8;
            }
            if ((32768 & i10) == 0) {
                this.adMarketId = null;
            } else {
                this.adMarketId = str9;
            }
            if ((65536 & i10) == 0) {
                this.notification = null;
            } else {
                this.notification = list;
            }
            if ((131072 & i10) == 0) {
                this.loadAdUrls = null;
            } else {
                this.loadAdUrls = list2;
            }
            if ((262144 & i10) == 0) {
                this.viewAbility = null;
            } else {
                this.viewAbility = iVar;
            }
            if ((524288 & i10) == 0) {
                this.templateURL = null;
            } else {
                this.templateURL = str10;
            }
            if ((1048576 & i10) == 0) {
                this.templateType = null;
            } else {
                this.templateType = str11;
            }
            if ((2097152 & i10) == 0) {
                this.templateSettings = null;
            } else {
                this.templateSettings = gVar;
            }
            if ((4194304 & i10) == 0) {
                this.creativeId = null;
            } else {
                this.creativeId = str12;
            }
            if ((8388608 & i10) == 0) {
                this.advAppId = null;
            } else {
                this.advAppId = str13;
            }
            if ((16777216 & i10) == 0) {
                this.showClose = 0;
            } else {
                this.showClose = num4;
            }
            if ((33554432 & i10) == 0) {
                this.showCloseIncentivized = 0;
            } else {
                this.showCloseIncentivized = num5;
            }
            if ((67108864 & i10) == 0) {
                this.adSizeInfo = null;
            } else {
                this.adSizeInfo = bVar;
            }
            if ((134217728 & i10) == 0) {
                this.isCacheableAssetsRequired = null;
            } else {
                this.isCacheableAssetsRequired = bool4;
            }
            if ((i10 & 268435456) == 0) {
                this.webViewSettings = null;
            } else {
                this.webViewSettings = kVar;
            }
        }

        public /* synthetic */ c(String str, String str2, String str3, Integer num, String str4, Boolean bool, Boolean bool2, Boolean bool3, String str5, String str6, Integer num2, Integer num3, Map map, String str7, String str8, String str9, List list, List list2, i iVar, String str10, String str11, g gVar, String str12, String str13, Integer num4, Integer num5, b bVar, Boolean bool4, k kVar, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : bool, (i10 & 64) != 0 ? null : bool2, (i10 & 128) != 0 ? null : bool3, (i10 & 256) != 0 ? null : str5, (i10 & 512) != 0 ? null : str6, (i10 & 1024) != 0 ? null : num2, (i10 & 2048) != 0 ? null : num3, (i10 & 4096) != 0 ? null : map, (i10 & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0 ? null : str7, (i10 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : str8, (i10 & 32768) != 0 ? null : str9, (i10 & ImageSize.MAX_IMAGE_SIDE_DIMENSION) != 0 ? null : list, (i10 & 131072) != 0 ? null : list2, (i10 & MediaHttpUploader.MINIMUM_CHUNK_SIZE) != 0 ? null : iVar, (i10 & 524288) != 0 ? null : str10, (i10 & 1048576) != 0 ? null : str11, (i10 & 2097152) != 0 ? null : gVar, (i10 & 4194304) != 0 ? null : str12, (i10 & 8388608) != 0 ? null : str13, (i10 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? 0 : num4, (i10 & MediaHttpDownloader.MAXIMUM_CHUNK_SIZE) != 0 ? 0 : num5, (i10 & 67108864) != 0 ? null : bVar, (i10 & 134217728) != 0 ? null : bool4, (i10 & 268435456) != 0 ? null : kVar);
        }
    }

    /* compiled from: AdPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class d {
        public static final b Companion = new b(null);
        private final String extension;
        private final Boolean required;
        private final String url;

        /* compiled from: AdPayload.kt */
        /* renamed from: com.vungle.ads.internal.model.a$d$a */
        /* loaded from: classes5.dex */
        public static final class C0476a implements i0<d> {
            public static final C0476a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                C0476a c0476a = new C0476a();
                INSTANCE = c0476a;
                q1 q1Var = new q1("com.vungle.ads.internal.model.AdPayload.CacheableReplacement", c0476a, 3);
                q1Var.l("url", true);
                q1Var.l(BoxFile.FIELD_EXTENSION, true);
                q1Var.l("required", true);
                descriptor = q1Var;
            }

            private C0476a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                f2 f2Var = f2.f43867a;
                return new cl.c[]{dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(gl.i.f43886a)};
            }

            @Override // cl.b
            public d deserialize(fl.e decoder) {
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
                    obj2 = c10.D(descriptor2, 2, gl.i.f43886a, null);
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
                            obj5 = c10.D(descriptor2, 2, gl.i.f43886a, obj5);
                            i11 |= 4;
                        }
                    }
                    i10 = i11;
                    obj = obj4;
                    obj2 = obj5;
                }
                c10.b(descriptor2);
                return new d(i10, (String) obj3, (String) obj, (Boolean) obj2, (a2) null);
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

        /* compiled from: AdPayload.kt */
        /* loaded from: classes5.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<d> serializer() {
                return C0476a.INSTANCE;
            }
        }

        public d() {
            this((String) null, (String) null, (Boolean) null, 7, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ d copy$default(d dVar, String str, String str2, Boolean bool, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = dVar.url;
            }
            if ((i10 & 2) != 0) {
                str2 = dVar.extension;
            }
            if ((i10 & 4) != 0) {
                bool = dVar.required;
            }
            return dVar.copy(str, str2, bool);
        }

        public static final void write$Self(d self, fl.d output, el.f serialDesc) {
            boolean z10;
            boolean z11;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z12 = false;
            if (output.m(serialDesc, 0) || self.url != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, f2.f43867a, self.url);
            }
            if (output.m(serialDesc, 1) || self.extension != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                output.k(serialDesc, 1, f2.f43867a, self.extension);
            }
            if (output.m(serialDesc, 2) || self.required != null) {
                z12 = true;
            }
            if (z12) {
                output.k(serialDesc, 2, gl.i.f43886a, self.required);
            }
        }

        public final String component1() {
            return this.url;
        }

        public final String component2() {
            return this.extension;
        }

        public final Boolean component3() {
            return this.required;
        }

        public final d copy(String str, String str2, Boolean bool) {
            return new d(str, str2, bool);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (r.b(this.url, dVar.url) && r.b(this.extension, dVar.extension) && r.b(this.required, dVar.required)) {
                return true;
            }
            return false;
        }

        public final String getExtension() {
            return this.extension;
        }

        public final Boolean getRequired() {
            return this.required;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            String str = this.url;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.extension;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            Boolean bool = this.required;
            if (bool != null) {
                i10 = bool.hashCode();
            }
            return i12 + i10;
        }

        public String toString() {
            return "CacheableReplacement(url=" + this.url + ", extension=" + this.extension + ", required=" + this.required + ')';
        }

        public /* synthetic */ d(int i10, String str, String str2, Boolean bool, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, C0476a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.url = null;
            } else {
                this.url = str;
            }
            if ((i10 & 2) == 0) {
                this.extension = null;
            } else {
                this.extension = str2;
            }
            if ((i10 & 4) == 0) {
                this.required = null;
            } else {
                this.required = bool;
            }
        }

        public d(String str, String str2, Boolean bool) {
            this.url = str;
            this.extension = str2;
            this.required = bool;
        }

        public /* synthetic */ d(String str, String str2, Boolean bool, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : bool);
        }
    }

    /* compiled from: AdPayload.kt */
    /* loaded from: classes5.dex */
    public static final class e {
        private e() {
        }

        public /* synthetic */ e(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final cl.c<a> serializer() {
            return C0472a.INSTANCE;
        }
    }

    /* compiled from: AdPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class f {
        public static final b Companion = new b(null);
        private final c adMarkup;
        private final String placementReferenceId;

        /* compiled from: AdPayload.kt */
        /* renamed from: com.vungle.ads.internal.model.a$f$a */
        /* loaded from: classes5.dex */
        public static final class C0477a implements i0<f> {
            public static final C0477a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                C0477a c0477a = new C0477a();
                INSTANCE = c0477a;
                q1 q1Var = new q1("com.vungle.ads.internal.model.AdPayload.PlacementAdUnit", c0477a, 2);
                q1Var.l("placement_reference_id", true);
                q1Var.l("ad_markup", true);
                descriptor = q1Var;
            }

            private C0477a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                return new cl.c[]{dl.a.s(f2.f43867a), dl.a.s(c.C0475a.INSTANCE)};
            }

            @Override // cl.b
            public f deserialize(fl.e decoder) {
                Object obj;
                Object obj2;
                int i10;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                if (c10.n()) {
                    obj = c10.D(descriptor2, 0, f2.f43867a, null);
                    obj2 = c10.D(descriptor2, 1, c.C0475a.INSTANCE, null);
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
                            obj = c10.D(descriptor2, 0, f2.f43867a, obj);
                            i11 |= 1;
                        } else if (E != 1) {
                            throw new UnknownFieldException(E);
                        } else {
                            obj3 = c10.D(descriptor2, 1, c.C0475a.INSTANCE, obj3);
                            i11 |= 2;
                        }
                    }
                    obj2 = obj3;
                    i10 = i11;
                }
                c10.b(descriptor2);
                return new f(i10, (String) obj, (c) obj2, (a2) null);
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

        /* compiled from: AdPayload.kt */
        /* loaded from: classes5.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<f> serializer() {
                return C0477a.INSTANCE;
            }
        }

        public f() {
            this((String) null, (c) null, 3, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ f copy$default(f fVar, String str, c cVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = fVar.placementReferenceId;
            }
            if ((i10 & 2) != 0) {
                cVar = fVar.adMarkup;
            }
            return fVar.copy(str, cVar);
        }

        public static final void write$Self(f self, fl.d output, el.f serialDesc) {
            boolean z10;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z11 = false;
            if (output.m(serialDesc, 0) || self.placementReferenceId != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, f2.f43867a, self.placementReferenceId);
            }
            if (output.m(serialDesc, 1) || self.adMarkup != null) {
                z11 = true;
            }
            if (z11) {
                output.k(serialDesc, 1, c.C0475a.INSTANCE, self.adMarkup);
            }
        }

        public final String component1() {
            return this.placementReferenceId;
        }

        public final c component2() {
            return this.adMarkup;
        }

        public final f copy(String str, c cVar) {
            return new f(str, cVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            if (r.b(this.placementReferenceId, fVar.placementReferenceId) && r.b(this.adMarkup, fVar.adMarkup)) {
                return true;
            }
            return false;
        }

        public final c getAdMarkup() {
            return this.adMarkup;
        }

        public final String getPlacementReferenceId() {
            return this.placementReferenceId;
        }

        public int hashCode() {
            int hashCode;
            String str = this.placementReferenceId;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            c cVar = this.adMarkup;
            if (cVar != null) {
                i10 = cVar.hashCode();
            }
            return i11 + i10;
        }

        public String toString() {
            return "PlacementAdUnit(placementReferenceId=" + this.placementReferenceId + ", adMarkup=" + this.adMarkup + ')';
        }

        public /* synthetic */ f(int i10, String str, c cVar, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, C0477a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.placementReferenceId = null;
            } else {
                this.placementReferenceId = str;
            }
            if ((i10 & 2) == 0) {
                this.adMarkup = null;
            } else {
                this.adMarkup = cVar;
            }
        }

        public f(String str, c cVar) {
            this.placementReferenceId = str;
            this.adMarkup = cVar;
        }

        public /* synthetic */ f(String str, c cVar, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : cVar);
        }

        public static /* synthetic */ void getAdMarkup$annotations() {
        }

        public static /* synthetic */ void getPlacementReferenceId$annotations() {
        }
    }

    /* compiled from: AdPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class g {
        public static final b Companion = new b(null);
        private final Map<String, d> cacheableReplacements;
        private final Map<String, String> normalReplacements;

        /* compiled from: AdPayload.kt */
        /* renamed from: com.vungle.ads.internal.model.a$g$a */
        /* loaded from: classes5.dex */
        public static final class C0478a implements i0<g> {
            public static final C0478a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                C0478a c0478a = new C0478a();
                INSTANCE = c0478a;
                q1 q1Var = new q1("com.vungle.ads.internal.model.AdPayload.TemplateSettings", c0478a, 2);
                q1Var.l("normal_replacements", true);
                q1Var.l("cacheable_replacements", true);
                descriptor = q1Var;
            }

            private C0478a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                f2 f2Var = f2.f43867a;
                return new cl.c[]{dl.a.s(new v0(f2Var, f2Var)), dl.a.s(new v0(f2Var, d.C0476a.INSTANCE))};
            }

            @Override // cl.b
            public g deserialize(fl.e decoder) {
                Object obj;
                Object obj2;
                int i10;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                if (c10.n()) {
                    f2 f2Var = f2.f43867a;
                    obj = c10.D(descriptor2, 0, new v0(f2Var, f2Var), null);
                    obj2 = c10.D(descriptor2, 1, new v0(f2Var, d.C0476a.INSTANCE), null);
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
                            f2 f2Var2 = f2.f43867a;
                            obj = c10.D(descriptor2, 0, new v0(f2Var2, f2Var2), obj);
                            i11 |= 1;
                        } else if (E != 1) {
                            throw new UnknownFieldException(E);
                        } else {
                            obj3 = c10.D(descriptor2, 1, new v0(f2.f43867a, d.C0476a.INSTANCE), obj3);
                            i11 |= 2;
                        }
                    }
                    obj2 = obj3;
                    i10 = i11;
                }
                c10.b(descriptor2);
                return new g(i10, (Map) obj, (Map) obj2, (a2) null);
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

        /* compiled from: AdPayload.kt */
        /* loaded from: classes5.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<g> serializer() {
                return C0478a.INSTANCE;
            }
        }

        public g() {
            this((Map) null, (Map) null, 3, (kotlin.jvm.internal.j) null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ g copy$default(g gVar, Map map, Map map2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                map = gVar.normalReplacements;
            }
            if ((i10 & 2) != 0) {
                map2 = gVar.cacheableReplacements;
            }
            return gVar.copy(map, map2);
        }

        public static final void write$Self(g self, fl.d output, el.f serialDesc) {
            boolean z10;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z11 = false;
            if (output.m(serialDesc, 0) || self.normalReplacements != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                f2 f2Var = f2.f43867a;
                output.k(serialDesc, 0, new v0(f2Var, f2Var), self.normalReplacements);
            }
            if (output.m(serialDesc, 1) || self.cacheableReplacements != null) {
                z11 = true;
            }
            if (z11) {
                output.k(serialDesc, 1, new v0(f2.f43867a, d.C0476a.INSTANCE), self.cacheableReplacements);
            }
        }

        public final Map<String, String> component1() {
            return this.normalReplacements;
        }

        public final Map<String, d> component2() {
            return this.cacheableReplacements;
        }

        public final g copy(Map<String, String> map, Map<String, d> map2) {
            return new g(map, map2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            if (r.b(this.normalReplacements, gVar.normalReplacements) && r.b(this.cacheableReplacements, gVar.cacheableReplacements)) {
                return true;
            }
            return false;
        }

        public final Map<String, d> getCacheableReplacements() {
            return this.cacheableReplacements;
        }

        public final Map<String, String> getNormalReplacements() {
            return this.normalReplacements;
        }

        public int hashCode() {
            int hashCode;
            Map<String, String> map = this.normalReplacements;
            int i10 = 0;
            if (map == null) {
                hashCode = 0;
            } else {
                hashCode = map.hashCode();
            }
            int i11 = hashCode * 31;
            Map<String, d> map2 = this.cacheableReplacements;
            if (map2 != null) {
                i10 = map2.hashCode();
            }
            return i11 + i10;
        }

        public String toString() {
            return "TemplateSettings(normalReplacements=" + this.normalReplacements + ", cacheableReplacements=" + this.cacheableReplacements + ')';
        }

        public /* synthetic */ g(int i10, Map map, Map map2, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, C0478a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.normalReplacements = null;
            } else {
                this.normalReplacements = map;
            }
            if ((i10 & 2) == 0) {
                this.cacheableReplacements = null;
            } else {
                this.cacheableReplacements = map2;
            }
        }

        public g(Map<String, String> map, Map<String, d> map2) {
            this.normalReplacements = map;
            this.cacheableReplacements = map2;
        }

        public /* synthetic */ g(Map map, Map map2, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : map, (i10 & 2) != 0 ? null : map2);
        }

        public static /* synthetic */ void getCacheableReplacements$annotations() {
        }

        public static /* synthetic */ void getNormalReplacements$annotations() {
        }
    }

    /* compiled from: AdPayload.kt */
    /* loaded from: classes5.dex */
    public static final class h extends a0<Map<String, ? extends List<? extends String>>> {
        public static final h INSTANCE = new h();

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private h() {
            /*
                r2 = this;
                kotlin.jvm.internal.j0 r0 = kotlin.jvm.internal.j0.f48060a
                cl.c r1 = dl.a.B(r0)
                cl.c r0 = dl.a.B(r0)
                cl.c r0 = dl.a.h(r0)
                cl.c r0 = dl.a.k(r1, r0)
                r2.<init>(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.model.a.h.<init>():void");
        }

        @Override // kotlinx.serialization.json.a0
        protected kotlinx.serialization.json.h transformDeserialize(kotlinx.serialization.json.h element) {
            r.g(element, "element");
            u k10 = kotlinx.serialization.json.j.k(element);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, kotlinx.serialization.json.h> entry : k10.entrySet()) {
                if (!r.b(entry.getKey(), "moat")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return new u(linkedHashMap);
        }
    }

    /* compiled from: AdPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class i {
        public static final b Companion = new b(null);

        /* renamed from: om */
        private final j f41043om;

        /* compiled from: AdPayload.kt */
        /* renamed from: com.vungle.ads.internal.model.a$i$a */
        /* loaded from: classes5.dex */
        public static final class C0479a implements i0<i> {
            public static final C0479a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                C0479a c0479a = new C0479a();
                INSTANCE = c0479a;
                q1 q1Var = new q1("com.vungle.ads.internal.model.AdPayload.ViewAbility", c0479a, 1);
                q1Var.l("om", true);
                descriptor = q1Var;
            }

            private C0479a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                return new cl.c[]{dl.a.s(j.C0480a.INSTANCE)};
            }

            @Override // cl.b
            public i deserialize(fl.e decoder) {
                Object obj;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                int i10 = 1;
                if (c10.n()) {
                    obj = c10.D(descriptor2, 0, j.C0480a.INSTANCE, null);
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
                            obj = c10.D(descriptor2, 0, j.C0480a.INSTANCE, obj);
                            i11 |= 1;
                        }
                    }
                    i10 = i11;
                }
                c10.b(descriptor2);
                return new i(i10, (j) obj, (a2) null);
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

        /* compiled from: AdPayload.kt */
        /* loaded from: classes5.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<i> serializer() {
                return C0479a.INSTANCE;
            }
        }

        public i() {
            this((j) null, 1, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ i copy$default(i iVar, j jVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                jVar = iVar.f41043om;
            }
            return iVar.copy(jVar);
        }

        public static final void write$Self(i self, fl.d output, el.f serialDesc) {
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z10 = true;
            if (!output.m(serialDesc, 0) && self.f41043om == null) {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, j.C0480a.INSTANCE, self.f41043om);
            }
        }

        public final j component1() {
            return this.f41043om;
        }

        public final i copy(j jVar) {
            return new i(jVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof i) && r.b(this.f41043om, ((i) obj).f41043om)) {
                return true;
            }
            return false;
        }

        public final j getOm() {
            return this.f41043om;
        }

        public int hashCode() {
            j jVar = this.f41043om;
            if (jVar == null) {
                return 0;
            }
            return jVar.hashCode();
        }

        public String toString() {
            return "ViewAbility(om=" + this.f41043om + ')';
        }

        public /* synthetic */ i(int i10, j jVar, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, C0479a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.f41043om = null;
            } else {
                this.f41043om = jVar;
            }
        }

        public i(j jVar) {
            this.f41043om = jVar;
        }

        public /* synthetic */ i(j jVar, int i10, kotlin.jvm.internal.j jVar2) {
            this((i10 & 1) != 0 ? null : jVar);
        }
    }

    /* compiled from: AdPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class j {
        public static final b Companion = new b(null);
        private final String extraVast;
        private final Boolean isEnabled;

        /* compiled from: AdPayload.kt */
        /* renamed from: com.vungle.ads.internal.model.a$j$a */
        /* loaded from: classes5.dex */
        public static final class C0480a implements i0<j> {
            public static final C0480a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                C0480a c0480a = new C0480a();
                INSTANCE = c0480a;
                q1 q1Var = new q1("com.vungle.ads.internal.model.AdPayload.ViewAbilityInfo", c0480a, 2);
                q1Var.l("is_enabled", true);
                q1Var.l("extra_vast", true);
                descriptor = q1Var;
            }

            private C0480a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                return new cl.c[]{dl.a.s(gl.i.f43886a), dl.a.s(f2.f43867a)};
            }

            @Override // cl.b
            public j deserialize(fl.e decoder) {
                Object obj;
                Object obj2;
                int i10;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                if (c10.n()) {
                    obj = c10.D(descriptor2, 0, gl.i.f43886a, null);
                    obj2 = c10.D(descriptor2, 1, f2.f43867a, null);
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
                            obj3 = c10.D(descriptor2, 1, f2.f43867a, obj3);
                            i11 |= 2;
                        }
                    }
                    obj2 = obj3;
                    i10 = i11;
                }
                c10.b(descriptor2);
                return new j(i10, (Boolean) obj, (String) obj2, (a2) null);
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

        /* compiled from: AdPayload.kt */
        /* loaded from: classes5.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<j> serializer() {
                return C0480a.INSTANCE;
            }
        }

        public j() {
            this((Boolean) null, (String) null, 3, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ j copy$default(j jVar, Boolean bool, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bool = jVar.isEnabled;
            }
            if ((i10 & 2) != 0) {
                str = jVar.extraVast;
            }
            return jVar.copy(bool, str);
        }

        public static final void write$Self(j self, fl.d output, el.f serialDesc) {
            boolean z10;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z11 = false;
            if (output.m(serialDesc, 0) || self.isEnabled != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, gl.i.f43886a, self.isEnabled);
            }
            if (output.m(serialDesc, 1) || self.extraVast != null) {
                z11 = true;
            }
            if (z11) {
                output.k(serialDesc, 1, f2.f43867a, self.extraVast);
            }
        }

        public final Boolean component1() {
            return this.isEnabled;
        }

        public final String component2() {
            return this.extraVast;
        }

        public final j copy(Boolean bool, String str) {
            return new j(bool, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            if (r.b(this.isEnabled, jVar.isEnabled) && r.b(this.extraVast, jVar.extraVast)) {
                return true;
            }
            return false;
        }

        public final String getExtraVast() {
            return this.extraVast;
        }

        public int hashCode() {
            int hashCode;
            Boolean bool = this.isEnabled;
            int i10 = 0;
            if (bool == null) {
                hashCode = 0;
            } else {
                hashCode = bool.hashCode();
            }
            int i11 = hashCode * 31;
            String str = this.extraVast;
            if (str != null) {
                i10 = str.hashCode();
            }
            return i11 + i10;
        }

        public final Boolean isEnabled() {
            return this.isEnabled;
        }

        public String toString() {
            return "ViewAbilityInfo(isEnabled=" + this.isEnabled + ", extraVast=" + this.extraVast + ')';
        }

        public /* synthetic */ j(int i10, Boolean bool, String str, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, C0480a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.isEnabled = null;
            } else {
                this.isEnabled = bool;
            }
            if ((i10 & 2) == 0) {
                this.extraVast = null;
            } else {
                this.extraVast = str;
            }
        }

        public j(Boolean bool, String str) {
            this.isEnabled = bool;
            this.extraVast = str;
        }

        public /* synthetic */ j(Boolean bool, String str, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : str);
        }

        public static /* synthetic */ void getExtraVast$annotations() {
        }

        public static /* synthetic */ void isEnabled$annotations() {
        }
    }

    /* compiled from: AdPayload.kt */
    @cl.h
    /* loaded from: classes5.dex */
    public static final class k {
        public static final b Companion = new b(null);
        private final Boolean allowFileAccessFromFileUrls;
        private final Boolean allowUniversalAccessFromFileUrls;

        /* compiled from: AdPayload.kt */
        /* renamed from: com.vungle.ads.internal.model.a$k$a */
        /* loaded from: classes5.dex */
        public static final class C0481a implements i0<k> {
            public static final C0481a INSTANCE;
            public static final /* synthetic */ el.f descriptor;

            static {
                C0481a c0481a = new C0481a();
                INSTANCE = c0481a;
                q1 q1Var = new q1("com.vungle.ads.internal.model.AdPayload.WebViewSettings", c0481a, 2);
                q1Var.l("allow_file_access_from_file_urls", true);
                q1Var.l("allow_universal_access_from_file_urls", true);
                descriptor = q1Var;
            }

            private C0481a() {
            }

            @Override // gl.i0
            public cl.c<?>[] childSerializers() {
                gl.i iVar = gl.i.f43886a;
                return new cl.c[]{dl.a.s(iVar), dl.a.s(iVar)};
            }

            @Override // cl.b
            public k deserialize(fl.e decoder) {
                Object obj;
                int i10;
                Object obj2;
                r.g(decoder, "decoder");
                el.f descriptor2 = getDescriptor();
                fl.c c10 = decoder.c(descriptor2);
                if (c10.n()) {
                    gl.i iVar = gl.i.f43886a;
                    obj2 = c10.D(descriptor2, 0, iVar, null);
                    obj = c10.D(descriptor2, 1, iVar, null);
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
                            obj3 = c10.D(descriptor2, 0, gl.i.f43886a, obj3);
                            i11 |= 1;
                        } else if (E != 1) {
                            throw new UnknownFieldException(E);
                        } else {
                            obj = c10.D(descriptor2, 1, gl.i.f43886a, obj);
                            i11 |= 2;
                        }
                    }
                    i10 = i11;
                    obj2 = obj3;
                }
                c10.b(descriptor2);
                return new k(i10, (Boolean) obj2, (Boolean) obj, (a2) null);
            }

            @Override // cl.c, cl.i, cl.b
            public el.f getDescriptor() {
                return descriptor;
            }

            @Override // cl.i
            public void serialize(fl.f encoder, k value) {
                r.g(encoder, "encoder");
                r.g(value, "value");
                el.f descriptor2 = getDescriptor();
                fl.d c10 = encoder.c(descriptor2);
                k.write$Self(value, c10, descriptor2);
                c10.b(descriptor2);
            }

            @Override // gl.i0
            public cl.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }
        }

        /* compiled from: AdPayload.kt */
        /* loaded from: classes5.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final cl.c<k> serializer() {
                return C0481a.INSTANCE;
            }
        }

        public k() {
            this((Boolean) null, (Boolean) null, 3, (kotlin.jvm.internal.j) null);
        }

        public static /* synthetic */ k copy$default(k kVar, Boolean bool, Boolean bool2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bool = kVar.allowFileAccessFromFileUrls;
            }
            if ((i10 & 2) != 0) {
                bool2 = kVar.allowUniversalAccessFromFileUrls;
            }
            return kVar.copy(bool, bool2);
        }

        public static final void write$Self(k self, fl.d output, el.f serialDesc) {
            boolean z10;
            r.g(self, "self");
            r.g(output, "output");
            r.g(serialDesc, "serialDesc");
            boolean z11 = false;
            if (output.m(serialDesc, 0) || self.allowFileAccessFromFileUrls != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                output.k(serialDesc, 0, gl.i.f43886a, self.allowFileAccessFromFileUrls);
            }
            if (output.m(serialDesc, 1) || self.allowUniversalAccessFromFileUrls != null) {
                z11 = true;
            }
            if (z11) {
                output.k(serialDesc, 1, gl.i.f43886a, self.allowUniversalAccessFromFileUrls);
            }
        }

        public final Boolean component1() {
            return this.allowFileAccessFromFileUrls;
        }

        public final Boolean component2() {
            return this.allowUniversalAccessFromFileUrls;
        }

        public final k copy(Boolean bool, Boolean bool2) {
            return new k(bool, bool2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            if (r.b(this.allowFileAccessFromFileUrls, kVar.allowFileAccessFromFileUrls) && r.b(this.allowUniversalAccessFromFileUrls, kVar.allowUniversalAccessFromFileUrls)) {
                return true;
            }
            return false;
        }

        public final Boolean getAllowFileAccessFromFileUrls() {
            return this.allowFileAccessFromFileUrls;
        }

        public final Boolean getAllowUniversalAccessFromFileUrls() {
            return this.allowUniversalAccessFromFileUrls;
        }

        public int hashCode() {
            int hashCode;
            Boolean bool = this.allowFileAccessFromFileUrls;
            int i10 = 0;
            if (bool == null) {
                hashCode = 0;
            } else {
                hashCode = bool.hashCode();
            }
            int i11 = hashCode * 31;
            Boolean bool2 = this.allowUniversalAccessFromFileUrls;
            if (bool2 != null) {
                i10 = bool2.hashCode();
            }
            return i11 + i10;
        }

        public String toString() {
            return "WebViewSettings(allowFileAccessFromFileUrls=" + this.allowFileAccessFromFileUrls + ", allowUniversalAccessFromFileUrls=" + this.allowUniversalAccessFromFileUrls + ')';
        }

        public /* synthetic */ k(int i10, Boolean bool, Boolean bool2, a2 a2Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, C0481a.INSTANCE.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.allowFileAccessFromFileUrls = null;
            } else {
                this.allowFileAccessFromFileUrls = bool;
            }
            if ((i10 & 2) == 0) {
                this.allowUniversalAccessFromFileUrls = null;
            } else {
                this.allowUniversalAccessFromFileUrls = bool2;
            }
        }

        public k(Boolean bool, Boolean bool2) {
            this.allowFileAccessFromFileUrls = bool;
            this.allowUniversalAccessFromFileUrls = bool2;
        }

        public /* synthetic */ k(Boolean bool, Boolean bool2, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : bool2);
        }

        public static /* synthetic */ void getAllowFileAccessFromFileUrls$annotations() {
        }

        public static /* synthetic */ void getAllowUniversalAccessFromFileUrls$annotations() {
        }
    }

    /* compiled from: Comparisons.kt */
    /* loaded from: classes5.dex */
    public static final class l<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            int a10;
            a10 = ak.b.a(Boolean.valueOf(((AdAsset) t11).isRequired()), Boolean.valueOf(((AdAsset) t10).isRequired()));
            return a10;
        }
    }

    public a() {
        this(null, null, 3, null);
    }

    private final String complexReplace(String str, String str2, String str3) {
        String quote = Pattern.quote(str2);
        r.f(quote, "quote(oldValue)");
        return new kotlin.text.h(quote).c(str, valueOrEmpty(str3));
    }

    private final f getAd() {
        List<f> list = this.ads;
        if (list == null || !(!list.isEmpty())) {
            return null;
        }
        return list.get(0);
    }

    private final c getAdMarkup() {
        f ad2 = getAd();
        if (ad2 != null) {
            return ad2.getAdMarkup();
        }
        return null;
    }

    public static /* synthetic */ List getTpatUrls$default(a aVar, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        return aVar.getTpatUrls(str, str2, str3);
    }

    private final String valueOrEmpty(String str) {
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final void write$Self(a self, fl.d output, el.f serialDesc) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        r.g(self, "self");
        r.g(output, "output");
        r.g(serialDesc, "serialDesc");
        boolean z14 = false;
        if (output.m(serialDesc, 0) || self.ads != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            output.k(serialDesc, 0, new gl.f(f.C0477a.INSTANCE), self.ads);
        }
        if (output.m(serialDesc, 1) || self.config != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            output.k(serialDesc, 1, ConfigPayload.a.INSTANCE, self.config);
        }
        if (output.m(serialDesc, 2) || !r.b(self.mraidFiles, new ConcurrentHashMap())) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            pk.c b10 = g0.b(ConcurrentHashMap.class);
            f2 f2Var = f2.f43867a;
            output.z(serialDesc, 2, new cl.a(b10, null, new cl.c[]{f2Var, f2Var}), self.mraidFiles);
        }
        if (output.m(serialDesc, 3) || !r.b(self.incentivizedTextSettings, new HashMap())) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13) {
            f2 f2Var2 = f2.f43867a;
            output.z(serialDesc, 3, new v0(f2Var2, f2Var2), self.incentivizedTextSettings);
        }
        if (output.m(serialDesc, 4) || self.assetsFullyDownloaded) {
            z14 = true;
        }
        if (z14) {
            output.f(serialDesc, 4, self.assetsFullyDownloaded);
        }
    }

    public final int adHeight() {
        b adSizeInfo;
        Integer height;
        c adMarkup = getAdMarkup();
        if (adMarkup != null && (adSizeInfo = adMarkup.getAdSizeInfo()) != null && (height = adSizeInfo.getHeight()) != null) {
            return height.intValue();
        }
        return 0;
    }

    public final boolean adLoadOptimizationEnabled() {
        Boolean adLoadOptimizationEnabled;
        c adMarkup = getAdMarkup();
        if (adMarkup != null && (adLoadOptimizationEnabled = adMarkup.getAdLoadOptimizationEnabled()) != null) {
            return adLoadOptimizationEnabled.booleanValue();
        }
        return true;
    }

    public final c adUnit() {
        return getAdMarkup();
    }

    public final int adWidth() {
        b adSizeInfo;
        Integer width;
        c adMarkup = getAdMarkup();
        if (adMarkup != null && (adSizeInfo = adMarkup.getAdSizeInfo()) != null && (width = adSizeInfo.getWidth()) != null) {
            return width.intValue();
        }
        return 0;
    }

    public final String advAppId() {
        c adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getAdvAppId();
        }
        return null;
    }

    public final ConfigPayload config() {
        return this.config;
    }

    public final u createMRAIDArgs() {
        Map<String, String> mRAIDArgsInMap = getMRAIDArgsInMap();
        v vVar = new v();
        for (Map.Entry<String, String> entry : mRAIDArgsInMap.entrySet()) {
            kotlinx.serialization.json.i.c(vVar, entry.getKey(), entry.getValue());
        }
        return vVar.a();
    }

    public final String eventId() {
        c adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getId();
        }
        return null;
    }

    public final com.vungle.ads.b getAdConfig() {
        return this.adConfig;
    }

    public final String getAdSource() {
        c adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getAdSource();
        }
        return null;
    }

    public final File getAssetDirectory() {
        return this.assetDirectory;
    }

    public final boolean getAssetsFullyDownloaded() {
        return this.assetsFullyDownloaded;
    }

    public final String getCreativeId() {
        String creativeId;
        c adMarkup = getAdMarkup();
        if (adMarkup == null || (creativeId = adMarkup.getCreativeId()) == null) {
            return "unknown";
        }
        return creativeId;
    }

    public final List<AdAsset> getDownloadableAssets(File dir) {
        g templateSettings;
        Map<String, d> cacheableReplacements;
        boolean z10;
        boolean z11;
        String templateURL;
        String vmURL;
        r.g(dir, "dir");
        this.assetDirectory = dir;
        ArrayList arrayList = new ArrayList();
        if (!isNativeTemplateType()) {
            c adMarkup = getAdMarkup();
            if (adMarkup != null && (vmURL = adMarkup.getVmURL()) != null) {
                if (com.vungle.ads.internal.util.g.INSTANCE.isValidUrl(vmURL)) {
                    String filePath = new File(dir, com.vungle.ads.internal.e.AD_INDEX_FILE_NAME).getAbsolutePath();
                    r.f(filePath, "filePath");
                    arrayList.add(new AdAsset(KEY_VM, vmURL, filePath, AdAsset.FileType.ASSET, true));
                }
            } else {
                c adMarkup2 = getAdMarkup();
                if (adMarkup2 != null && (templateURL = adMarkup2.getTemplateURL()) != null && com.vungle.ads.internal.util.g.INSTANCE.isValidUrl(templateURL)) {
                    String filePath2 = new File(dir, "template").getAbsolutePath();
                    r.f(filePath2, "filePath");
                    arrayList.add(new AdAsset("template", templateURL, filePath2, AdAsset.FileType.ZIP, true));
                }
            }
        }
        c adMarkup3 = getAdMarkup();
        if (adMarkup3 != null && (templateSettings = adMarkup3.getTemplateSettings()) != null && (cacheableReplacements = templateSettings.getCacheableReplacements()) != null) {
            for (Map.Entry<String, d> entry : cacheableReplacements.entrySet()) {
                d value = entry.getValue();
                if (value.getUrl() != null) {
                    com.vungle.ads.internal.util.g gVar = com.vungle.ads.internal.util.g.INSTANCE;
                    if (gVar.isValidUrl(value.getUrl())) {
                        Boolean required = value.getRequired();
                        if (required != null) {
                            z10 = required.booleanValue();
                        } else {
                            z10 = false;
                        }
                        if (isNativeTemplateType() || !adLoadOptimizationEnabled()) {
                            z11 = true;
                        } else if (!isCacheableAssetsRequired()) {
                            z11 = false;
                        } else {
                            z11 = z10;
                        }
                        String filePath3 = new File(dir, gVar.guessFileName(value.getUrl(), value.getExtension())).getAbsolutePath();
                        String url = value.getUrl();
                        r.f(filePath3, "filePath");
                        arrayList.add(new AdAsset(entry.getKey(), url, filePath3, AdAsset.FileType.ASSET, z11));
                    }
                }
            }
        }
        if (arrayList.size() > 1) {
            yj.v.x(arrayList, new l());
        }
        return arrayList;
    }

    public final Map<String, String> getIncentivizedTextSettings() {
        return this.incentivizedTextSettings;
    }

    public final n getLogEntry$vungle_ads_release() {
        return this.logEntry;
    }

    public final Map<String, String> getMRAIDArgsInMap() {
        g gVar;
        g templateSettings;
        Map<String, d> cacheableReplacements;
        g templateSettings2;
        Map<String, String> normalReplacements;
        c adMarkup = getAdMarkup();
        if (adMarkup != null) {
            gVar = adMarkup.getTemplateSettings();
        } else {
            gVar = null;
        }
        if (gVar != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            c adMarkup2 = getAdMarkup();
            if (adMarkup2 != null && (templateSettings2 = adMarkup2.getTemplateSettings()) != null && (normalReplacements = templateSettings2.getNormalReplacements()) != null) {
                linkedHashMap.putAll(normalReplacements);
            }
            c adMarkup3 = getAdMarkup();
            if (adMarkup3 != null && (templateSettings = adMarkup3.getTemplateSettings()) != null && (cacheableReplacements = templateSettings.getCacheableReplacements()) != null) {
                for (Map.Entry<String, d> entry : cacheableReplacements.entrySet()) {
                    String url = entry.getValue().getUrl();
                    if (url != null) {
                        linkedHashMap.put(entry.getKey(), url);
                    }
                }
            }
            if (!this.mraidFiles.isEmpty()) {
                linkedHashMap.putAll(this.mraidFiles);
            }
            if (!this.incentivizedTextSettings.isEmpty()) {
                linkedHashMap.putAll(this.incentivizedTextSettings);
            }
            return linkedHashMap;
        }
        throw new IllegalArgumentException("Advertisement does not have MRAID Arguments!".toString());
    }

    public final String getMediationName() {
        c adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getMediationName();
        }
        return null;
    }

    public final int getShowCloseDelay(Boolean bool) {
        Integer showClose;
        Integer showCloseIncentivized;
        if (r.b(bool, Boolean.TRUE)) {
            c adMarkup = getAdMarkup();
            if (adMarkup == null || (showCloseIncentivized = adMarkup.getShowCloseIncentivized()) == null) {
                return 0;
            }
            return showCloseIncentivized.intValue() * 1000;
        }
        c adMarkup2 = getAdMarkup();
        if (adMarkup2 == null || (showClose = adMarkup2.getShowClose()) == null) {
            return 0;
        }
        return showClose.intValue() * 1000;
    }

    public final List<String> getTpatUrls(String event, String str, String str2) {
        boolean z10;
        List<String> list;
        ArrayList arrayList;
        int t10;
        int t11;
        int t12;
        int t13;
        int t14;
        Map<String, List<String>> tpat;
        Map<String, List<String>> tpat2;
        r.g(event, "event");
        c adMarkup = getAdMarkup();
        boolean z11 = false;
        if (adMarkup != null && (tpat2 = adMarkup.getTpat()) != null && !tpat2.containsKey(event)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            new TpatError(Sdk$SDKError.Reason.INVALID_TPAT_KEY, "Arbitrary tpat key: " + event).setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
            return null;
        }
        c adMarkup2 = getAdMarkup();
        if (adMarkup2 != null && (tpat = adMarkup2.getTpat()) != null) {
            list = tpat.get(event);
        } else {
            list = null;
        }
        List<String> list2 = list;
        if ((list2 == null || list2.isEmpty()) ? true : true) {
            new TpatError(Sdk$SDKError.Reason.EMPTY_TPAT_ERROR, "Empty tpat key: " + event).setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
            return null;
        }
        switch (event.hashCode()) {
            case -2125915830:
                if (event.equals(com.vungle.ads.internal.e.CHECKPOINT_0)) {
                    List<String> list3 = list;
                    t10 = s.t(list3, 10);
                    arrayList = new ArrayList(t10);
                    for (String str3 : list3) {
                        arrayList.add(complexReplace(complexReplace(complexReplace(str3, com.vungle.ads.internal.e.REMOTE_PLAY_KEY, String.valueOf(!this.assetsFullyDownloaded)), com.vungle.ads.internal.e.NETWORK_OPERATOR_KEY, str), com.vungle.ads.internal.e.DEVICE_VOLUME_KEY, str2));
                    }
                    break;
                } else {
                    return list;
                }
            case -747709511:
                if (event.equals(com.vungle.ads.internal.e.VIDEO_LENGTH_TPAT)) {
                    List<String> list4 = list;
                    t11 = s.t(list4, 10);
                    arrayList = new ArrayList(t11);
                    for (String str4 : list4) {
                        arrayList.add(complexReplace(str4, com.vungle.ads.internal.e.VIDEO_LENGTH_KEY, str));
                    }
                    break;
                } else {
                    return list;
                }
            case -132489083:
                if (event.equals(com.vungle.ads.internal.e.AD_LOAD_DURATION)) {
                    List<String> list5 = list;
                    t12 = s.t(list5, 10);
                    arrayList = new ArrayList(t12);
                    for (String str5 : list5) {
                        arrayList.add(complexReplace(str5, com.vungle.ads.internal.e.AD_LOAD_DURATION_KEY, str));
                    }
                    break;
                } else {
                    return list;
                }
            case 1516630125:
                if (event.equals(com.vungle.ads.internal.e.AD_CLOSE)) {
                    List<String> list6 = list;
                    t13 = s.t(list6, 10);
                    arrayList = new ArrayList(t13);
                    for (String str6 : list6) {
                        arrayList.add(complexReplace(complexReplace(str6, com.vungle.ads.internal.e.AD_DURATION_KEY, str), com.vungle.ads.internal.e.DEVICE_VOLUME_KEY, str2));
                    }
                    break;
                } else {
                    return list;
                }
            case 1940309120:
                if (event.equals(com.vungle.ads.internal.e.DEEPLINK_CLICK)) {
                    List<String> list7 = list;
                    t14 = s.t(list7, 10);
                    arrayList = new ArrayList(t14);
                    for (String str7 : list7) {
                        arrayList.add(complexReplace(str7, com.vungle.ads.internal.e.DEEPLINK_SUCCESS_KEY, str));
                    }
                    break;
                } else {
                    return list;
                }
            default:
                return list;
        }
        return arrayList;
    }

    public final String getViewMasterVersion() {
        c adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getVmVersion();
        }
        return null;
    }

    public final k getWebViewSettings() {
        c adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getWebViewSettings();
        }
        return null;
    }

    public final List<String> getWinNotifications() {
        c adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getNotification();
        }
        return null;
    }

    public final boolean hasExpired() {
        Integer expiry;
        boolean z10;
        c adMarkup = getAdMarkup();
        if (adMarkup == null || (expiry = adMarkup.getExpiry()) == null) {
            return false;
        }
        if (expiry.intValue() < System.currentTimeMillis() / 1000) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        return true;
    }

    public final boolean heartbeatEnabled() {
        Boolean templateHeartbeatCheck;
        c adMarkup = getAdMarkup();
        if (adMarkup != null && (templateHeartbeatCheck = adMarkup.getTemplateHeartbeatCheck()) != null) {
            return templateHeartbeatCheck.booleanValue();
        }
        return false;
    }

    public final boolean isCacheableAssetsRequired() {
        Boolean isCacheableAssetsRequired;
        c adMarkup = getAdMarkup();
        if (adMarkup != null && (isCacheableAssetsRequired = adMarkup.isCacheableAssetsRequired()) != null) {
            return isCacheableAssetsRequired.booleanValue();
        }
        return true;
    }

    public final boolean isClickCoordinatesTrackingEnabled() {
        Boolean clickCoordinatesEnabled;
        c adMarkup = getAdMarkup();
        if (adMarkup != null && (clickCoordinatesEnabled = adMarkup.getClickCoordinatesEnabled()) != null) {
            return clickCoordinatesEnabled.booleanValue();
        }
        return false;
    }

    public final boolean isCriticalAsset(String failingUrl) {
        g templateSettings;
        Map<String, d> cacheableReplacements;
        String str;
        r.g(failingUrl, "failingUrl");
        if (!isNativeTemplateType()) {
            c adMarkup = getAdMarkup();
            if (adMarkup != null) {
                str = adMarkup.getTemplateURL();
            } else {
                str = null;
            }
            if (r.b(str, failingUrl)) {
                return true;
            }
        }
        c adMarkup2 = getAdMarkup();
        if (adMarkup2 != null && (templateSettings = adMarkup2.getTemplateSettings()) != null && (cacheableReplacements = templateSettings.getCacheableReplacements()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, d> entry : cacheableReplacements.entrySet()) {
                if (r.b(entry.getValue().getUrl(), failingUrl)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return !linkedHashMap.isEmpty();
        }
        return false;
    }

    public final boolean isNativeTemplateType() {
        return r.b(templateType(), "native");
    }

    public final boolean omEnabled() {
        i viewAbility;
        j om2;
        Boolean isEnabled;
        c adMarkup = getAdMarkup();
        if (adMarkup != null && (viewAbility = adMarkup.getViewAbility()) != null && (om2 = viewAbility.getOm()) != null && (isEnabled = om2.isEnabled()) != null) {
            return isEnabled.booleanValue();
        }
        return false;
    }

    public final String placementId() {
        f ad2 = getAd();
        if (ad2 != null) {
            return ad2.getPlacementReferenceId();
        }
        return null;
    }

    public final void setAdConfig(com.vungle.ads.b bVar) {
        this.adConfig = bVar;
    }

    public final void setAssetFullyDownloaded() {
        this.assetsFullyDownloaded = true;
    }

    public final void setAssetsFullyDownloaded(boolean z10) {
        this.assetsFullyDownloaded = z10;
    }

    public final void setIncentivizedText(String title, String body, String keepWatching, String close) {
        boolean z10;
        boolean z11;
        boolean z12;
        r.g(title, "title");
        r.g(body, "body");
        r.g(keepWatching, "keepWatching");
        r.g(close, "close");
        boolean z13 = true;
        if (title.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.incentivizedTextSettings.put(INCENTIVIZED_TITLE_TEXT, title);
        }
        if (body.length() > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            this.incentivizedTextSettings.put(INCENTIVIZED_BODY_TEXT, body);
        }
        if (keepWatching.length() > 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            this.incentivizedTextSettings.put(INCENTIVIZED_CONTINUE_TEXT, keepWatching);
        }
        if (close.length() <= 0) {
            z13 = false;
        }
        if (z13) {
            this.incentivizedTextSettings.put(INCENTIVIZED_CLOSE_TEXT, close);
        }
    }

    public final void setIncentivizedTextSettings(Map<String, String> map) {
        r.g(map, "<set-?>");
        this.incentivizedTextSettings = map;
    }

    public final void setLogEntry$vungle_ads_release(n nVar) {
        this.logEntry = nVar;
    }

    public final String templateType() {
        c adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getTemplateType();
        }
        return null;
    }

    public final synchronized void updateAdAssetPath(AdAsset adAsset) {
        if (adAsset != null) {
            if (!r.b("template", adAsset.getAdIdentifier())) {
                File file = new File(adAsset.getLocalPath());
                if (file.exists()) {
                    String adIdentifier = adAsset.getAdIdentifier();
                    ConcurrentHashMap<String, String> concurrentHashMap = this.mraidFiles;
                    concurrentHashMap.put(adIdentifier, FILE_SCHEME + file.getPath());
                }
            }
        }
    }

    public /* synthetic */ a(int i10, List list, ConfigPayload configPayload, ConcurrentHashMap concurrentHashMap, Map map, boolean z10, a2 a2Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, C0472a.INSTANCE.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.ads = null;
        } else {
            this.ads = list;
        }
        if ((i10 & 2) == 0) {
            this.config = null;
        } else {
            this.config = configPayload;
        }
        if ((i10 & 4) == 0) {
            this.mraidFiles = new ConcurrentHashMap<>();
        } else {
            this.mraidFiles = concurrentHashMap;
        }
        if ((i10 & 8) == 0) {
            this.incentivizedTextSettings = new HashMap();
        } else {
            this.incentivizedTextSettings = map;
        }
        if ((i10 & 16) == 0) {
            this.assetsFullyDownloaded = false;
        } else {
            this.assetsFullyDownloaded = z10;
        }
        this.adConfig = null;
        this.logEntry = null;
        this.assetDirectory = null;
    }

    public a(List<f> list, ConfigPayload configPayload) {
        this.ads = list;
        this.config = configPayload;
        this.mraidFiles = new ConcurrentHashMap<>();
        this.incentivizedTextSettings = new HashMap();
    }

    public /* synthetic */ a(List list, ConfigPayload configPayload, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : configPayload);
    }

    public static /* synthetic */ void getAdConfig$annotations() {
    }

    private static /* synthetic */ void getAds$annotations() {
    }

    public static /* synthetic */ void getAssetDirectory$annotations() {
    }

    private static /* synthetic */ void getConfig$annotations() {
    }

    public static /* synthetic */ void getIncentivizedTextSettings$annotations() {
    }

    public static /* synthetic */ void getLogEntry$vungle_ads_release$annotations() {
    }

    private static /* synthetic */ void getMraidFiles$annotations() {
    }
}
