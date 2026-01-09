package okhttp3;

import kotlin.jvm.internal.r;
import okio.f;
/* compiled from: RequestBody.kt */
/* loaded from: classes5.dex */
public final class RequestBody$Companion$toRequestBody$2 extends RequestBody {
    final /* synthetic */ int $byteCount;
    final /* synthetic */ MediaType $contentType;
    final /* synthetic */ int $offset;
    final /* synthetic */ byte[] $this_toRequestBody;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestBody$Companion$toRequestBody$2(MediaType mediaType, int i10, byte[] bArr, int i11) {
        this.$contentType = mediaType;
        this.$byteCount = i10;
        this.$this_toRequestBody = bArr;
        this.$offset = i11;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return this.$byteCount;
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.$contentType;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(f sink) {
        r.g(sink, "sink");
        sink.write(this.$this_toRequestBody, this.$offset, this.$byteCount);
    }
}
