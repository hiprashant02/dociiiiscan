package com.ironsource;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.webkit.WebView;
import com.ironsource.b9;
import org.json.JSONObject;
import xj.p;
/* loaded from: classes4.dex */
public final class sh {

    /* renamed from: a  reason: collision with root package name */
    private final String f27597a;

    /* renamed from: b  reason: collision with root package name */
    private final String f27598b;

    /* renamed from: c  reason: collision with root package name */
    private final String f27599c;

    /* renamed from: d  reason: collision with root package name */
    private final String f27600d;

    /* renamed from: e  reason: collision with root package name */
    private final Drawable f27601e;

    /* renamed from: f  reason: collision with root package name */
    private final WebView f27602f;

    /* renamed from: g  reason: collision with root package name */
    private final View f27603g;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final ji f27604a;

        /* renamed from: b  reason: collision with root package name */
        private final b3 f27605b;

        public a(ji imageLoader, b3 adViewManagement) {
            kotlin.jvm.internal.r.g(imageLoader, "imageLoader");
            kotlin.jvm.internal.r.g(adViewManagement, "adViewManagement");
            this.f27604a = imageLoader;
            this.f27605b = adViewManagement;
        }

        private final xj.p<Drawable> b(String str) {
            if (str == null) {
                return null;
            }
            return xj.p.a(this.f27604a.a(str));
        }

        public final b a(Context activityContext, JSONObject json) {
            String str;
            String str2;
            String str3;
            String str4;
            String b10;
            String b11;
            String b12;
            String b13;
            kotlin.jvm.internal.r.g(activityContext, "activityContext");
            kotlin.jvm.internal.r.g(json, "json");
            JSONObject optJSONObject = json.optJSONObject(b9.h.D0);
            if (optJSONObject != null) {
                b13 = th.b(optJSONObject, b9.h.K0);
                str = b13;
            } else {
                str = null;
            }
            JSONObject optJSONObject2 = json.optJSONObject(b9.h.F0);
            if (optJSONObject2 != null) {
                b12 = th.b(optJSONObject2, b9.h.K0);
                str2 = b12;
            } else {
                str2 = null;
            }
            JSONObject optJSONObject3 = json.optJSONObject(b9.h.E0);
            if (optJSONObject3 != null) {
                b11 = th.b(optJSONObject3, b9.h.K0);
                str3 = b11;
            } else {
                str3 = null;
            }
            JSONObject optJSONObject4 = json.optJSONObject(b9.h.G0);
            if (optJSONObject4 != null) {
                b10 = th.b(optJSONObject4, b9.h.K0);
                str4 = b10;
            } else {
                str4 = null;
            }
            JSONObject optJSONObject5 = json.optJSONObject(b9.h.H0);
            String b14 = optJSONObject5 != null ? th.b(optJSONObject5, "url") : null;
            JSONObject optJSONObject6 = json.optJSONObject(b9.h.I0);
            String b15 = optJSONObject6 != null ? th.b(optJSONObject6, "adViewId") : null;
            JSONObject optJSONObject7 = json.optJSONObject(b9.h.J0);
            return new b(new b.a(str, str2, str3, str4, b(b14), a(b15), vp.f28158a.a(activityContext, optJSONObject7 != null ? th.b(optJSONObject7, "url") : null, this.f27604a)));
        }

        private final xj.p<WebView> a(String str) {
            Object b10;
            if (str == null) {
                return null;
            }
            wh a10 = this.f27605b.a(str);
            WebView presentingView = a10 != null ? a10.getPresentingView() : null;
            if (presentingView == null) {
                p.a aVar = xj.p.f54856b;
                b10 = xj.p.b(xj.q.a(new Exception("missing adview for id: '" + str + '\'')));
            } else {
                b10 = xj.p.b(presentingView);
            }
            return xj.p.a(b10);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final a f27606a;

        /* loaded from: classes4.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private final String f27607a;

            /* renamed from: b  reason: collision with root package name */
            private final String f27608b;

            /* renamed from: c  reason: collision with root package name */
            private final String f27609c;

            /* renamed from: d  reason: collision with root package name */
            private final String f27610d;

            /* renamed from: e  reason: collision with root package name */
            private final xj.p<Drawable> f27611e;

            /* renamed from: f  reason: collision with root package name */
            private final xj.p<WebView> f27612f;

            /* renamed from: g  reason: collision with root package name */
            private final View f27613g;

            /* JADX WARN: Multi-variable type inference failed */
            public a(String str, String str2, String str3, String str4, xj.p<? extends Drawable> pVar, xj.p<? extends WebView> pVar2, View privacyIcon) {
                kotlin.jvm.internal.r.g(privacyIcon, "privacyIcon");
                this.f27607a = str;
                this.f27608b = str2;
                this.f27609c = str3;
                this.f27610d = str4;
                this.f27611e = pVar;
                this.f27612f = pVar2;
                this.f27613g = privacyIcon;
            }

            public static /* synthetic */ a a(a aVar, String str, String str2, String str3, String str4, xj.p pVar, xj.p pVar2, View view, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = aVar.f27607a;
                }
                if ((i10 & 2) != 0) {
                    str2 = aVar.f27608b;
                }
                String str5 = str2;
                if ((i10 & 4) != 0) {
                    str3 = aVar.f27609c;
                }
                String str6 = str3;
                if ((i10 & 8) != 0) {
                    str4 = aVar.f27610d;
                }
                String str7 = str4;
                xj.p<Drawable> pVar3 = pVar;
                if ((i10 & 16) != 0) {
                    pVar3 = aVar.f27611e;
                }
                xj.p pVar4 = pVar3;
                xj.p<WebView> pVar5 = pVar2;
                if ((i10 & 32) != 0) {
                    pVar5 = aVar.f27612f;
                }
                xj.p pVar6 = pVar5;
                if ((i10 & 64) != 0) {
                    view = aVar.f27613g;
                }
                return aVar.a(str, str5, str6, str7, pVar4, pVar6, view);
            }

