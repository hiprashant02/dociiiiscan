package nl;

import java.io.Serializable;
import java.io.Writer;
/* compiled from: StringBuilderWriter.java */
/* loaded from: classes5.dex */
public class c extends Writer implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final StringBuilder f49286a;

    public c(int i10) {
        this.f49286a = new StringBuilder(i10);
    }

    public String toString() {
        return this.f49286a.toString();
    }

    @Override // java.io.Writer
    public void write(String str) {
        if (str != null) {
            this.f49286a.append(str);
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        if (cArr != null) {
            this.f49286a.append(cArr, i10, i11);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c10) {
        this.f49286a.append(c10);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        this.f49286a.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i10, int i11) {
        this.f49286a.append(charSequence, i10, i11);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }
}
