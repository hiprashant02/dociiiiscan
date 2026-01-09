package x;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.d1;
import java.util.List;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_TakePictureRequest.java */
/* loaded from: classes.dex */
public final class h extends f1 {

    /* renamed from: b  reason: collision with root package name */
    private final Executor f54492b;

    /* renamed from: c  reason: collision with root package name */
    private final d1.e f54493c;

    /* renamed from: d  reason: collision with root package name */
    private final d1.f f54494d;

    /* renamed from: e  reason: collision with root package name */
    private final d1.g f54495e;

    /* renamed from: f  reason: collision with root package name */
    private final Rect f54496f;

    /* renamed from: g  reason: collision with root package name */
    private final Matrix f54497g;

    /* renamed from: h  reason: collision with root package name */
    private final int f54498h;

    /* renamed from: i  reason: collision with root package name */
    private final int f54499i;

    /* renamed from: j  reason: collision with root package name */
    private final int f54500j;

    /* renamed from: k  reason: collision with root package name */
    private final List<androidx.camera.core.impl.m> f54501k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Executor executor, d1.e eVar, d1.f fVar, d1.g gVar, Rect rect, Matrix matrix, int i10, int i11, int i12, List<androidx.camera.core.impl.m> list) {
        if (executor != null) {
            this.f54492b = executor;
            this.f54493c = eVar;
            this.f54494d = fVar;
            this.f54495e = gVar;
            if (rect != null) {
                this.f54496f = rect;
                if (matrix != null) {
                    this.f54497g = matrix;
                    this.f54498h = i10;
                    this.f54499i = i11;
                    this.f54500j = i12;
                    if (list != null) {
                        this.f54501k = list;
                        return;
                    }
                    throw new NullPointerException("Null sessionConfigCameraCaptureCallbacks");
                }
                throw new NullPointerException("Null sensorToBufferTransform");
            }
            throw new NullPointerException("Null cropRect");
        }
        throw new NullPointerException("Null appExecutor");
    }

    public boolean equals(Object obj) {
        d1.e eVar;
        d1.f fVar;
        d1.g gVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        if (this.f54492b.equals(f1Var.g()) && ((eVar = this.f54493c) != null ? eVar.equals(f1Var.j()) : f1Var.j() == null) && ((fVar = this.f54494d) != null ? fVar.equals(f1Var.l()) : f1Var.l() == null) && ((gVar = this.f54495e) != null ? gVar.equals(f1Var.m()) : f1Var.m() == null) && this.f54496f.equals(f1Var.i()) && this.f54497g.equals(f1Var.o()) && this.f54498h == f1Var.n() && this.f54499i == f1Var.k() && this.f54500j == f1Var.h() && this.f54501k.equals(f1Var.p())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.f1
    public Executor g() {
        return this.f54492b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.f1
    public int h() {
        return this.f54500j;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = (this.f54492b.hashCode() ^ 1000003) * 1000003;
        d1.e eVar = this.f54493c;
        int i10 = 0;
        if (eVar == null) {
            hashCode = 0;
        } else {
            hashCode = eVar.hashCode();
        }
        int i11 = (hashCode3 ^ hashCode) * 1000003;
        d1.f fVar = this.f54494d;
        if (fVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = fVar.hashCode();
        }
        int i12 = (i11 ^ hashCode2) * 1000003;
        d1.g gVar = this.f54495e;
        if (gVar != null) {
            i10 = gVar.hashCode();
        }
        return ((((((((((((i12 ^ i10) * 1000003) ^ this.f54496f.hashCode()) * 1000003) ^ this.f54497g.hashCode()) * 1000003) ^ this.f54498h) * 1000003) ^ this.f54499i) * 1000003) ^ this.f54500j) * 1000003) ^ this.f54501k.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.f1
    public Rect i() {
        return this.f54496f;
    }

    @Override // x.f1
    public d1.e j() {
        return this.f54493c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.f1
    public int k() {
        return this.f54499i;
    }

    @Override // x.f1
    public d1.f l() {
        return this.f54494d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.f1
    public d1.g m() {
        return this.f54495e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.f1
    public int n() {
        return this.f54498h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.f1
    public Matrix o() {
        return this.f54497g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.f1
    public List<androidx.camera.core.impl.m> p() {
        return this.f54501k;
    }

    public String toString() {
        return "TakePictureRequest{appExecutor=" + this.f54492b + ", inMemoryCallback=" + this.f54493c + ", onDiskCallback=" + this.f54494d + ", outputFileOptions=" + this.f54495e + ", cropRect=" + this.f54496f + ", sensorToBufferTransform=" + this.f54497g + ", rotationDegrees=" + this.f54498h + ", jpegQuality=" + this.f54499i + ", captureMode=" + this.f54500j + ", sessionConfigCameraCaptureCallbacks=" + this.f54501k + "}";
    }
}
