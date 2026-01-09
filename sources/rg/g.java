package rg;

import com.microsoft.graph.core.ClientException;
import java.io.InputStream;
import java.security.InvalidParameterException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
/* compiled from: LargeFileUploadTask.java */
/* loaded from: classes4.dex */
public class g<UploadType> {

    /* renamed from: a  reason: collision with root package name */
    private final jg.c<?> f51913a;

    /* renamed from: b  reason: collision with root package name */
    private final InputStream f51914b;

    /* renamed from: c  reason: collision with root package name */
    private final String f51915c;

    /* renamed from: d  reason: collision with root package name */
    private final long f51916d;

    /* renamed from: e  reason: collision with root package name */
    private final e<UploadType> f51917e;

    /* renamed from: f  reason: collision with root package name */
    private long f51918f;

    public g(b bVar, jg.c<?> cVar, InputStream inputStream, long j10, Class<UploadType> cls) {
        Objects.requireNonNull(bVar, "Upload session is null.");
        if (j10 > 0) {
            Objects.requireNonNull(cVar, "Graph client is null.");
            this.f51913a = cVar;
            this.f51918f = 0L;
            Objects.requireNonNull(inputStream, "Input stream is null.");
            this.f51914b = inputStream;
            this.f51916d = j10;
            this.f51915c = bVar.b();
            this.f51917e = new e<>(cls, bVar.getClass());
            return;
        }
        throw new InvalidParameterException("Stream size should larger than 0.");
    }

    private CompletableFuture<f<UploadType>> a(f<UploadType> fVar) {
        CompletableFuture<f<UploadType>> completableFuture = new CompletableFuture<>();
        completableFuture.complete(fVar);
        return completableFuture;
    }

    private CompletableFuture<f<UploadType>> b(ClientException clientException) {
        CompletableFuture<f<UploadType>> completableFuture = new CompletableFuture<>();
        completableFuture.completeExceptionally(clientException);
        return completableFuture;
    }

    public f<UploadType> c(int i10, List<pg.c> list, a aVar) {
        try {
            return d(i10, list, aVar).get();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            throw new ClientException("The request was interrupted", e10);
        } catch (ExecutionException e11) {
            throw new ClientException("Error while executing the request", e11);
        }
    }

    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object, ResultType] */
    public CompletableFuture<f<UploadType>> d(int i10, List<pg.c> list, a aVar) {
        int i11;
        if (i10 == 0) {
            i11 = 5242880;
        } else {
            i11 = i10;
        }
        if (i11 % 327680 == 0) {
            if (i11 <= 62914560) {
                byte[] bArr = new byte[i11];
                while (this.f51918f < this.f51916d) {
                    int i12 = 0;
                    while (i12 < i11) {
                        int read = this.f51914b.read(bArr, i12, i11 - i12);
                        if (read == -1) {
                            break;
                        }
                        i12 += read;
                    }
                    d<UploadType> a10 = new c(this.f51915c, this.f51913a, list, bArr, i12, this.f51918f, this.f51916d).a(this.f51917e);
                    if (a10.f()) {
                        if (aVar != null) {
                            long j10 = this.f51916d;
                            aVar.progress(j10, j10);
                        }
                        f<UploadType> fVar = new f<>();
                        if (a10.c() != null) {
                            fVar.f51912b = a10.c();
                        }
                        if (a10.d() != null) {
                            fVar.f51911a = a10.d();
                        }
                        return a(fVar);
                    }
                    if (a10.a()) {
                        if (aVar != null) {
                            aVar.progress(this.f51918f, this.f51916d);
                        }
                    } else if (a10.e()) {
                        return b(a10.b());
                    }
                    this.f51918f += i12;
                }
                return b(new ClientException("Upload did not complete", null));
            }
            throw new IllegalArgumentException("Please set chunk size smaller than 60 MiB");
        }
        throw new IllegalArgumentException("Chunk size must be a multiple of 320 KiB");
    }
}
