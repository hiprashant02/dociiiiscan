package kg;

import com.microsoft.graph.core.ClientException;
import com.microsoft.graph.http.GraphServiceException;
import com.microsoft.graph.http.HttpMethod;
import com.microsoft.graph.serializer.g0;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
/* compiled from: CoreHttpProvider.java */
/* loaded from: classes4.dex */
public class h implements k<Request> {

    /* renamed from: d  reason: collision with root package name */
    private static final Charset f47766d = StandardCharsets.UTF_8;

    /* renamed from: a  reason: collision with root package name */
    private final g0 f47767a;

    /* renamed from: b  reason: collision with root package name */
    private final ng.b f47768b;

    /* renamed from: c  reason: collision with root package name */
    private Call.Factory f47769c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CoreHttpProvider.java */
    /* loaded from: classes4.dex */
    public class a extends RequestBody {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ byte[] f47770a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f47771b;

        a(byte[] bArr, String str) {
            this.f47770a = bArr;
            this.f47771b = str;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() {
            return this.f47770a.length;
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            String str = this.f47771b;
            if (str != null && !str.isEmpty()) {
                return MediaType.parse(this.f47771b);
            }
            return null;
        }

        @Override // okhttp3.RequestBody
        public void writeTo(okio.f fVar) {
            int min;
            OutputStream n12 = fVar.n1();
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(n12);
                int i10 = 0;
                do {
                    min = Math.min(4096, this.f47770a.length - i10);
                    bufferedOutputStream.write(this.f47770a, i10, min);
                    i10 += min;
                } while (min > 0);
                bufferedOutputStream.close();
                if (n12 != null) {
                    n12.close();
                }
            } catch (Throwable th2) {
                if (n12 != null) {
                    try {
                        n12.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    public h(g0 g0Var, ng.b bVar, Call.Factory factory) {
        Objects.requireNonNull(bVar, "parameter logger cannot be null");
        Objects.requireNonNull(g0Var, "parameter serializer cannot be null");
        Objects.requireNonNull(factory, "parameter httpClient cannot be null");
        this.f47767a = g0Var;
        this.f47768b = bVar;
        this.f47769c = factory;
    }

    private Request c(l lVar) {
        if (lVar != null) {
            Request.Builder builder = new Request.Builder();
            builder.url(lVar.getRequestUrl());
            for (pg.b bVar : lVar.getHeaders()) {
                builder.addHeader(bVar.a(), bVar.b().toString());
            }
            return builder.build();
        }
        return null;
    }

    private <Result> Result f(Map<String, List<String>> map, Class<Result> cls) {
        Result result = null;
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream("{}".getBytes(f47766d));
            result = (Result) h(byteArrayInputStream, map, cls);
            byteArrayInputStream.close();
        } catch (IOException unused) {
        }
        return result;
    }

    private <Body> void g(l lVar, Body body, Response response) {
        throw GraphServiceException.b(lVar, body, this.f47767a, response, this.f47768b);
    }

    private <Result> Result h(InputStream inputStream, Map<String, List<String>> map, Class<Result> cls) {
        if (cls == null) {
            return null;
        }
        return (Result) this.f47767a.a(inputStream, cls, map);
    }

    private <Result> Result i(InputStream inputStream, Class<Result> cls) {
        if (cls == null) {
            return null;
        }
        String m10 = m(inputStream);
        if (cls == Long.class) {
            try {
                return (Result) Long.valueOf(m10);
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    static boolean j(List<pg.b> list, String str) {
        for (pg.b bVar : list) {
            if (bVar.a().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0161, code lost:
        r14.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0165, code lost:
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x016d, code lost:
        r9.f47768b.logError(r11.getMessage(), r11);
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <Result, Body, DeserializeType> Result k(okhttp3.Response r10, kg.l r11, java.lang.Class<Result> r12, Body r13, kg.m<Result, DeserializeType> r14) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kg.h.k(okhttp3.Response, kg.l, java.lang.Class, java.lang.Object, kg.m):java.lang.Object");
    }

    private <Result, Body, DeserializeType> Result l(l lVar, Class<Result> cls, Body body, m<Result, DeserializeType> mVar) {
        try {
            return (Result) k(this.f47769c.newCall(d(lVar, cls, body)).execute(), lVar, cls, body, mVar);
        } catch (IOException e10) {
            throw new ClientException("Error executing the request", e10);
        }
    }

    public static String m(InputStream inputStream) {
        Objects.requireNonNull(inputStream, "parameter input cannot be null");
        Scanner scanner = new Scanner(inputStream, f47766d.name());
        try {
            scanner.useDelimiter("\\A");
            if (scanner.hasNext()) {
                String next = scanner.next();
                scanner.close();
                return next;
            }
            scanner.close();
            return "";
        } catch (Throwable th2) {
            try {
                scanner.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // kg.k
    public <Result, Body> Result a(l lVar, Class<Result> cls, Body body) {
        Objects.requireNonNull(lVar, "parameter request cannot be null");
        Objects.requireNonNull(cls, "parameter resultClass cannot be null");
        return (Result) b(lVar, cls, body, null);
    }

    @Override // kg.k
    public <Result, Body, DeserializeType> Result b(l lVar, Class<Result> cls, Body body, m<Result, DeserializeType> mVar) {
        Objects.requireNonNull(lVar, "parameter request cannot be null");
        Objects.requireNonNull(cls, "parameter resultClass cannot be null");
        return (Result) l(lVar, cls, body, mVar);
    }

    public <Result, Body> Request d(l lVar, Class<Result> cls, Body body) {
        mg.d dVar;
        mg.f fVar;
        String str;
        String serializeObject;
        byte[] bytes;
        byte[] bArr;
        Objects.requireNonNull(lVar, "parameter request cannot be null");
        Objects.requireNonNull(cls, "parameter resultClass cannot be null");
        URL requestUrl = lVar.getRequestUrl();
        this.f47768b.logDebug("Starting to send request, URL " + requestUrl.toString());
        a aVar = null;
        if (lVar.c() == 5 && lVar.d().equals(mg.d.f48872c)) {
            dVar = null;
        } else {
            dVar = new mg.d(lVar.c(), lVar.d());
        }
        if (lVar.a() == 3 && lVar.e() == 3 && lVar.b().equals(mg.f.f48875d)) {
            fVar = null;
        } else {
            fVar = new mg.f(lVar.b(), lVar.a(), lVar.e());
        }
        Request.Builder newBuilder = c(lVar).newBuilder();
        if (dVar != null) {
            newBuilder = newBuilder.tag(mg.d.class, dVar);
        }
        if (fVar != null) {
            newBuilder = newBuilder.tag(mg.f.class, fVar);
        }
        this.f47768b.logDebug("Request Method " + lVar.getHttpMethod().toString());
        List<pg.b> headers = lVar.getHeaders();
        Iterator<pg.b> it2 = headers.iterator();
        while (true) {
            if (it2.hasNext()) {
                pg.b next = it2.next();
                if (next.a().equalsIgnoreCase("Content-Type")) {
                    str = next.b().toString();
                    break;
                }
            } else {
                str = null;
                break;
            }
        }
        newBuilder.addHeader("Accept", "*/*");
        if (body == null) {
            if (lVar.getHttpMethod() == HttpMethod.POST) {
                bArr = new byte[0];
            } else {
                bArr = null;
            }
        } else {
            if (body instanceof byte[]) {
                this.f47768b.logDebug("Sending byte[] as request body");
                bytes = (byte[]) body;
                if (!j(headers, "Content-Type")) {
                    str = "application/octet-stream";
                    newBuilder.addHeader("Content-Type", "application/octet-stream");
                }
            } else {
                this.f47768b.logDebug("Sending " + body.getClass().getName() + " as request body");
                if ("text/plain".equals(str) && (body instanceof String)) {
                    serializeObject = (String) body;
                } else {
                    serializeObject = this.f47767a.serializeObject(body);
                }
                if (serializeObject != null) {
                    bytes = serializeObject.getBytes(f47766d);
                    if (!j(headers, "Content-Type")) {
                        str = "application/json";
                        newBuilder.addHeader("Content-Type", "application/json");
                    }
                } else {
                    throw new ClientException("Error during serialization of request body, the result was null", null);
                }
            }
            bArr = bytes;
        }
        if (bArr != null) {
            aVar = new a(bArr, str);
        }
        newBuilder.method(lVar.getHttpMethod().toString(), aVar);
        return newBuilder.build();
    }

    private InputStream e(InputStream inputStream) {
        return inputStream;
    }
}
