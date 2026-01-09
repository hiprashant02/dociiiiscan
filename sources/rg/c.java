package rg;

import com.microsoft.graph.core.ClientException;
import com.microsoft.graph.http.HttpMethod;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
/* compiled from: LargeFileUploadRequest.java */
/* loaded from: classes4.dex */
class c<UploadType> {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f51902a;

    /* renamed from: b  reason: collision with root package name */
    private final kg.e<d<UploadType>> f51903b;

    /* compiled from: LargeFileUploadRequest.java */
    /* loaded from: classes4.dex */
    class a extends kg.e<d<UploadType>> {
        a(String str, jg.c cVar, List list, Class cls) {
            super(str, cVar, list, cls);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public c(String str, jg.c<?> cVar, List<? extends pg.c> list, byte[] bArr, int i10, long j10, long j11) {
        Objects.requireNonNull(str, "parameter requestUrl cannot be null");
        Objects.requireNonNull(cVar, "parameter client cannot be null");
        Objects.requireNonNull(bArr, "parameter chunk cannot be null");
        byte[] bArr2 = new byte[i10];
        this.f51902a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        new d((Object) null);
        a aVar = new a(str, cVar, list, d.class);
        this.f51903b = aVar;
        aVar.n(HttpMethod.PUT);
        aVar.g("Content-Range", String.format(Locale.ROOT, "bytes %1$d-%2$d/%3$d", Long.valueOf(j10), Long.valueOf((j10 + i10) - 1), Long.valueOf(j11)));
    }

    public d<UploadType> a(e<UploadType> eVar) {
        ClientException b10;
        Objects.requireNonNull(eVar, "parameter responseHandler cannot be null");
        try {
            d<UploadType> dVar = (d) this.f51903b.j().getHttpProvider().b(this.f51903b, d.class, this.f51902a, eVar);
            if (dVar != null && (dVar.a() || dVar.f())) {
                return dVar;
            }
            if (dVar == null) {
                b10 = null;
            } else {
                b10 = dVar.b();
            }
            return new d<>(new ClientException("Upload session failed.", b10));
        } catch (ClientException e10) {
            throw new ClientException("Request failed with error, retry if necessary.", e10);
        }
    }
}
