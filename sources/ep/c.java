package ep;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import dp.f;
import okhttp3.ResponseBody;
/* compiled from: GsonResponseBodyConverter.java */
/* loaded from: classes5.dex */
final class c<T> implements f<ResponseBody, T> {

    /* renamed from: a  reason: collision with root package name */
    private final Gson f42320a;

    /* renamed from: b  reason: collision with root package name */
    private final TypeAdapter<T> f42321b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f42320a = gson;
        this.f42321b = typeAdapter;
    }

    @Override // dp.f
    /* renamed from: a */
    public T convert(ResponseBody responseBody) {
        com.google.gson.stream.a u10 = this.f42320a.u(responseBody.charStream());
        try {
            T read = this.f42321b.read(u10);
            if (u10.peek() == JsonToken.END_DOCUMENT) {
                return read;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}
