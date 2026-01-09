package okhttp3;

import kotlin.jvm.internal.r;
import okio.f;
import okio.h;
/* compiled from: RequestBody.kt */
/* loaded from: classes5.dex */
public final class RequestBody$Companion$toRequestBody$1 extends RequestBody {
    final /* synthetic */ MediaType $contentType;
    final /* synthetic */ h $this_toRequestBody;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestBody$Companion$toRequestBody$1(MediaType mediaType, h hVar) {
        this.$contentType = mediaType;
        this.$this_toRequestBody = hVar;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return this.$this_toRequestBody.u();
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.$contentType;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(f sink) {
        r.g(sink, "sink");
        sink.c1(this.$this_toRequestBody);
    }
}
