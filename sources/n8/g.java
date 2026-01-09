package n8;

import com.dropbox.core.BadResponseException;
import com.dropbox.core.DbxApiException;
import com.dropbox.core.DbxWrappedException;
import com.dropbox.core.NetworkIOException;
import com.dropbox.core.util.IOUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import o8.a;
/* compiled from: DbxUploader.java */
/* loaded from: classes2.dex */
public abstract class g<R, E, X extends DbxApiException> implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final a.c f49172a;

    /* renamed from: b  reason: collision with root package name */
    private final q8.c<R> f49173b;

    /* renamed from: c  reason: collision with root package name */
    private final q8.c<E> f49174c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f49175d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f49176e = false;

    /* renamed from: f  reason: collision with root package name */
    private final String f49177f;

    /* JADX INFO: Access modifiers changed from: protected */
    public g(a.c cVar, q8.c<R> cVar2, q8.c<E> cVar3, String str) {
        this.f49172a = cVar;
        this.f49173b = cVar2;
        this.f49174c = cVar3;
        this.f49177f = str;
    }

    private void b() {
        if (!this.f49175d) {
            if (!this.f49176e) {
                return;
            }
            throw new IllegalStateException("This uploader is already finished and cannot be used to upload more data.");
        }
        throw new IllegalStateException("This uploader is already closed.");
    }

    public R c() {
        b();
        a.b bVar = null;
        try {
            try {
                a.b b10 = this.f49172a.b();
                try {
                    if (b10.d() == 200) {
                        R b11 = this.f49173b.b(b10.b());
                        IOUtil.b(b10.b());
                        this.f49176e = true;
                        return b11;
                    } else if (b10.d() == 409) {
                        throw d(DbxWrappedException.c(this.f49174c, b10, this.f49177f));
                    } else {
                        throw com.dropbox.core.c.A(b10);
                    }
                } catch (JsonProcessingException e10) {
                    String q10 = com.dropbox.core.c.q(b10);
                    throw new BadResponseException(q10, "Bad JSON in response: " + e10, e10);
                }
            } catch (IOException e11) {
                throw new NetworkIOException(e11);
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                IOUtil.b(bVar.b());
            }
            this.f49176e = true;
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f49175d) {
            this.f49172a.a();
            this.f49175d = true;
        }
    }

    protected abstract X d(DbxWrappedException dbxWrappedException);

    public R f(InputStream inputStream) {
        return k(inputStream, null);
    }

    public R k(InputStream inputStream, IOUtil.c cVar) {
        try {
            try {
                try {
                    this.f49172a.d(cVar);
                    this.f49172a.e(inputStream);
                    return c();
                } catch (IOException e10) {
                    throw new NetworkIOException(e10);
                }
            } catch (IOUtil.ReadException e11) {
                throw e11.getCause();
            }
        } finally {
            close();
        }
    }
}