            public final String b() {
                return this.f27608b;
            }

            public final String c() {
                return this.f27609c;
            }

            public final String d() {
                return this.f27610d;
            }

            public final xj.p<Drawable> e() {
                return this.f27611e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                if (kotlin.jvm.internal.r.b(this.f27607a, aVar.f27607a) && kotlin.jvm.internal.r.b(this.f27608b, aVar.f27608b) && kotlin.jvm.internal.r.b(this.f27609c, aVar.f27609c) && kotlin.jvm.internal.r.b(this.f27610d, aVar.f27610d) && kotlin.jvm.internal.r.b(this.f27611e, aVar.f27611e) && kotlin.jvm.internal.r.b(this.f27612f, aVar.f27612f) && kotlin.jvm.internal.r.b(this.f27613g, aVar.f27613g)) {
                    return true;
                }
                return false;
            }

            public final xj.p<WebView> f() {
                return this.f27612f;
            }

            public final View g() {
                return this.f27613g;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final sh h() {
                Drawable drawable;
                String str = this.f27607a;
                String str2 = this.f27608b;
                String str3 = this.f27609c;
                String str4 = this.f27610d;
                xj.p<Drawable> pVar = this.f27611e;
                WebView webView = null;
                if (pVar != null) {
                    Object j10 = pVar.j();
                    if (xj.p.g(j10)) {
                        j10 = null;
                    }
                    drawable = (Drawable) j10;
                } else {
                    drawable = null;
                }
                xj.p<WebView> pVar2 = this.f27612f;
                if (pVar2 != null) {
                    Object j11 = pVar2.j();
                    if (!xj.p.g(j11)) {
                        webView = j11;
                    }
                    webView = webView;
                }
                return new sh(str, str2, str3, str4, drawable, webView, this.f27613g);
            }

            public int hashCode() {
                int hashCode;
                int hashCode2;
                int hashCode3;
                int hashCode4;
                int f10;
                String str = this.f27607a;
                int i10 = 0;
                if (str == null) {
                    hashCode = 0;
                } else {
                    hashCode = str.hashCode();
                }
                int i11 = hashCode * 31;
                String str2 = this.f27608b;
                if (str2 == null) {
                    hashCode2 = 0;
                } else {
                    hashCode2 = str2.hashCode();
                }
                int i12 = (i11 + hashCode2) * 31;
                String str3 = this.f27609c;
                if (str3 == null) {
                    hashCode3 = 0;
                } else {
                    hashCode3 = str3.hashCode();
                }
                int i13 = (i12 + hashCode3) * 31;
                String str4 = this.f27610d;
                if (str4 == null) {
                    hashCode4 = 0;
                } else {
                    hashCode4 = str4.hashCode();
                }
                int i14 = (i13 + hashCode4) * 31;
                xj.p<Drawable> pVar = this.f27611e;
                if (pVar == null) {
                    f10 = 0;
                } else {
                    f10 = xj.p.f(pVar.j());
                }
                int i15 = (i14 + f10) * 31;
                xj.p<WebView> pVar2 = this.f27612f;
                if (pVar2 != null) {
                    i10 = xj.p.f(pVar2.j());
                }
                return ((i15 + i10) * 31) + this.f27613g.hashCode();
            }

            public final String i() {
                return this.f27608b;
            }

            public final String j() {
                return this.f27609c;
            }

            public final String k() {
                return this.f27610d;
            }

            public final xj.p<Drawable> l() {
                return this.f27611e;
            }

            public final xj.p<WebView> m() {
                return this.f27612f;
            }

            public final View n() {
                return this.f27613g;
            }

            public final String o() {
                return this.f27607a;
            }

            public String toString() {
                return "Data(title=" + this.f27607a + ", advertiser=" + this.f27608b + ", body=" + this.f27609c + ", cta=" + this.f27610d + ", icon=" + this.f27611e + ", media=" + this.f27612f + ", privacyIcon=" + this.f27613g + ')';
            }

            public final a a(String str, String str2, String str3, String str4, xj.p<? extends Drawable> pVar, xj.p<? extends WebView> pVar2, View privacyIcon) {
                kotlin.jvm.internal.r.g(privacyIcon, "privacyIcon");
                return new a(str, str2, str3, str4, pVar, pVar2, privacyIcon);
            }

            public final String a() {
                return this.f27607a;
            }
        }

