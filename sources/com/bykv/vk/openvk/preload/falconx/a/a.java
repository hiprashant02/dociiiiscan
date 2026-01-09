package com.bykv.vk.openvk.preload.falconx.a;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceResponse;
import com.bykv.vk.openvk.preload.a.b.a.m;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.h;
import com.bykv.vk.openvk.preload.a.i;
import com.bykv.vk.openvk.preload.a.j;
import com.bykv.vk.openvk.preload.a.o;
import com.bykv.vk.openvk.preload.b.b.b;
import com.bykv.vk.openvk.preload.b.d;
import com.ironsource.b9;
import com.ironsource.cc;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
/* compiled from: WebResourceUtils.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<? extends d<?, ?>>, b> f10368a = new HashMap();

    public static WebResourceResponse a(InputStream inputStream, Map<String, String> map) {
        if (inputStream != null) {
            try {
                String str = map.get("content-type");
                String[] strArr = new String[0];
                if (TextUtils.isEmpty(str)) {
                    str = map.get("Content-Type");
                }
                if (!TextUtils.isEmpty(str) && str != null) {
                    str = str.replace(TokenAuthenticationScheme.SCHEME_DELIMITER, "");
                    strArr = str.split(AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER);
                }
                String str2 = "";
                String str3 = str2;
                for (String str4 : strArr) {
                    if (!TextUtils.isEmpty(str4)) {
                        int indexOf = str4.indexOf(b9.i.f23662b);
                        if (indexOf == -1) {
                            str2 = str4;
                        } else if (str4.contains(cc.M)) {
                            str3 = str4.substring(indexOf + 1);
                        }
                    }
                }
                if (str != null ? str.contains("font/ttf") : false) {
                    return new WebResourceResponse(str2, str3, 200, "OK", map, inputStream);
                }
                WebResourceResponse webResourceResponse = new WebResourceResponse(str2, str3, inputStream);
                webResourceResponse.setResponseHeaders(map);
                return webResourceResponse;
            } catch (Throwable th2) {
                Log.e("WebResourceUtils", "getResponseWithHeaders error", th2);
                return null;
            }
        }
        return null;
    }

    public final void a(Class<? extends d<?, ?>> cls, com.bykv.vk.openvk.preload.b.b.a aVar) {
        synchronized (this.f10368a) {
            b bVar = this.f10368a.get(cls);
            if (bVar == null) {
                bVar = new b(new com.bykv.vk.openvk.preload.b.b.a[0]);
                this.f10368a.put(cls, bVar);
            }
            bVar.a(aVar);
        }
    }

    public final com.bykv.vk.openvk.preload.b.b.a a(Class<? extends d<?, ?>> cls) {
        b bVar;
        synchronized (this.f10368a) {
            bVar = this.f10368a.get(cls);
        }
        return bVar;
    }

    public static <T> T a(T t10) {
        t10.getClass();
        return t10;
    }

    public static void a(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException();
        }
    }

    public static DateFormat a(int i10, int i11) {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder();
        if (i10 == 0) {
            str = "EEEE, MMMM d, yyyy";
        } else if (i10 == 1) {
            str = "MMMM d, yyyy";
        } else if (i10 == 2) {
            str = "MMM d, yyyy";
        } else if (i10 != 3) {
            throw new IllegalArgumentException("Unknown DateFormat style: ".concat(String.valueOf(i10)));
        } else {
            str = "M/d/yy";
        }
        sb2.append(str);
        sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
        if (i11 == 0 || i11 == 1) {
            str2 = "h:mm:ss a z";
        } else if (i11 == 2) {
            str2 = "h:mm:ss a";
        } else if (i11 != 3) {
            throw new IllegalArgumentException("Unknown DateFormat style: ".concat(String.valueOf(i11)));
        } else {
            str2 = "h:mm a";
        }
        sb2.append(str2);
        return new SimpleDateFormat(sb2.toString(), Locale.US);
    }

    public static h a(com.bykv.vk.openvk.preload.a.d.a aVar) {
        boolean z10;
        try {
            try {
                aVar.f();
                z10 = false;
            } catch (EOFException e10) {
                e = e10;
                z10 = true;
            }
            try {
                return m.A.a(aVar);
            } catch (EOFException e11) {
                e = e11;
                if (z10) {
                    return j.f10331a;
                }
                throw new o(e);
            }
        } catch (com.bykv.vk.openvk.preload.a.d.d e12) {
            throw new o(e12);
        } catch (IOException e13) {
            throw new i(e13);
        } catch (NumberFormatException e14) {
            throw new o(e14);
        }
    }

    public static void a(h hVar, c cVar) {
        m.A.a(cVar, hVar);
    }
}
