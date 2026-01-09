package okhttp3;

import java.io.File;
import kotlin.jvm.internal.r;
import okio.d0;
import okio.f;
import okio.q;
/* compiled from: RequestBody.kt */
/* loaded from: classes5.dex */
public final class RequestBody$Companion$asRequestBody$1 extends RequestBody {
    final /* synthetic */ MediaType $contentType;
    final /* synthetic */ File $this_asRequestBody;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestBody$Companion$asRequestBody$1(MediaType mediaType, File file) {
        this.$contentType = mediaType;
        this.$this_asRequestBody = file;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return this.$this_asRequestBody.length();
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.$contentType;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(f sink) {
        r.g(sink, "sink");
        d0 k10 = q.k(this.$this_asRequestBody);
        try {
            sink.S(k10);
            hk.b.a(k10, null);
        } finally {
        }
    }
}
