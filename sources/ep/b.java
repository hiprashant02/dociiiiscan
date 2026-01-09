package ep;

import com.google.api.client.json.Json;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import dp.f;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.e;
/* compiled from: GsonRequestBodyConverter.java */
/* loaded from: classes5.dex */
final class b<T> implements f<T, RequestBody> {

    /* renamed from: c  reason: collision with root package name */
    private static final MediaType f42316c = MediaType.get(Json.MEDIA_TYPE);

    /* renamed from: d  reason: collision with root package name */
    private static final Charset f42317d = Charset.forName("UTF-8");

    /* renamed from: a  reason: collision with root package name */
    private final Gson f42318a;

    /* renamed from: b  reason: collision with root package name */
    private final TypeAdapter<T> f42319b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f42318a = gson;
        this.f42319b = typeAdapter;
    }

    @Override // dp.f
    /* renamed from: a */
    public RequestBody convert(T t10) {
        e eVar = new e();
        com.google.gson.stream.b v10 = this.f42318a.v(new OutputStreamWriter(eVar.n1(), f42317d));
        this.f42319b.write(v10, t10);
        v10.close();
        return RequestBody.create(f42316c, eVar.O0());
    }
}
