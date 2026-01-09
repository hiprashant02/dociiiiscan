package f0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_Packet.java */
/* loaded from: classes.dex */
public final class b<T> extends b0<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f42330a;

    /* renamed from: b  reason: collision with root package name */
    private final y.g f42331b;

    /* renamed from: c  reason: collision with root package name */
    private final int f42332c;

    /* renamed from: d  reason: collision with root package name */
    private final Size f42333d;

    /* renamed from: e  reason: collision with root package name */
    private final Rect f42334e;

    /* renamed from: f  reason: collision with root package name */
    private final int f42335f;

    /* renamed from: g  reason: collision with root package name */
    private final Matrix f42336g;

    /* renamed from: h  reason: collision with root package name */
    private final androidx.camera.core.impl.o f42337h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(T t10, y.g gVar, int i10, Size size, Rect rect, int i11, Matrix matrix, androidx.camera.core.impl.o oVar) {
        if (t10 != null) {
            this.f42330a = t10;
            this.f42331b = gVar;
            this.f42332c = i10;
            if (size != null) {
                this.f42333d = size;
                if (rect != null) {
                    this.f42334e = rect;
                    this.f42335f = i11;
                    if (matrix != null) {
                        this.f42336g = matrix;
                        if (oVar != null) {
                            this.f42337h = oVar;
                            return;
                        }
                        throw new NullPointerException("Null cameraCaptureResult");
                    }
                    throw new NullPointerException("Null sensorToBufferTransform");
                }
                throw new NullPointerException("Null cropRect");
            }
            throw new NullPointerException("Null size");
        }
        throw new NullPointerException("Null data");
    }

    @Override // f0.b0
    public androidx.camera.core.impl.o a() {
        return this.f42337h;
    }

    @Override // f0.b0
    public Rect b() {
        return this.f42334e;
    }

    @Override // f0.b0
    public T c() {
        return this.f42330a;
    }

    @Override // f0.b0
    public y.g d() {
        return this.f42331b;
    }

    @Override // f0.b0
    public int e() {
        return this.f42332c;
    }

    public boolean equals(Object obj) {
        y.g gVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (this.f42330a.equals(b0Var.c()) && ((gVar = this.f42331b) != null ? gVar.equals(b0Var.d()) : b0Var.d() == null) && this.f42332c == b0Var.e() && this.f42333d.equals(b0Var.h()) && this.f42334e.equals(b0Var.b()) && this.f42335f == b0Var.f() && this.f42336g.equals(b0Var.g()) && this.f42337h.equals(b0Var.a())) {
            return true;
        }
        return false;
    }

    @Override // f0.b0
    public int f() {
        return this.f42335f;
    }

    @Override // f0.b0
    public Matrix g() {
        return this.f42336g;
    }

    @Override // f0.b0
    public Size h() {
        return this.f42333d;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (this.f42330a.hashCode() ^ 1000003) * 1000003;
        y.g gVar = this.f42331b;
        if (gVar == null) {
            hashCode = 0;
        } else {
            hashCode = gVar.hashCode();
        }
        return ((((((((((((hashCode2 ^ hashCode) * 1000003) ^ this.f42332c) * 1000003) ^ this.f42333d.hashCode()) * 1000003) ^ this.f42334e.hashCode()) * 1000003) ^ this.f42335f) * 1000003) ^ this.f42336g.hashCode()) * 1000003) ^ this.f42337h.hashCode();
    }

    public String toString() {
        return "Packet{data=" + this.f42330a + ", exif=" + this.f42331b + ", format=" + this.f42332c + ", size=" + this.f42333d + ", cropRect=" + this.f42334e + ", rotationDegrees=" + this.f42335f + ", sensorToBufferTransform=" + this.f42336g + ", cameraCaptureResult=" + this.f42337h + "}";
    }
}
