package okhttp3.internal.cache;

import java.io.IOException;
import jk.l;
import kotlin.jvm.internal.r;
import okio.b0;
import okio.e;
import okio.j;
import xj.e0;
/* compiled from: FaultHidingSink.kt */
/* loaded from: classes5.dex */
public class FaultHidingSink extends j {
    private boolean hasErrors;
    private final l<IOException, e0> onException;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FaultHidingSink(b0 delegate, l<? super IOException, e0> onException) {
        super(delegate);
        r.g(delegate, "delegate");
        r.g(onException, "onException");
        this.onException = onException;
    }

    @Override // okio.j, okio.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.hasErrors) {
            return;
        }
        try {
            super.close();
        } catch (IOException e10) {
            this.hasErrors = true;
            this.onException.invoke(e10);
        }
    }

    @Override // okio.j, okio.b0, java.io.Flushable
    public void flush() {
        if (this.hasErrors) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e10) {
            this.hasErrors = true;
            this.onException.invoke(e10);
        }
    }

    public final l<IOException, e0> getOnException() {
        return this.onException;
    }

    @Override // okio.j, okio.b0
    public void write(e source, long j10) {
        r.g(source, "source");
        if (this.hasErrors) {
            source.skip(j10);
            return;
        }
        try {
            super.write(source, j10);
        } catch (IOException e10) {
            this.hasErrors = true;
            this.onException.invoke(e10);
        }
    }
}
