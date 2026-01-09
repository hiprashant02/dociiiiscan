package hk;

import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.r;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ReadWrite.kt */
/* loaded from: classes5.dex */
public final class i implements qk.d<String> {

    /* renamed from: a  reason: collision with root package name */
    private final BufferedReader f44545a;

    /* compiled from: ReadWrite.kt */
    /* loaded from: classes5.dex */
    public static final class a implements Iterator<String>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        private String f44546a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f44547b;

        a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a */
        public String next() {
            if (hasNext()) {
                String str = this.f44546a;
                this.f44546a = null;
                r.d(str);
                return str;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f44546a == null && !this.f44547b) {
                String readLine = i.this.f44545a.readLine();
                this.f44546a = readLine;
                if (readLine == null) {
                    this.f44547b = true;
                }
            }
            if (this.f44546a != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public i(BufferedReader reader) {
        r.g(reader, "reader");
        this.f44545a = reader;
    }

    @Override // qk.d
    public Iterator<String> iterator() {
        return new a();
    }
}
