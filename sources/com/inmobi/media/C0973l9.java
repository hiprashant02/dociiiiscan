package com.inmobi.media;

import com.google.api.client.http.UrlEncodedParser;
import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.common.java.net.HttpConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import zendesk.core.Constants;
/* renamed from: com.inmobi.media.l9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C0973l9 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22661a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22662b;

    /* renamed from: c  reason: collision with root package name */
    public final Kc f22663c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f22664d;

    /* renamed from: e  reason: collision with root package name */
    public final InterfaceC0879f5 f22665e;

    /* renamed from: f  reason: collision with root package name */
    public final String f22666f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f22667g;

    /* renamed from: h  reason: collision with root package name */
    public final String f22668h;

    /* renamed from: i  reason: collision with root package name */
    public final HashMap f22669i;

    /* renamed from: j  reason: collision with root package name */
    public final HashMap f22670j;

    /* renamed from: k  reason: collision with root package name */
    public final HashMap f22671k;

    /* renamed from: l  reason: collision with root package name */
    public JSONObject f22672l;

    /* renamed from: m  reason: collision with root package name */
    public String f22673m;

    /* renamed from: n  reason: collision with root package name */
    public C0988m9 f22674n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f22675o;

    /* renamed from: p  reason: collision with root package name */
    public int f22676p;

    /* renamed from: q  reason: collision with root package name */
    public int f22677q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f22678r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f22679s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f22680t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f22681u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f22682v;

    /* renamed from: w  reason: collision with root package name */
    public C0975lb f22683w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f22684x;

    public C0973l9(String requestType, String str, Kc kc2, boolean z10, InterfaceC0879f5 interfaceC0879f5, String requestContentType, boolean z11) {
        kotlin.jvm.internal.r.g(requestType, "requestType");
        kotlin.jvm.internal.r.g(requestContentType, "requestContentType");
        this.f22661a = requestType;
        this.f22662b = str;
        this.f22663c = kc2;
        this.f22664d = z10;
        this.f22665e = interfaceC0879f5;
        this.f22666f = requestContentType;
        this.f22667g = z11;
        this.f22668h = C0973l9.class.getSimpleName();
        this.f22669i = new HashMap();
        this.f22673m = Kb.b();
        this.f22676p = 60000;
        this.f22677q = 60000;
        this.f22678r = true;
        this.f22680t = true;
        this.f22681u = true;
        this.f22682v = true;
        this.f22684x = true;
        if (kotlin.jvm.internal.r.b("GET", requestType)) {
            this.f22670j = new HashMap();
        } else if (kotlin.jvm.internal.r.b("POST", requestType)) {
            this.f22671k = new HashMap();
            this.f22672l = new JSONObject();
        }
    }

    public final void a(jk.l onResponse) {
        kotlin.jvm.internal.r.g(onResponse, "onResponse");
        InterfaceC0879f5 interfaceC0879f5 = this.f22665e;
        if (interfaceC0879f5 != null) {
            String str = this.f22668h;
            StringBuilder a10 = AbstractC0940j6.a(str, "TAG", "executeAsync: ");
            a10.append(this.f22662b);
            ((C0894g5) interfaceC0879f5).a(str, a10.toString());
        }
        e();
        if (!this.f22664d) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22665e;
            if (interfaceC0879f52 != null) {
                String TAG = this.f22668h;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f52).c(TAG, "Dropping REQUEST FOR GDPR");
            }
            C0988m9 c0988m9 = new C0988m9();
            c0988m9.f22720c = new C0928i9(EnumC0833c4.f22314j, "Network Request dropped as current request is not GDPR compliant.");
            onResponse.invoke(c0988m9);
            return;
        }
        C0990mb request = a();
        C0958k9 responseListener = new C0958k9(this, onResponse);
        kotlin.jvm.internal.r.g(responseListener, "responseListener");
        request.f22734l = responseListener;
        Set set = AbstractC1020ob.f22806a;
        kotlin.jvm.internal.r.g(request, "request");
        kotlin.jvm.internal.r.g(request, "request");
        AbstractC1020ob.f22806a.add(request);
        AbstractC1020ob.a(request, 0L);
    }

    public final C0988m9 b() {
        C1050qb a10;
        EnumC0833c4 enumC0833c4;
        InterfaceC0879f5 interfaceC0879f5 = this.f22665e;
        if (interfaceC0879f5 != null) {
            String str = this.f22668h;
            StringBuilder a11 = AbstractC0940j6.a(str, "TAG", "Executing network request to URL: ");
            a11.append(this.f22662b);
            ((C0894g5) interfaceC0879f5).c(str, a11.toString());
        }
        e();
        if (!this.f22664d) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22665e;
            if (interfaceC0879f52 != null) {
                String TAG = this.f22668h;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f52).c(TAG, "Dropping REQUEST FOR GDPR");
            }
            C0988m9 c0988m9 = new C0988m9();
            c0988m9.f22720c = new C0928i9(EnumC0833c4.f22314j, "Network Request dropped as current request is not GDPR compliant.");
            return c0988m9;
        }
        C0928i9 c0928i9 = null;
        if (this.f22674n != null) {
            InterfaceC0879f5 interfaceC0879f53 = this.f22665e;
            if (interfaceC0879f53 != null) {
                String str2 = this.f22668h;
                StringBuilder a12 = AbstractC0940j6.a(str2, "TAG", "response has been failed before execute - ");
                C0988m9 c0988m92 = this.f22674n;
                if (c0988m92 != null) {
                    c0928i9 = c0988m92.f22720c;
                }
                a12.append(c0928i9);
                ((C0894g5) interfaceC0879f53).c(str2, a12.toString());
            }
            C0988m9 c0988m93 = this.f22674n;
            kotlin.jvm.internal.r.d(c0988m93);
            return c0988m93;
        }
        C0990mb request = a();
        InterfaceC0879f5 interfaceC0879f54 = this.f22665e;
        if (interfaceC0879f54 != null) {
            String str3 = this.f22668h;
            StringBuilder a13 = AbstractC0940j6.a(str3, "TAG", "Making network request to: ");
            a13.append(request.f22723a);
            ((C0894g5) interfaceC0879f54).c(str3, a13.toString());
        }
        kotlin.jvm.internal.r.g(request, "request");
        do {
            a10 = AbstractC0913h9.a(request, (jk.p) null);
            C0928i9 c0928i92 = a10.f22851a;
            if (c0928i92 != null) {
                enumC0833c4 = c0928i92.f22567a;
            } else {
                enumC0833c4 = null;
            }
        } while (enumC0833c4 == EnumC0833c4.f22317m);
        kotlin.jvm.internal.r.g(a10, "<this>");
        C0988m9 response = new C0988m9();
        byte[] value = a10.f22853c;
        if (value != null) {
            kotlin.jvm.internal.r.g(value, "value");
            if (value.length == 0) {
                response.f22719b = new byte[0];
            } else {
                byte[] bArr = new byte[value.length];
                response.f22719b = bArr;
                System.arraycopy(value, 0, bArr, 0, value.length);
            }
        }
        response.f22722e = a10.f22852b;
        response.f22721d = a10.f22855e;
        response.f22720c = a10.f22851a;
        kotlin.jvm.internal.r.g(response, "response");
        kotlin.jvm.internal.r.g(this, "request");
        return response;
    }

    public final String c() {
        String str = this.f22666f;
        if (kotlin.jvm.internal.r.b(str, "application/json")) {
            return String.valueOf(this.f22672l);
        }
        if (kotlin.jvm.internal.r.b(str, UrlEncodedParser.CONTENT_TYPE)) {
            boolean z10 = C1033p9.f22826a;
            C1033p9.a(this.f22671k);
            return C1033p9.a("&", (Map) this.f22671k);
        }
        return "";
    }

    public final String d() {
        boolean w10;
        boolean w11;
        boolean Q;
        int i10;
        boolean z10;
        String str = this.f22662b;
        HashMap hashMap = this.f22670j;
        if (hashMap != null) {
            C1033p9.a(hashMap);
            String a10 = C1033p9.a("&", (Map) this.f22670j);
            InterfaceC0879f5 interfaceC0879f5 = this.f22665e;
            if (interfaceC0879f5 != null) {
                String str2 = this.f22668h;
                ((C0894g5) interfaceC0879f5).c(str2, AbstractC0955k6.a(str2, "TAG", "Get params: ", a10));
            }
            int length = a10.length() - 1;
            int i11 = 0;
            boolean z11 = false;
            while (i11 <= length) {
                if (!z11) {
                    i10 = i11;
                } else {
                    i10 = length;
                }
                if (kotlin.jvm.internal.r.i(a10.charAt(i10), 32) <= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z11) {
                    if (!z10) {
                        z11 = true;
                    } else {
                        i11++;
                    }
                } else if (!z10) {
                    break;
                } else {
                    length--;
                }
            }
            if (a10.subSequence(i11, length + 1).toString().length() > 0) {
                if (str != null) {
                    Q = kotlin.text.x.Q(str, MsalUtils.QUERY_STRING_SYMBOL, false, 2, null);
                    if (!Q) {
                        str = str.concat(MsalUtils.QUERY_STRING_SYMBOL);
                    }
                }
                if (str != null) {
                    w10 = kotlin.text.u.w(str, "&", false, 2, null);
                    if (!w10) {
                        w11 = kotlin.text.u.w(str, MsalUtils.QUERY_STRING_SYMBOL, false, 2, null);
                        if (!w11) {
                            str = str.concat("&");
                        }
                    }
                }
                str = str + a10;
            }
        }
        kotlin.jvm.internal.r.d(str);
        return str;
    }

    public final void e() {
        f();
        this.f22669i.put(Constants.USER_AGENT_HEADER_KEY, Kb.k());
        if (kotlin.jvm.internal.r.b("POST", this.f22661a)) {
            this.f22669i.put("Content-Type", this.f22666f);
            if (this.f22667g) {
                this.f22669i.put("Content-Encoding", "gzip");
            } else {
                this.f22669i.put(HttpConstants.HeaderField.CONTENT_LENGTH, String.valueOf(c().length()));
            }
        }
    }

    public void f() {
        HashMap hashMap;
        JSONObject c10;
        HashMap hashMap2;
        C1084t4 c1084t4 = C1084t4.f22928a;
        c1084t4.j();
        this.f22664d = c1084t4.a(this.f22664d);
        if (kotlin.jvm.internal.r.b("GET", this.f22661a)) {
            HashMap hashMap3 = this.f22670j;
            if (this.f22680t) {
                if (hashMap3 != null) {
                    hashMap3.putAll(C0830c1.f22297e);
                }
                if (hashMap3 != null) {
                    hashMap3.putAll(E3.f21428a.a(this.f22675o));
                }
                if (hashMap3 != null) {
                    hashMap3.putAll(G4.a());
                }
            }
            HashMap hashMap4 = this.f22670j;
            if (this.f22681u) {
                a(hashMap4);
            }
        } else if (kotlin.jvm.internal.r.b("POST", this.f22661a)) {
            HashMap hashMap5 = this.f22671k;
            if (this.f22680t) {
                if (hashMap5 != null) {
                    hashMap5.putAll(C0830c1.f22297e);
                }
                if (hashMap5 != null) {
                    hashMap5.putAll(E3.f21428a.a(this.f22675o));
                }
                if (hashMap5 != null) {
                    hashMap5.putAll(G4.a());
                }
            }
            HashMap hashMap6 = this.f22671k;
            if (this.f22681u) {
                a(hashMap6);
            }
        }
        if (this.f22682v && (c10 = C1084t4.c()) != null) {
            if (kotlin.jvm.internal.r.b("GET", this.f22661a)) {
                HashMap hashMap7 = this.f22670j;
                if (hashMap7 != null) {
                    String jSONObject = c10.toString();
                    kotlin.jvm.internal.r.f(jSONObject, "toString(...)");
                    String str = (String) hashMap7.put("consentObject", jSONObject);
                }
            } else if (kotlin.jvm.internal.r.b("POST", this.f22661a) && (hashMap2 = this.f22671k) != null) {
                String jSONObject2 = c10.toString();
                kotlin.jvm.internal.r.f(jSONObject2, "toString(...)");
                String str2 = (String) hashMap2.put("consentObject", jSONObject2);
            }
        }
        if (this.f22684x) {
            if (kotlin.jvm.internal.r.b("GET", this.f22661a)) {
                HashMap hashMap8 = this.f22670j;
                if (hashMap8 != null) {
                    String str3 = (String) hashMap8.put("u-appsecure", String.valueOf((int) C0830c1.f22298f));
                }
            } else if (kotlin.jvm.internal.r.b("POST", this.f22661a) && (hashMap = this.f22671k) != null) {
                String str4 = (String) hashMap.put("u-appsecure", String.valueOf((int) C0830c1.f22298f));
            }
        }
    }

    public final C0990mb a() {
        EnumC0945jb method;
        String type = this.f22661a;
        kotlin.jvm.internal.r.g(type, "type");
        if (kotlin.jvm.internal.r.b(type, "GET")) {
            method = EnumC0945jb.f22615a;
        } else {
            method = kotlin.jvm.internal.r.b(type, "POST") ? EnumC0945jb.f22616b : EnumC0945jb.f22615a;
        }
        String url = this.f22662b;
        kotlin.jvm.internal.r.d(url);
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(method, "method");
        C0930ib c0930ib = new C0930ib(url, method);
        boolean z10 = C1033p9.f22826a;
        C1033p9.a(this.f22669i);
        HashMap header = this.f22669i;
        kotlin.jvm.internal.r.g(header, "header");
        c0930ib.f22572c = header;
        c0930ib.f22577h = Integer.valueOf(this.f22676p);
        c0930ib.f22578i = Integer.valueOf(this.f22677q);
        c0930ib.f22575f = Boolean.valueOf(this.f22678r);
        c0930ib.f22579j = Boolean.valueOf(this.f22679s);
        C0975lb retryPolicy = this.f22683w;
        if (retryPolicy != null) {
            kotlin.jvm.internal.r.g(retryPolicy, "retryPolicy");
            c0930ib.f22576g = retryPolicy;
        }
        int ordinal = method.ordinal();
        if (ordinal == 0) {
            HashMap queryParams = this.f22670j;
            if (queryParams != null) {
                InterfaceC0879f5 interfaceC0879f5 = this.f22665e;
                if (interfaceC0879f5 != null) {
                    String TAG = this.f22668h;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f5).c(TAG, "getParams " + queryParams);
                }
                kotlin.jvm.internal.r.g(queryParams, "queryParams");
                c0930ib.f22573d = queryParams;
            }
        } else if (ordinal == 1) {
            String postBody = c();
            InterfaceC0879f5 interfaceC0879f52 = this.f22665e;
            if (interfaceC0879f52 != null) {
                String str = this.f22668h;
                ((C0894g5) interfaceC0879f52).c(str, AbstractC0955k6.a(str, "TAG", "httpPostBody ", postBody));
            }
            kotlin.jvm.internal.r.g(postBody, "postBody");
            c0930ib.f22574e = postBody;
        }
        return new C0990mb(c0930ib);
    }

    public /* synthetic */ C0973l9(String str, String str2, Kc kc2, boolean z10, InterfaceC0879f5 interfaceC0879f5, String str3, int i10) {
        this(str, str2, kc2, (i10 & 8) != 0 ? false : z10, interfaceC0879f5, (i10 & 32) != 0 ? UrlEncodedParser.CONTENT_TYPE : str3, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0973l9(String url, InterfaceC0879f5 interfaceC0879f5) {
        this("GET", url, (Kc) null, false, interfaceC0879f5, UrlEncodedParser.CONTENT_TYPE, 64);
        kotlin.jvm.internal.r.g("GET", "requestType");
        kotlin.jvm.internal.r.g(url, "url");
        this.f22682v = false;
    }

    public final void a(HashMap hashMap) {
        T0 b10;
        String a10;
        Kc kc2 = this.f22663c;
        if (kc2 == null || hashMap == null) {
            return;
        }
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        try {
            if (kc2.f21634a.a() && (b10 = Jc.f21599a.b()) != null && (a10 = b10.a()) != null) {
                kotlin.jvm.internal.r.d(a10);
                hashMap3.put("GPID", a10);
            }
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f(Kc.class.getSimpleName(), "getSimpleName(...)");
        }
        String jSONObject = new JSONObject(hashMap3).toString();
        kotlin.jvm.internal.r.f(jSONObject, "toString(...)");
        hashMap2.put("u-id-map", jSONObject);
        hashMap.putAll(hashMap2);
    }
}
