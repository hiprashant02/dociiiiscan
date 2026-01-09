package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.SparseArray;
import android.webkit.URLUtil;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.UUID;
/* renamed from: com.inmobi.media.o6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1015o6 {

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ int f22791i = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f22792a;

    /* renamed from: b  reason: collision with root package name */
    public final C1030p6 f22793b;

    /* renamed from: c  reason: collision with root package name */
    public final InterfaceC0831c2 f22794c;

    /* renamed from: d  reason: collision with root package name */
    public final Ra f22795d;

    /* renamed from: e  reason: collision with root package name */
    public final V1 f22796e;

    /* renamed from: f  reason: collision with root package name */
    public final C1100u6 f22797f;

    /* renamed from: g  reason: collision with root package name */
    public final InterfaceC0879f5 f22798g;

    /* renamed from: h  reason: collision with root package name */
    public int f22799h;

    public C1015o6(Context context, C1030p6 landingPageState, InterfaceC0831c2 interfaceC0831c2, Ra ra2, Aa redirectionValidator, C1100u6 c1100u6, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(landingPageState, "landingPageState");
        kotlin.jvm.internal.r.g(redirectionValidator, "redirectionValidator");
        this.f22792a = context;
        this.f22793b = landingPageState;
        this.f22794c = interfaceC0831c2;
        this.f22795d = ra2;
        this.f22796e = (V1) redirectionValidator;
        this.f22797f = c1100u6;
        this.f22798g = interfaceC0879f5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x01cb, code lost:
        if (r14.equals("DEFAULT") == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01e0, code lost:
        r14 = r9.f22798g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01e2, code lost:
        if (r14 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01e4, code lost:
        kotlin.jvm.internal.r.f("o6", "TAG");
        ((com.inmobi.media.C0894g5) r14).c("o6", "default - internal native");
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01ee, code lost:
        r0 = r9.c(r10, r11, r12, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x012c, code lost:
        if (r14.equals("IN_NATIVE") == false) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d1  */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.inmobi.media.C0985m6 a(com.inmobi.media.C1015o6 r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, com.inmobi.media.C1086t6 r13, boolean r14, int r15) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C1015o6.a(com.inmobi.media.o6, java.lang.String, java.lang.String, java.lang.String, com.inmobi.media.t6, boolean, int):com.inmobi.media.m6");
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    public final C0985m6 b(String str, String str2, String str3, C1086t6 c1086t6) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22798g;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("o6", "TAG");
            ((C0894g5) interfaceC0879f5).c("o6", "In processInMobiNativeBrowserScheme");
        }
        String queryParameter = Uri.parse(str3).getQueryParameter("url");
        if (queryParameter != null && queryParameter.length() != 0) {
            int a10 = AbstractC1139x3.a(this.f22792a, queryParameter, this.f22796e, str, this.f22798g);
            if (c1086t6 != null) {
                c1086t6.f22940g = "EX_NATIVE";
            }
            if (a10 != 0 && a10 != 1) {
                Ra ra2 = this.f22795d;
                if (ra2 != null) {
                    kotlin.jvm.internal.r.g("Invalid URL", "message");
                    ra2.f21940a.a(str2, "Invalid URL", str);
                }
                InterfaceC0879f5 interfaceC0879f52 = this.f22798g;
                if (interfaceC0879f52 != null) {
                    kotlin.jvm.internal.r.f("o6", "TAG");
                    ((C0894g5) interfaceC0879f52).c("o6", "InmobiNativeBrowser scheme url handling failed");
                }
                EnumC0910h6 enumC0910h6 = EnumC0910h6.f22525g;
                C0970l6.a(enumC0910h6, c1086t6, Integer.valueOf(a10), AbstractC0925i6.a(enumC0910h6, "funnelState", this));
                return new C0985m6(2, Integer.valueOf(a10));
            }
            EnumC0910h6 enumC0910h62 = EnumC0910h6.f22524f;
            C0970l6.a(enumC0910h62, c1086t6, (Integer) null, AbstractC0925i6.a(enumC0910h62, "funnelState", this));
            c(str, str2, str3);
            InterfaceC0879f5 interfaceC0879f53 = this.f22798g;
            if (interfaceC0879f53 != null) {
                kotlin.jvm.internal.r.f("o6", "TAG");
                ((C0894g5) interfaceC0879f53).c("o6", "InmobiNativeBrowser scheme url handled successfully");
            }
            return new C0985m6(1);
        }
        Ra ra3 = this.f22795d;
        if (ra3 != null) {
            kotlin.jvm.internal.r.g("Invalid URL", "message");
            ra3.f21940a.a(str2, "Invalid URL", str);
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f22798g;
        if (interfaceC0879f54 != null) {
            kotlin.jvm.internal.r.f("o6", "TAG");
            ((C0894g5) interfaceC0879f54).c("o6", "InMobiNativeBrowserScheme url is Empty or null");
        }
        EnumC0910h6 enumC0910h63 = EnumC0910h6.f22523e;
        C0970l6.a(enumC0910h63, c1086t6, (Integer) 8001, (jk.p) AbstractC0925i6.a(enumC0910h63, "funnelState", this));
        return new C0985m6(3, 8001);
    }

    public final int c(String str, String str2, String str3, C1086t6 c1086t6) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22798g;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("o6", "TAG");
            ((C0894g5) interfaceC0879f5).a("o6", "In processInternalNativeRequest");
        }
        try {
            return d(str, str2, str3, c1086t6);
        } catch (Exception e10) {
            Ra ra2 = this.f22795d;
            if (ra2 != null) {
                kotlin.jvm.internal.r.g("Unexpected error", "message");
                ra2.f21940a.a(str2, "Unexpected error", com.vungle.ads.internal.presenter.i.OPEN);
            }
            I6.a((byte) 1, "InMobi", "Failed to open URL SDK encountered unexpected error");
            InterfaceC0879f5 interfaceC0879f52 = this.f22798g;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).b("o6", Ed.a(e10, AbstractC0940j6.a("o6", "TAG", "SDK encountered unexpected error in handling open() request from creative ")));
            }
            return 9;
        }
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    public final int d(String api, String str, String str2, C1086t6 c1086t6) {
        boolean K;
        kotlin.jvm.internal.r.g(api, "api");
        InterfaceC0879f5 interfaceC0879f5 = this.f22798g;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("o6", AbstractC0955k6.a("o6", "TAG", "processOpenCCTRequest - url - ", str2));
        }
        if (c1086t6 != null) {
            c1086t6.f22940g = "IN_NATIVE";
        }
        if (str2 != null) {
            K = kotlin.text.u.K(str2, "http", false, 2, null);
            if (!K || URLUtil.isValidUrl(str2)) {
                String a10 = AbstractC1069s3.a(this.f22792a);
                try {
                    try {
                        boolean z10 = this.f22793b.f22821c;
                        if (a10 != null && z10) {
                            new C0906h2(str2, null, this.f22792a, this.f22794c, this.f22796e, c1086t6, api).a();
                            InterfaceC0879f5 interfaceC0879f52 = this.f22798g;
                            if (interfaceC0879f52 != null) {
                                kotlin.jvm.internal.r.f("o6", "TAG");
                                ((C0894g5) interfaceC0879f52).c("o6", "Default and Internal Native handled successfully");
                            }
                            return 0;
                        }
                        InterfaceC0879f5 interfaceC0879f53 = this.f22798g;
                        if (interfaceC0879f53 != null) {
                            kotlin.jvm.internal.r.f("o6", "TAG");
                            ((C0894g5) interfaceC0879f53).a("o6", "ChromeCustomTab fallback to Embedded");
                        }
                        return a(str2, api, c1086t6);
                    } catch (Exception unused) {
                        int a11 = AbstractC1124w2.a(this.f22792a, str2, (Aa) this.f22796e, api);
                        if (a11 == 0 || a11 == 1) {
                            Ra ra2 = this.f22795d;
                            if (ra2 != null) {
                                Ya.a(ra2.f21940a, api, str, str2);
                            }
                            Ra ra3 = this.f22795d;
                            if (ra3 != null) {
                                ra3.f21940a.getListener().a();
                            }
                            if (c1086t6 != null) {
                                c1086t6.f22940g = "EX_NATIVE";
                            }
                            EnumC0910h6 funnelState = EnumC0910h6.f22524f;
                            kotlin.jvm.internal.r.g(funnelState, "funnelState");
                            C0970l6.a(funnelState, c1086t6, (Integer) null, new C1000n6(this));
                            return a11;
                        }
                        return a11;
                    }
                } catch (Exception e10) {
                    InterfaceC0879f5 interfaceC0879f54 = this.f22798g;
                    if (interfaceC0879f54 != null) {
                        kotlin.jvm.internal.r.f("o6", "TAG");
                        ((C0894g5) interfaceC0879f54).a("o6", "Exception occurred while opening External ", e10);
                    }
                    return 9;
                }
            }
        }
        InterfaceC0879f5 interfaceC0879f55 = this.f22798g;
        if (interfaceC0879f55 != null) {
            kotlin.jvm.internal.r.f("o6", "TAG");
            ((C0894g5) interfaceC0879f55).c("o6", api + " called with invalid url (" + str2 + ')');
        }
        Ra ra4 = this.f22795d;
        if (ra4 != null) {
            kotlin.jvm.internal.r.g("Invalid URL", "message");
            ra4.f21940a.a(str, "Invalid URL", api);
        }
        EnumC0910h6 enumC0910h6 = EnumC0910h6.f22523e;
        C0970l6.a(enumC0910h6, c1086t6, (Integer) 3, (jk.p) AbstractC0925i6.a(enumC0910h6, "funnelState", this));
        return 3;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    public final void e(String str, String str2, String str3, C1086t6 c1086t6) {
        try {
            AbstractC1124w2.a(this.f22792a, str2, (Aa) this.f22796e, "openExternal");
            EnumC0910h6 enumC0910h6 = EnumC0910h6.f22524f;
            C0970l6.a(enumC0910h6, c1086t6, (Integer) null, AbstractC0925i6.a(enumC0910h6, "funnelState", this));
            c("openExternal", str, str2);
        } catch (ActivityNotFoundException e10) {
            a(this, str, str2, str3, c1086t6, e10);
        } catch (NullPointerException e11) {
            a(this, str, str2, str3, c1086t6, e11);
        } catch (URISyntaxException e12) {
            a(this, str, str2, str3, c1086t6, e12);
        } catch (Exception e13) {
            EnumC0910h6 enumC0910h62 = EnumC0910h6.f22525g;
            C0970l6.a(enumC0910h62, c1086t6, (Integer) 9, (jk.p) AbstractC0925i6.a(enumC0910h62, "funnelState", this));
            Ra ra2 = this.f22795d;
            if (ra2 != null) {
                kotlin.jvm.internal.r.g("Unexpected error", "message");
                ra2.f21940a.a(str, "Unexpected error", "openExternal");
            }
            kotlin.jvm.internal.r.f("o6", "TAG");
            I6.a((byte) 1, "o6", "Could not open URL SDK encountered an unexpected error");
            InterfaceC0879f5 interfaceC0879f5 = this.f22798g;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("o6", Ed.a(e13, AbstractC0940j6.a("o6", "TAG", "SDK encountered unexpected error in handling openExternal() request from creative ")));
            }
        }
    }

    public final void c(String str, String str2, String str3) {
        Ra ra2 = this.f22795d;
        if (ra2 != null) {
            ra2.f21940a.getListener().a();
        }
        Ra ra3 = this.f22795d;
        if (ra3 != null) {
            Ya.a(ra3.f21940a, str, str2, str3);
        }
    }

    public final void b(String str, String str2, String str3) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22798g;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("o6", "TAG");
            ((C0894g5) interfaceC0879f5).c("o6", str + " called with invalid url (" + str3 + ')');
        }
        Ra ra2 = this.f22795d;
        if (ra2 != null) {
            kotlin.jvm.internal.r.g("Invalid URL", "message");
            ra2.f21940a.a(str2, "Invalid URL", str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
        if (a(r21, r22, r23, r24).f22710a == 1) goto L12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0127 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0129  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(java.lang.String r21, java.lang.String r22, java.lang.String r23, com.inmobi.media.C1086t6 r24, com.inmobi.media.C0891g2 r25) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C1015o6.a(java.lang.String, java.lang.String, java.lang.String, com.inmobi.media.t6, com.inmobi.media.g2):int");
    }

    public final C0985m6 a(String str, String str2, String str3, C1086t6 c1086t6) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22798g;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("o6", "TAG");
            ((C0894g5) interfaceC0879f5).a("o6", "In processInMobiDeepLinkScheme");
        }
        Uri parse = Uri.parse(str3);
        int a10 = a(str, parse.getQueryParameter("primaryUrl"), parse.getQueryParameter("primaryTrackingUrl"));
        if (a10 != 0 && a10 != 1) {
            int a11 = a(str, parse.getQueryParameter("fallbackUrl"), parse.getQueryParameter("fallbackTrackingUrl"));
            if (c1086t6 != null) {
                c1086t6.f22940g = "EX_NATIVE";
            }
            if (a11 != 0 && a11 != 1) {
                Ra ra2 = this.f22795d;
                if (ra2 != null) {
                    kotlin.jvm.internal.r.g("Invalid URL", "message");
                    ra2.f21940a.a(str2, "Invalid URL", str);
                }
                InterfaceC0879f5 interfaceC0879f52 = this.f22798g;
                if (interfaceC0879f52 != null) {
                    kotlin.jvm.internal.r.f("o6", "TAG");
                    ((C0894g5) interfaceC0879f52).c("o6", "InMobiDeepLinkScheme Fallback Url handling failed");
                }
                EnumC0910h6 enumC0910h6 = EnumC0910h6.f22525g;
                C0970l6.a(enumC0910h6, c1086t6, Integer.valueOf(a11), AbstractC0925i6.a(enumC0910h6, "funnelState", this));
                return new C0985m6(2, Integer.valueOf(a11));
            }
            InterfaceC0879f5 interfaceC0879f53 = this.f22798g;
            if (interfaceC0879f53 != null) {
                kotlin.jvm.internal.r.f("o6", "TAG");
                ((C0894g5) interfaceC0879f53).c("o6", "InMobiDeepLinkScheme Fallback Url handled successfully");
            }
            EnumC0910h6 enumC0910h62 = EnumC0910h6.f22524f;
            C0970l6.a(enumC0910h62, c1086t6, (Integer) null, AbstractC0925i6.a(enumC0910h62, "funnelState", this));
            c(str, str2, str3);
            return new C0985m6(1);
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f22798g;
        if (interfaceC0879f54 != null) {
            kotlin.jvm.internal.r.f("o6", "TAG");
            ((C0894g5) interfaceC0879f54).c("o6", "InMobiDeepLinkScheme Primary Url handled successfully");
        }
        if (c1086t6 != null) {
            c1086t6.f22940g = "EX_NATIVE";
        }
        EnumC0910h6 enumC0910h63 = EnumC0910h6.f22524f;
        C0970l6.a(enumC0910h63, c1086t6, (Integer) null, AbstractC0925i6.a(enumC0910h63, "funnelState", this));
        c(str, str2, str3);
        return new C0985m6(1);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    public final int a(String str, String str2, String str3) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22798g;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("o6", "TAG");
            ((C0894g5) interfaceC0879f5).c("o6", "inMobiDeepLinkSchemeUrlHandled - url - " + str2 + " trackingUrl " + str3);
        }
        if (str2 != null && str2.length() != 0) {
            int a10 = AbstractC1139x3.a(this.f22792a, str2, this.f22796e, str, this.f22798g);
            if (a10 != 0 && a10 != 1) {
                InterfaceC0879f5 interfaceC0879f52 = this.f22798g;
                if (interfaceC0879f52 != null) {
                    kotlin.jvm.internal.r.f("o6", "TAG");
                    ((C0894g5) interfaceC0879f52).c("o6", "InMobiDeepLinkScheme scheme applink/http url handling failed");
                    return a10;
                }
                return a10;
            }
            if (AbstractC1152y2.a(str3)) {
                C1096u2 c1096u2 = C1096u2.f22993a;
                kotlin.jvm.internal.r.d(str3);
                c1096u2.a(str3, true, this.f22798g);
            } else {
                InterfaceC0879f5 interfaceC0879f53 = this.f22798g;
                if (interfaceC0879f53 != null) {
                    kotlin.jvm.internal.r.f("o6", "TAG");
                    ((C0894g5) interfaceC0879f53).b("o6", "InMobiDeepLinkScheme scheme tracking url handling is invalid ");
                }
            }
            InterfaceC0879f5 interfaceC0879f54 = this.f22798g;
            if (interfaceC0879f54 != null) {
                kotlin.jvm.internal.r.f("o6", "TAG");
                ((C0894g5) interfaceC0879f54).c("o6", "InMobiDeepLinkScheme scheme applink/http url handled successfully");
            }
            return 0;
        }
        InterfaceC0879f5 interfaceC0879f55 = this.f22798g;
        if (interfaceC0879f55 != null) {
            kotlin.jvm.internal.r.f("o6", "TAG");
            ((C0894g5) interfaceC0879f55).b("o6", "InMobiDeepLinkScheme url is Empty or null");
            return 2;
        }
        return 2;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    public final int a(String url, String api, C1086t6 c1086t6) {
        C1086t6 c1086t62;
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(api, "api");
        if (c1086t6 != null) {
            c1086t6.f22940g = "IN_CUSTOM";
        }
        if (url.length() == 0) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22798g;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("o6", "TAG");
                ((C0894g5) interfaceC0879f5).b("o6", "processOpenEmbeddedRequest failed due to empty URL");
            }
            EnumC0910h6 enumC0910h6 = EnumC0910h6.f22523e;
            C0970l6.a(enumC0910h6, c1086t6, (Integer) null, AbstractC0925i6.a(enumC0910h6, "funnelState", this));
            return 2;
        } else if (AbstractC0935j1.a(this.f22792a, url, this.f22796e, api, this.f22798g)) {
            return 0;
        } else {
            Uri parse = Uri.parse(url);
            kotlin.jvm.internal.r.f(parse, "parse(...)");
            if (AbstractC1124w2.a(parse)) {
                Intent intent = new Intent(this.f22792a, InMobiAdActivity.class);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", url);
                intent.putExtra("viewTouchTimestamp", this.f22796e.getViewTouchTimestamp());
                if (c1086t6 != null) {
                    C1100u6 landingPageTelemetryMetaData = c1086t6.f22934a;
                    String urlType = c1086t6.f22935b;
                    int i10 = c1086t6.f22936c;
                    long j10 = c1086t6.f22937d;
                    kotlin.jvm.internal.r.g(landingPageTelemetryMetaData, "landingPageTelemetryMetaData");
                    kotlin.jvm.internal.r.g(urlType, "urlType");
                    c1086t62 = new C1086t6(landingPageTelemetryMetaData, urlType, i10, j10);
                    EnumC0910h6 enumC0910h62 = EnumC0910h6.f22522d;
                    c1086t62.f22939f = 2;
                    xj.e0 e0Var = xj.e0.f54843a;
                } else {
                    c1086t62 = null;
                }
                intent.putExtra("lpTelemetryControlInfo", c1086t62);
                InterfaceC0879f5 obj = this.f22798g;
                if (obj != null) {
                    String uuid = UUID.randomUUID().toString();
                    kotlin.jvm.internal.r.f(uuid, "toString(...)");
                    HashMap hashMap = S4.f21960a;
                    String key = uuid.toString();
                    kotlin.jvm.internal.r.g(key, "key");
                    kotlin.jvm.internal.r.g(obj, "obj");
                    S4.f21960a.put(key, new WeakReference(obj));
                    intent.putExtra("loggerCacheKey", uuid);
                }
                Ra ra2 = this.f22795d;
                if (ra2 != null) {
                    kotlin.jvm.internal.r.g(intent, "intent");
                    intent.putExtra(ImpressionData.IMPRESSION_DATA_KEY_CREATIVE_ID, ra2.f21940a.getCreativeId());
                    intent.putExtra("impressionId", ra2.f21940a.getImpressionId());
                    intent.putExtra(com.ironsource.b9.f23485j, ra2.f21940a.getPlacementId());
                    SparseArray sparseArray = InMobiAdActivity.f21270k;
                    Ya ya2 = ra2.f21940a;
                    InMobiAdActivity.f21271l = ya2;
                    Kb.f21625a.a(ya2.getContainerContext(), intent);
                }
                EnumC0910h6 enumC0910h63 = EnumC0910h6.f22524f;
                C0970l6.a(enumC0910h63, c1086t6, (Integer) null, AbstractC0925i6.a(enumC0910h63, "funnelState", this));
                Ra ra3 = this.f22795d;
                if (ra3 != null) {
                    Ya.a(ra3.f21940a, null, null, url);
                }
                return 1;
            }
            InterfaceC0879f5 interfaceC0879f52 = this.f22798g;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("o6", "TAG");
                ((C0894g5) interfaceC0879f52).b("o6", "Embedded request unable to handle ".concat(url));
            }
            return 10;
        }
    }

    public static final void a(C1015o6 c1015o6, String str, String str2, String str3, C1086t6 c1086t6, Exception exc) {
        InterfaceC0879f5 interfaceC0879f5 = c1015o6.f22798g;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).b("o6", Ed.a(exc, AbstractC0940j6.a("o6", "TAG", "Error message in processing openExternal: ")));
        }
        Ra ra2 = c1015o6.f22795d;
        if (ra2 != null) {
            StringBuilder sb2 = new StringBuilder("Cannot resolve URI (");
            try {
                String encode = URLEncoder.encode(str2, "UTF-8");
                kotlin.jvm.internal.r.d(encode);
                str2 = encode;
            } catch (UnsupportedEncodingException unused) {
            }
            sb2.append(str2);
            sb2.append(')');
            String message = sb2.toString();
            kotlin.jvm.internal.r.g(message, "message");
            ra2.f21940a.a(str, message, "openExternal");
        }
        if (str3 != null) {
            c1015o6.e(str, str3, null, c1086t6);
        }
    }
}
