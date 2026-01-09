package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;
/* compiled from: LogWriter.java */
/* loaded from: classes.dex */
final class k0 extends Writer {

    /* renamed from: a  reason: collision with root package name */
    private final String f5549a;

    /* renamed from: b  reason: collision with root package name */
    private StringBuilder f5550b = new StringBuilder(128);

    /* JADX INFO: Access modifiers changed from: package-private */
    public k0(String str) {
        this.f5549a = str;
    }

    private void b() {
        if (this.f5550b.length() > 0) {
            Log.d(this.f5549a, this.f5550b.toString());
            StringBuilder sb2 = this.f5550b;
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        b();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                b();
            } else {
                this.f5550b.append(c10);
            }
        }
    }
}