        public b(a data) {
            kotlin.jvm.internal.r.g(data, "data");
            this.f27606a = data;
        }

        public final a a() {
            return this.f27606a;
        }

        public final JSONObject b() {
            JSONObject jSONObject = new JSONObject();
            if (this.f27606a.o() != null) {
                a(jSONObject, b9.h.D0);
            }
            if (this.f27606a.i() != null) {
                a(jSONObject, b9.h.F0);
            }
            if (this.f27606a.j() != null) {
                a(jSONObject, b9.h.E0);
            }
            if (this.f27606a.k() != null) {
                a(jSONObject, b9.h.G0);
            }
            xj.p<Drawable> l10 = this.f27606a.l();
            if (l10 != null) {
                a(jSONObject, b9.h.H0, l10.j());
            }
            xj.p<WebView> m10 = this.f27606a.m();
            if (m10 != null) {
                a(jSONObject, b9.h.I0, m10.j());
            }
            return jSONObject;
        }

        private static final void a(JSONObject jSONObject, String str) {
            jSONObject.put(str, new JSONObject().put("success", true));
        }

        private static final <T> void a(JSONObject jSONObject, String str, Object obj) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", xj.p.h(obj));
            Throwable e10 = xj.p.e(obj);
            if (e10 != null) {
                String message = e10.getMessage();
                if (message == null) {
                    message = "unknown reason";
                }
                jSONObject2.put("reason", message);
            }
            xj.e0 e0Var = xj.e0.f54843a;
            jSONObject.put(str, jSONObject2);
        }
    }

    public sh(String str, String str2, String str3, String str4, Drawable drawable, WebView webView, View privacyIcon) {
        kotlin.jvm.internal.r.g(privacyIcon, "privacyIcon");
        this.f27597a = str;
        this.f27598b = str2;
        this.f27599c = str3;
        this.f27600d = str4;
        this.f27601e = drawable;
        this.f27602f = webView;
        this.f27603g = privacyIcon;
    }

    public static /* synthetic */ sh a(sh shVar, String str, String str2, String str3, String str4, Drawable drawable, WebView webView, View view, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = shVar.f27597a;
        }
        if ((i10 & 2) != 0) {
            str2 = shVar.f27598b;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = shVar.f27599c;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = shVar.f27600d;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            drawable = shVar.f27601e;
        }
        Drawable drawable2 = drawable;
        if ((i10 & 32) != 0) {
            webView = shVar.f27602f;
        }
        WebView webView2 = webView;
        if ((i10 & 64) != 0) {
            view = shVar.f27603g;
        }
        return shVar.a(str, str5, str6, str7, drawable2, webView2, view);
    }

    public final String b() {
        return this.f27598b;
    }

    public final String c() {
        return this.f27599c;
    }

    public final String d() {
        return this.f27600d;
    }

    public final Drawable e() {
        return this.f27601e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh)) {
            return false;
        }
        sh shVar = (sh) obj;
        if (kotlin.jvm.internal.r.b(this.f27597a, shVar.f27597a) && kotlin.jvm.internal.r.b(this.f27598b, shVar.f27598b) && kotlin.jvm.internal.r.b(this.f27599c, shVar.f27599c) && kotlin.jvm.internal.r.b(this.f27600d, shVar.f27600d) && kotlin.jvm.internal.r.b(this.f27601e, shVar.f27601e) && kotlin.jvm.internal.r.b(this.f27602f, shVar.f27602f) && kotlin.jvm.internal.r.b(this.f27603g, shVar.f27603g)) {
            return true;
        }
        return false;
    }

    public final WebView f() {
        return this.f27602f;
    }

    public final View g() {
        return this.f27603g;
    }

    public final String h() {
        return this.f27598b;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        String str = this.f27597a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f27598b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f27599c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f27600d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Drawable drawable = this.f27601e;
        if (drawable == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = drawable.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        WebView webView = this.f27602f;
        if (webView != null) {
            i10 = webView.hashCode();
        }
        return ((i15 + i10) * 31) + this.f27603g.hashCode();
    }

    public final String i() {
        return this.f27599c;
    }

    public final String j() {
        return this.f27600d;
    }

    public final Drawable k() {
        return this.f27601e;
    }

    public final WebView l() {
        return this.f27602f;
    }

    public final View m() {
        return this.f27603g;
    }

    public final String n() {
        return this.f27597a;
    }

    public String toString() {
        return "ISNNativeAdData(title=" + this.f27597a + ", advertiser=" + this.f27598b + ", body=" + this.f27599c + ", cta=" + this.f27600d + ", icon=" + this.f27601e + ", mediaView=" + this.f27602f + ", privacyIcon=" + this.f27603g + ')';
    }

    public final sh a(String str, String str2, String str3, String str4, Drawable drawable, WebView webView, View privacyIcon) {
        kotlin.jvm.internal.r.g(privacyIcon, "privacyIcon");
        return new sh(str, str2, str3, str4, drawable, webView, privacyIcon);
    }

    public final String a() {
        return this.f27597a;
    }
}
