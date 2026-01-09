package okhttp3;

import okio.g;
/* compiled from: ResponseBody.kt */
/* loaded from: classes5.dex */
public final class ResponseBody$Companion$asResponseBody$1 extends ResponseBody {
    final /* synthetic */ long $contentLength;
    final /* synthetic */ MediaType $contentType;
    final /* synthetic */ g $this_asResponseBody;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ResponseBody$Companion$asResponseBody$1(MediaType mediaType, long j10, g gVar) {
        this.$contentType = mediaType;
        this.$contentLength = j10;
        this.$this_asResponseBody = gVar;
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        return this.$contentLength;
    }

    @Override // okhttp3.ResponseBody
    public MediaType contentType() {
        return this.$contentType;
    }

    @Override // okhttp3.ResponseBody
    public g source() {
        return this.$this_asResponseBody;
    }
}
