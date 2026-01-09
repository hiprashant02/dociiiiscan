package com.dropbox.core;

import com.dropbox.core.a;
import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.dropbox.core.util.IOUtil;
import com.dropbox.core.v2.auth.AccessError;
import com.dropbox.core.v2.auth.AuthError;
import com.dropbox.core.v2.common.PathRoot;
import com.dropbox.core.v2.common.PathRootError;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.ironsource.b9;
import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.net.HttpConstants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.nio.charset.CharacterCodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import n8.e;
import n8.f;
import o8.a;
import zendesk.core.Constants;
/* compiled from: DbxRequestUtil.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final Random f15512a = new Random();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: DbxRequestUtil.java */
    /* loaded from: classes2.dex */
    static class a<T> extends b<T, DbxException> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f15513a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f15514b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f15515c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f15516d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String[] f15517e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ List f15518f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ AbstractC0306c f15519g;

        a(e eVar, String str, String str2, String str3, String[] strArr, List list, AbstractC0306c abstractC0306c) {
            this.f15513a = eVar;
            this.f15514b = str;
            this.f15515c = str2;
            this.f15516d = str3;
            this.f15517e = strArr;
            this.f15518f = list;
            this.f15519g = abstractC0306c;
        }

        @Override // com.dropbox.core.c.b
        public T a() {
            return (T) c.m(c.x(this.f15513a, this.f15514b, this.f15515c, this.f15516d, this.f15517e, this.f15518f), this.f15519g);
        }
    }

    /* compiled from: DbxRequestUtil.java */
    /* loaded from: classes2.dex */
    public static abstract class b<T, E extends Throwable> {
        public abstract T a();
    }

    /* compiled from: DbxRequestUtil.java */
    /* renamed from: com.dropbox.core.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC0306c<T> {
        public abstract T a(a.b bVar);
    }

    public static DbxException A(a.b bVar) {
        return B(bVar, null);
    }

    public static DbxException B(a.b bVar, String str) {
        DbxException rateLimitException;
        String q10 = q(bVar);
        int d10 = bVar.d();
        if (d10 != 400) {
            if (d10 != 401) {
                String str2 = null;
                if (d10 != 403) {
                    if (d10 != 422) {
                        if (d10 != 429) {
                            if (d10 != 500) {
                                if (d10 != 503) {
                                    return new BadResponseCodeException(q10, "unexpected HTTP status code: " + bVar.d() + ": " + ((String) null), bVar.d());
                                }
                                String p10 = p(bVar, "Retry-After");
                                if (p10 != null) {
                                    try {
                                        if (!p10.trim().isEmpty()) {
                                            rateLimitException = new RetryException(q10, null, Integer.parseInt(p10), TimeUnit.SECONDS);
                                        }
                                    } catch (NumberFormatException unused) {
                                        return new BadResponseException(q10, "Invalid value for HTTP header: \"Retry-After\"");
                                    }
                                }
                                return new RetryException(q10, null);
                            }
                            return new ServerException(q10, null);
                        }
                        try {
                            rateLimitException = new RateLimitException(q10, null, Integer.parseInt(o(bVar, "Retry-After")), TimeUnit.SECONDS);
                        } catch (NumberFormatException unused2) {
                            return new BadResponseException(q10, "Invalid value for HTTP header: \"Retry-After\"");
                        }
                        return rateLimitException;
                    }
                    try {
                        com.dropbox.core.a b10 = new a.C0305a(PathRootError.b.f15586b).b(bVar.b());
                        if (b10.b() != null) {
                            str2 = b10.b().toString();
                        }
                        return new PathRootErrorException(q10, str2, (PathRootError) b10.a());
                    } catch (JsonProcessingException e10) {
                        throw new BadResponseException(q10, "Bad JSON: " + e10.getMessage(), e10);
                    } catch (IOException e11) {
                        throw new NetworkIOException(e11);
                    }
                }
                try {
                    com.dropbox.core.a b11 = new a.C0305a(AccessError.b.f15563b).b(bVar.b());
                    if (b11.b() != null) {
                        str2 = b11.b().toString();
                    }
                    return new AccessErrorException(q10, str2, (AccessError) b11.a());
                } catch (JsonProcessingException e12) {
                    throw new BadResponseException(q10, "Bad JSON: " + e12.getMessage(), e12);
                } catch (IOException e13) {
                    throw new NetworkIOException(e13);
                }
            }
            String s10 = s(bVar, q10);
            if (s10.isEmpty()) {
                return new InvalidAccessTokenException(q10, s10, AuthError.f15564c);
            }
            try {
                return new InvalidAccessTokenException(q10, s10, (AuthError) new a.C0305a(AuthError.b.f15574b).c(s10).a());
            } catch (JsonParseException e14) {
                throw new BadResponseException(q10, "Bad JSON: " + e14.getMessage(), e14);
            }
        }
        return new BadRequestException(q10, s(bVar, q10));
    }

    public static List<a.C0650a> a(List<a.C0650a> list, String str) {
        if (str != null) {
            if (list == null) {
                list = new ArrayList<>();
            }
            list.add(new a.C0650a("Authorization", "Bearer " + str));
            return list;
        }
        throw new NullPointerException("accessToken");
    }

    public static List<a.C0650a> b(List<a.C0650a> list, String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                String a10 = r8.d.a(r8.d.j(str + ":" + str2));
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Basic ");
                sb2.append(a10);
                list.add(new a.C0650a("Authorization", sb2.toString()));
                return list;
            }
            throw new NullPointerException("password");
        }
        throw new NullPointerException("username");
    }

    public static List<a.C0650a> d(List<a.C0650a> list, e eVar, String str) {
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(h(eVar, str));
        return list;
    }

    public static List<a.C0650a> e(List<a.C0650a> list, e eVar) {
        if (eVar.d() == null) {
            return list;
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(new a.C0650a("Dropbox-API-User-Locale", eVar.d()));
        return list;
    }

    public static String f(String str, String str2) {
        try {
            return new URI(AuthenticationConstants.HTTPS_PROTOCOL_STRING, str, "/" + str2, null).toASCIIString();
        } catch (URISyntaxException e10) {
            throw r8.c.a("URI creation failed, host=" + r8.d.h(str) + ", path=" + r8.d.h(str2), e10);
        }
    }

    public static String g(String str, String str2, String str3, String[] strArr) {
        return f(str2, str3) + MsalUtils.QUERY_STRING_SYMBOL + l(str, strArr);
    }

    public static a.C0650a h(e eVar, String str) {
        return new a.C0650a(Constants.USER_AGENT_HEADER_KEY, eVar.a() + TokenAuthenticationScheme.SCHEME_DELIMITER + str + "/" + f.f49171a);
    }

    private static List<a.C0650a> i(List<a.C0650a> list) {
        if (list == null) {
            return new ArrayList();
        }
        return new ArrayList(list);
    }

    public static <T> T j(e eVar, String str, String str2, String str3, String[] strArr, List<a.C0650a> list, AbstractC0306c<T> abstractC0306c) {
        return (T) w(eVar.c(), new a(eVar, str, str2, str3, strArr, list, abstractC0306c));
    }

    public static String k(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw r8.c.a("UTF-8 should always be supported", e10);
        }
    }

    private static String l(String str, String[] strArr) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append("locale=");
            sb2.append(k(str));
            str2 = "&";
        } else {
            str2 = "";
        }
        if (strArr != null) {
            if (strArr.length % 2 == 0) {
                for (int i10 = 0; i10 < strArr.length; i10 += 2) {
                    String str3 = strArr[i10];
                    String str4 = strArr[i10 + 1];
                    if (str3 != null) {
                        if (str4 != null) {
                            sb2.append(str2);
                            sb2.append(k(str3));
                            sb2.append(b9.i.f23662b);
                            sb2.append(k(str4));
                            str2 = "&";
                        }
                    } else {
                        throw new IllegalArgumentException("params[" + i10 + "] is null");
                    }
                }
            } else {
                throw new IllegalArgumentException("'params.length' is " + strArr.length + "; expecting a multiple of two");
            }
        }
        return sb2.toString();
    }

    public static <T> T m(a.b bVar, AbstractC0306c<T> abstractC0306c) {
        try {
            return abstractC0306c.a(bVar);
        } finally {
            IOUtil.a(bVar.b());
        }
    }

    public static String n(a.b bVar) {
        return p(bVar, "Content-Type");
    }

    public static String o(a.b bVar, String str) {
        List<String> list = bVar.c().get(str);
        if (list != null && !list.isEmpty()) {
            return list.get(0);
        }
        String q10 = q(bVar);
        throw new BadResponseException(q10, "missing HTTP header \"" + str + "\"");
    }

    public static String p(a.b bVar, String str) {
        List<String> list = bVar.c().get(str);
        if (list != null && !list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }

    public static String q(a.b bVar) {
        return p(bVar, "X-Dropbox-Request-Id");
    }

    public static byte[] r(a.b bVar) {
        if (bVar.b() == null) {
            return new byte[0];
        }
        try {
            return IOUtil.f(bVar.b(), 4096);
        } catch (IOException e10) {
            throw new NetworkIOException(e10);
        }
    }

    private static String s(a.b bVar, String str) {
        return t(str, bVar.d(), r(bVar));
    }

    public static String t(String str, int i10, byte[] bArr) {
        try {
            return r8.d.l(bArr);
        } catch (CharacterCodingException e10) {
            throw new BadResponseException(str, "Got non-UTF8 response body: " + i10 + ": " + e10.getMessage());
        }
    }

    public static <T> T u(JsonReader<T> jsonReader, a.b bVar) {
        try {
            return jsonReader.h(bVar.b());
        } catch (JsonReadException e10) {
            String q10 = q(bVar);
            throw new BadResponseException(q10, "error in response JSON: " + e10.getMessage(), e10);
        } catch (IOException e11) {
            throw new NetworkIOException(e11);
        }
    }

    public static List<a.C0650a> v(List<a.C0650a> list) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (a.C0650a c0650a : list) {
            if ("Authorization".equals(c0650a.a())) {
                arrayList.add(c0650a);
            }
        }
        list.removeAll(arrayList);
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x002e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T, E extends java.lang.Throwable> T w(int r8, com.dropbox.core.c.b<T, E> r9) {
        /*
            r0 = 0
        L1:
            r1 = 0
            java.lang.Object r8 = r9.a()     // Catch: com.dropbox.core.ServerException -> L8 com.dropbox.core.RetryException -> Lb
            return r8
        L8:
            r3 = move-exception
            r4 = r1
            goto L10
        Lb:
            r3 = move-exception
            long r4 = r3.a()
        L10:
            if (r0 >= r8) goto L2e
            java.util.Random r3 = com.dropbox.core.c.f15512a
            r6 = 1000(0x3e8, float:1.401E-42)
            int r3 = r3.nextInt(r6)
            long r6 = (long) r3
            long r4 = r4 + r6
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 <= 0) goto L2b
            java.lang.Thread.sleep(r4)     // Catch: java.lang.InterruptedException -> L24
            goto L2b
        L24:
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L2b:
            int r0 = r0 + 1
            goto L1
        L2e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dropbox.core.c.w(int, com.dropbox.core.c$b):java.lang.Object");
    }

    public static a.b x(e eVar, String str, String str2, String str3, String[] strArr, List<a.C0650a> list) {
        byte[] j10 = r8.d.j(l(eVar.d(), strArr));
        List<a.C0650a> i10 = i(list);
        i10.add(new a.C0650a("Content-Type", "application/x-www-form-urlencoded; charset=utf-8"));
        return y(eVar, str, str2, str3, j10, i10);
    }

    public static a.b y(e eVar, String str, String str2, String str3, byte[] bArr, List<a.C0650a> list) {
        String f10 = f(str2, str3);
        List<a.C0650a> d10 = d(i(list), eVar, str);
        d10.add(new a.C0650a(HttpConstants.HeaderField.CONTENT_LENGTH, Integer.toString(bArr.length)));
        try {
            a.c a10 = eVar.b().a(f10, d10);
            a10.f(bArr);
            a.b b10 = a10.b();
            a10.a();
            return b10;
        } catch (IOException e10) {
            throw new NetworkIOException(e10);
        }
    }

    public static String[] z(Map<String, String> map) {
        String[] strArr = new String[map.size() * 2];
        int i10 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            strArr[i10] = entry.getKey();
            strArr[i10 + 1] = entry.getValue();
            i10 += 2;
        }
        return strArr;
    }

    public static List<a.C0650a> c(List<a.C0650a> list, PathRoot pathRoot) {
        return list;
    }
}
