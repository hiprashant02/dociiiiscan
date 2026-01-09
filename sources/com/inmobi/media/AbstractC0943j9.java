package com.inmobi.media;

import com.microsoft.identity.client.internal.MsalUtils;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
/* renamed from: com.inmobi.media.j9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0943j9 {
    public static final boolean a(C0990mb c0990mb) {
        String str;
        boolean Q;
        kotlin.jvm.internal.r.g(c0990mb, "<this>");
        HashMap hashMap = c0990mb.f22725c;
        if (hashMap == null || (str = (String) hashMap.get("Content-Encoding")) == null) {
            return false;
        }
        Q = kotlin.text.x.Q(str, "gzip", false, 2, null);
        return Q;
    }

    public static final String a(String url, HashMap hashMap) {
        boolean Q;
        boolean w10;
        boolean w11;
        kotlin.jvm.internal.r.g(url, "url");
        if (hashMap == null) {
            return url;
        }
        C1033p9.a(hashMap);
        String a10 = C1033p9.a("&", (Map) hashMap);
        StringBuilder sb2 = new StringBuilder(url);
        int length = a10.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = kotlin.jvm.internal.r.i(a10.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        if (a10.subSequence(i10, length + 1).toString().length() > 0) {
            Q = kotlin.text.x.Q(url, MsalUtils.QUERY_STRING_SYMBOL, false, 2, null);
            if (!Q) {
                sb2.append(MsalUtils.QUERY_STRING_SYMBOL);
            }
            w10 = kotlin.text.u.w(url, "&", false, 2, null);
            if (!w10) {
                w11 = kotlin.text.u.w(url, MsalUtils.QUERY_STRING_SYMBOL, false, 2, null);
                if (!w11) {
                    sb2.append("&");
                }
            }
            sb2.append(a10);
        }
        String sb3 = sb2.toString();
        kotlin.jvm.internal.r.f(sb3, "toString(...)");
        return sb3;
    }

    public static final String a(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length != 0) {
                try {
                } catch (UnsupportedEncodingException | Exception unused) {
                    return "";
                }
            }
            return new String(bArr, kotlin.text.e.f48076b);
        }
        return "";
    }
}
