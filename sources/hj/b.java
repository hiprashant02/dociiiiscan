package hj;
/* compiled from: ParserCursor.java */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f44541a;

    /* renamed from: b  reason: collision with root package name */
    private final int f44542b;

    /* renamed from: c  reason: collision with root package name */
    private int f44543c;

    public b(int i10, int i11) {
        if (i10 >= 0) {
            if (i10 <= i11) {
                this.f44541a = i10;
                this.f44542b = i11;
                this.f44543c = i10;
                return;
            }
            throw new IndexOutOfBoundsException("Lower bound cannot be greater then upper bound");
        }
        throw new IndexOutOfBoundsException("Lower bound cannot be negative");
    }

    public boolean a() {
        if (this.f44543c >= this.f44542b) {
            return true;
        }
        return false;
    }

    public int b() {
        return this.f44543c;
    }

    public int c() {
        return this.f44542b;
    }

    public void d(int i10) {
        if (i10 >= this.f44541a) {
            if (i10 <= this.f44542b) {
                this.f44543c = i10;
                return;
            }
            throw new IndexOutOfBoundsException("pos: " + i10 + " > upperBound: " + this.f44542b);
        }
        throw new IndexOutOfBoundsException("pos: " + i10 + " < lowerBound: " + this.f44541a);
    }

    public String toString() {
        return '[' + Integer.toString(this.f44541a) + '>' + Integer.toString(this.f44543c) + '>' + Integer.toString(this.f44542b) + ']';
    }
}
