package n8;

import com.dropbox.core.util.IOUtil;
import java.io.Closeable;
import java.io.InputStream;
/* compiled from: DbxDownloader.java */
/* loaded from: classes2.dex */
public class c<R> implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final R f49152a;

    /* renamed from: b  reason: collision with root package name */
    private final InputStream f49153b;

    /* renamed from: c  reason: collision with root package name */
    private final String f49154c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f49155d = false;

    public c(R r10, InputStream inputStream, String str) {
        this.f49152a = r10;
        this.f49153b = inputStream;
        this.f49154c = str;
    }

    private void b() {
        if (!this.f49155d) {
            return;
        }
        throw new IllegalStateException("This downloader is already closed.");
    }

    public InputStream c() {
        b();
        return this.f49153b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f49155d) {
            IOUtil.b(this.f49153b);
            this.f49155d = true;
        }
    }

    public R d() {
        return this.f49152a;
    }
}
