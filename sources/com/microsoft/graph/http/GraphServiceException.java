package com.microsoft.graph.http;

import com.google.common.io.a;
import com.google.gson.d;
import com.ironsource.b9;
import com.microsoft.graph.core.ClientException;
import com.microsoft.graph.logger.LoggerLevel;
import com.microsoft.graph.serializer.g0;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import kg.i;
import kg.j;
import kg.l;
import ng.b;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.ResponseBody;
/* loaded from: classes4.dex */
public class GraphServiceException extends ClientException {

    /* renamed from: j  reason: collision with root package name */
    private static String[] f30559j = {"Authorization"};

    /* renamed from: a  reason: collision with root package name */
    private final transient GraphErrorResponse f30560a;

    /* renamed from: b  reason: collision with root package name */
    private final String f30561b;

    /* renamed from: c  reason: collision with root package name */
    private final String f30562c;

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f30563d;

    /* renamed from: e  reason: collision with root package name */
    private final String f30564e;

    /* renamed from: f  reason: collision with root package name */
    private final int f30565f;

    /* renamed from: g  reason: collision with root package name */
    private final String f30566g;

    /* renamed from: h  reason: collision with root package name */
    private final List<String> f30567h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f30568i;

    /* JADX INFO: Access modifiers changed from: protected */
    public GraphServiceException(String str, String str2, List<String> list, String str3, int i10, String str4, List<String> list2, GraphErrorResponse graphErrorResponse, boolean z10) {
        super(str4, null);
        Objects.requireNonNull(str, "parameter method cannot be null");
        this.f30561b = str;
        Objects.requireNonNull(str2, "parameter url cannot be null");
        this.f30562c = str2;
        Objects.requireNonNull(list, "parameter requestHeaders cannot be null");
        this.f30563d = list;
        this.f30564e = str3;
        this.f30565f = i10;
        Objects.requireNonNull(str4, "parameter responseMessage cannot be null");
        this.f30566g = str4;
        Objects.requireNonNull(list2, "parameter responseHeaders cannot be null");
        this.f30567h = list2;
        this.f30560a = graphErrorResponse;
        this.f30568i = z10;
        for (String str5 : list) {
            String[] strArr = f30559j;
            int length = strArr.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    String str6 = strArr[i11];
                    if (str5.startsWith(str6)) {
                        Collections.replaceAll(list, str5, str6 + " : [PII_REDACTED]");
                        break;
                    }
                    i11++;
                }
            }
        }
    }

    public static GraphServiceException a(String str, String str2, List<String> list, String str3, Map<String, String> map, String str4, int i10, GraphErrorResponse graphErrorResponse, boolean z10) {
        String str5;
        String str6;
        String str7;
        String str8;
        Objects.requireNonNull(map, "parameter headers cannot be null");
        LinkedList linkedList = new LinkedList();
        Iterator<Map.Entry<String, String>> it2 = map.entrySet().iterator();
        while (true) {
            String str9 = "";
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, String> next = it2.next();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(next.getKey());
            if (next.getKey() != null) {
                str9 = " : ";
            }
            sb2.append(str9);
            sb2.append(next.getValue());
            linkedList.add(sb2.toString());
        }
        if (i10 >= 500) {
            if (str2 == null) {
                str7 = "";
            } else {
                str7 = str2;
            }
            if (str == null) {
                str8 = "";
            } else {
                str8 = str;
            }
            return new GraphFatalServiceException(str7, str8, list, str3, i10, str4, linkedList, graphErrorResponse, z10);
        }
        if (str2 == null) {
            str5 = "";
        } else {
            str5 = str2;
        }
        if (str == null) {
            str6 = "";
        } else {
            str6 = str;
        }
        return new GraphServiceException(str5, str6, list, str3, i10, str4, linkedList, graphErrorResponse, z10);
    }

    public static <T> GraphServiceException b(l lVar, T t10, g0 g0Var, Response response, b bVar) {
        boolean z10;
        String str;
        Objects.requireNonNull(response, "response parameter cannot be null");
        Objects.requireNonNull(lVar, "request parameter cannot be null");
        Objects.requireNonNull(g0Var, "serializer parameter cannot be null");
        Objects.requireNonNull(bVar, "logger parameter cannot be null");
        String method = response.request().method();
        String url = lVar.getRequestUrl().toString();
        LinkedList linkedList = new LinkedList();
        for (pg.b bVar2 : lVar.getHeaders()) {
            linkedList.add(bVar2.a() + " : " + bVar2.b());
        }
        if (bVar.getLoggingLevel() == LoggerLevel.DEBUG) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (t10 instanceof byte[]) {
            byte[] bArr = (byte[]) t10;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("byte[");
            sb2.append(bArr.length);
            sb2.append(b9.i.f23668e);
            sb2.append(" {");
            if (z10) {
                sb2.append(Arrays.toString(bArr));
            } else {
                for (int i10 = 0; i10 < 8 && i10 < bArr.length; i10++) {
                    sb2.append((int) bArr[i10]);
                    sb2.append(", ");
                }
                if (bArr.length > 8) {
                    sb2.append("[...]");
                    sb2.append("}");
                }
            }
            str = sb2.toString();
        } else if (t10 != null) {
            str = g0Var.serializeObject(t10);
        } else {
            str = null;
        }
        return a(url, method, linkedList, str, e(response), response.message(), response.code(), g(g0Var, response), z10);
    }

    protected static Map<String, String> e(Response response) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Headers headers = response.headers();
        for (int i10 = 0; i10 < headers.size(); i10++) {
            String name = headers.name(i10);
            String value = headers.value(i10);
            if (name == null || value == null) {
                break;
            }
            treeMap.put(name, value);
        }
        return treeMap;
    }

    private static GraphErrorResponse g(g0 g0Var, Response response) {
        byte[] bArr;
        Objects.requireNonNull(g0Var, "serializer is required.");
        Objects.requireNonNull(response, "response is required.");
        ResponseBody body = response.body();
        try {
            if (body == null) {
                bArr = new byte[0];
            } else {
                InputStream byteStream = body.byteStream();
                byte[] d10 = a.d(byteStream);
                if (byteStream != null) {
                    byteStream.close();
                }
                bArr = d10;
            }
            if (body != null) {
                body.close();
            }
            try {
                return (GraphErrorResponse) g0Var.a(new ByteArrayInputStream(bArr), GraphErrorResponse.class, response.headers().toMultimap());
            } catch (Exception e10) {
                GraphErrorResponse graphErrorResponse = new GraphErrorResponse();
                i iVar = new i();
                graphErrorResponse.f30557b = iVar;
                iVar.f47774b = "Unable to parse error response message";
                iVar.f47773a = "Raw error: " + new String(bArr, StandardCharsets.UTF_8);
                graphErrorResponse.f30557b.f47775c = new j();
                graphErrorResponse.f30557b.f47775c.f47776a = e10.getMessage();
                return graphErrorResponse;
            }
        } catch (Throwable th2) {
            if (body != null) {
                try {
                    body.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public String c(boolean z10) {
        GraphErrorResponse graphErrorResponse;
        StringBuilder sb2 = new StringBuilder();
        GraphErrorResponse graphErrorResponse2 = this.f30560a;
        if (graphErrorResponse2 != null && graphErrorResponse2.f30557b != null) {
            sb2.append("Error code: ");
            sb2.append(this.f30560a.f30557b.f47774b);
            sb2.append('\n');
            sb2.append("Error message: ");
            sb2.append(this.f30560a.f30557b.f47773a);
            sb2.append('\n');
            sb2.append('\n');
        }
        sb2.append(this.f30561b);
        sb2.append(' ');
        sb2.append(this.f30562c);
        sb2.append('\n');
        for (String str : this.f30563d) {
            if (z10) {
                sb2.append(str);
            } else {
                String substring = str.substring(0, Math.min(50, str.length()));
                sb2.append(substring);
                if (substring.length() == 50) {
                    sb2.append("[...]");
                }
            }
            sb2.append('\n');
        }
        String str2 = this.f30564e;
        if (str2 != null) {
            if (z10) {
                sb2.append(str2);
            } else {
                sb2.append("[...]");
            }
        }
        sb2.append('\n');
        sb2.append('\n');
        sb2.append(this.f30565f);
        sb2.append(" : ");
        sb2.append(this.f30566g);
        sb2.append('\n');
        for (String str3 : this.f30567h) {
            if (z10) {
                sb2.append(str3);
                sb2.append('\n');
            } else if (str3.toLowerCase(Locale.ROOT).startsWith("x-throwsite")) {
                sb2.append(str3);
                sb2.append('\n');
            }
        }
        if (z10 && (graphErrorResponse = this.f30560a) != null && graphErrorResponse.f30558c != null) {
            try {
                sb2.append(new d().k().b().w(this.f30560a.f30558c));
                sb2.append('\n');
            } catch (RuntimeException unused) {
                sb2.append("[Warning: Unable to parse error message body]");
                sb2.append('\n');
            }
        } else if (!z10) {
            sb2.append("[...]");
            sb2.append('\n');
            sb2.append('\n');
            sb2.append("[Some information was truncated for brevity, enable debug logging for more details]");
        }
        return sb2.toString();
    }

    public int d() {
        return this.f30565f;
    }

    public i f() {
        return this.f30560a.f30557b;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return c(this.f30568i);
    }
}
