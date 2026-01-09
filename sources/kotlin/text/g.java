package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: Strings.kt */
/* loaded from: classes5.dex */
final class g implements Iterator<String>, kk.a {

    /* renamed from: f  reason: collision with root package name */
    private static final a f48094f = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final CharSequence f48095a;

    /* renamed from: b  reason: collision with root package name */
    private int f48096b;

    /* renamed from: c  reason: collision with root package name */
    private int f48097c;

    /* renamed from: d  reason: collision with root package name */
    private int f48098d;

    /* renamed from: e  reason: collision with root package name */
    private int f48099e;

    /* compiled from: Strings.kt */
    /* loaded from: classes5.dex */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public g(CharSequence string) {
        kotlin.jvm.internal.r.g(string, "string");
        this.f48095a = string;
    }

    @Override // java.util.Iterator
    /* renamed from: a */
    public String next() {
        if (hasNext()) {
            this.f48096b = 0;
            int i10 = this.f48098d;
            int i11 = this.f48097c;
            this.f48097c = this.f48099e + i10;
            return this.f48095a.subSequence(i11, i10).toString();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10;
        int i11 = this.f48096b;
        if (i11 != 0) {
            if (i11 != 1) {
                return false;
            }
            return true;
        }
        int i12 = 2;
        if (this.f48099e < 0) {
            this.f48096b = 2;
            return false;
        }
        int length = this.f48095a.length();
        int length2 = this.f48095a.length();
        for (int i13 = this.f48097c; i13 < length2; i13++) {
            char charAt = this.f48095a.charAt(i13);
            if (charAt == '\n' || charAt == '\r') {
                i12 = (charAt == '\r' && (i10 = i13 + 1) < this.f48095a.length() && this.f48095a.charAt(i10) == '\n') ? 1 : 1;
                length = i13;
                this.f48096b = 1;
                this.f48099e = i12;
                this.f48098d = length;
                return true;
            }
        }
        i12 = -1;
        this.f48096b = 1;
        this.f48099e = i12;
        this.f48098d = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
