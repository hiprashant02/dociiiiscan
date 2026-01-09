package dp;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.regex.Pattern;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
/* compiled from: RequestBuilder.java */
/* loaded from: classes5.dex */
final class v {

    /* renamed from: l  reason: collision with root package name */
    private static final char[] f41666l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: m  reason: collision with root package name */
    private static final Pattern f41667m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* renamed from: a  reason: collision with root package name */
    private final String f41668a;

    /* renamed from: b  reason: collision with root package name */
    private final HttpUrl f41669b;

    /* renamed from: c  reason: collision with root package name */
    private String f41670c;

    /* renamed from: d  reason: collision with root package name */
    private HttpUrl.Builder f41671d;

    /* renamed from: e  reason: collision with root package name */
    private final Request.Builder f41672e = new Request.Builder();

    /* renamed from: f  reason: collision with root package name */
    private final Headers.Builder f41673f;

    /* renamed from: g  reason: collision with root package name */
    private MediaType f41674g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f41675h;

    /* renamed from: i  reason: collision with root package name */
    private MultipartBody.Builder f41676i;

    /* renamed from: j  reason: collision with root package name */
    private FormBody.Builder f41677j;

    /* renamed from: k  reason: collision with root package name */
    private RequestBody f41678k;

    /* compiled from: RequestBuilder.java */
    /* loaded from: classes5.dex */
    private static class a extends RequestBody {

        /* renamed from: a  reason: collision with root package name */
        private final RequestBody f41679a;

        /* renamed from: b  reason: collision with root package name */
        private final MediaType f41680b;

        a(RequestBody requestBody, MediaType mediaType) {
            this.f41679a = requestBody;
            this.f41680b = mediaType;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() {
            return this.f41679a.contentLength();
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            return this.f41680b;
        }

        @Override // okhttp3.RequestBody
        public void writeTo(okio.f fVar) {
            this.f41679a.writeTo(fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(String str, HttpUrl httpUrl, String str2, Headers headers, MediaType mediaType, boolean z10, boolean z11, boolean z12) {
        this.f41668a = str;
        this.f41669b = httpUrl;
        this.f41670c = str2;
        this.f41674g = mediaType;
        this.f41675h = z10;
        if (headers != null) {
            this.f41673f = headers.newBuilder();
        } else {
            this.f41673f = new Headers.Builder();
        }
        if (z11) {
            this.f41677j = new FormBody.Builder();
        } else if (z12) {
            MultipartBody.Builder builder = new MultipartBody.Builder();
            this.f41676i = builder;
            builder.setType(MultipartBody.FORM);
        }
    }

    private static String i(String str, boolean z10) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            int codePointAt = str.codePointAt(i10);
            if (codePointAt >= 32 && codePointAt < 127 && " \"<>^`{}|\\?#".indexOf(codePointAt) == -1 && (z10 || (codePointAt != 47 && codePointAt != 37))) {
                i10 += Character.charCount(codePointAt);
            } else {
                okio.e eVar = new okio.e();
                eVar.y1(str, 0, i10);
                j(eVar, str, i10, length, z10);
                return eVar.Y0();
            }
        }
        return str;
    }

    private static void j(okio.e eVar, String str, int i10, int i11, boolean z10) {
        okio.e eVar2 = null;
        while (i10 < i11) {
            int codePointAt = str.codePointAt(i10);
            if (!z10 || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt >= 32 && codePointAt < 127 && " \"<>^`{}|\\?#".indexOf(codePointAt) == -1 && (z10 || (codePointAt != 47 && codePointAt != 37))) {
                    eVar.z1(codePointAt);
                } else {
                    if (eVar2 == null) {
                        eVar2 = new okio.e();
                    }
                    eVar2.z1(codePointAt);
                    while (!eVar2.v0()) {
                        int readByte = eVar2.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                        eVar.writeByte(37);
                        char[] cArr = f41666l;
                        eVar.writeByte(cArr[(readByte >> 4) & 15]);
                        eVar.writeByte(cArr[readByte & 15]);
                    }
                }
            }
            i10 += Character.charCount(codePointAt);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2, boolean z10) {
        if (z10) {
            this.f41677j.addEncoded(str, str2);
        } else {
            this.f41677j.add(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                this.f41674g = MediaType.get(str2);
                return;
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("Malformed content type: " + str2, e10);
            }
        }
        this.f41673f.add(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(Headers headers) {
        this.f41673f.addAll(headers);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Headers headers, RequestBody requestBody) {
        this.f41676i.addPart(headers, requestBody);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(MultipartBody.Part part) {
        this.f41676i.addPart(part);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(String str, String str2, boolean z10) {
        if (this.f41670c != null) {
            String i10 = i(str2, z10);
            String str3 = this.f41670c;
            String replace = str3.replace("{" + str + "}", i10);
            if (!f41667m.matcher(replace).matches()) {
                this.f41670c = replace;
                return;
            }
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(String str, String str2, boolean z10) {
        String str3 = this.f41670c;
        if (str3 != null) {
            HttpUrl.Builder newBuilder = this.f41669b.newBuilder(str3);
            this.f41671d = newBuilder;
            if (newBuilder != null) {
                this.f41670c = null;
            } else {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f41669b + ", Relative: " + this.f41670c);
            }
        }
        if (z10) {
            this.f41671d.addEncodedQueryParameter(str, str2);
        } else {
            this.f41671d.addQueryParameter(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> void h(Class<T> cls, T t10) {
        this.f41672e.tag(cls, t10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Request.Builder k() {
        HttpUrl resolve;
        HttpUrl.Builder builder = this.f41671d;
        if (builder != null) {
            resolve = builder.build();
        } else {
            resolve = this.f41669b.resolve(this.f41670c);
            if (resolve == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f41669b + ", Relative: " + this.f41670c);
            }
        }
        a aVar = this.f41678k;
        if (aVar == null) {
            FormBody.Builder builder2 = this.f41677j;
            if (builder2 != null) {
                aVar = builder2.build();
            } else {
                MultipartBody.Builder builder3 = this.f41676i;
                if (builder3 != null) {
                    aVar = builder3.build();
                } else if (this.f41675h) {
                    aVar = RequestBody.create((MediaType) null, new byte[0]);
                }
            }
        }
        MediaType mediaType = this.f41674g;
        if (mediaType != null) {
            if (aVar != null) {
                aVar = new a(aVar, mediaType);
            } else {
                this.f41673f.add("Content-Type", mediaType.toString());
            }
        }
        return this.f41672e.url(resolve).headers(this.f41673f.build()).method(this.f41668a, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(RequestBody requestBody) {
        this.f41678k = requestBody;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(Object obj) {
        this.f41670c = obj.toString();
    }
}
