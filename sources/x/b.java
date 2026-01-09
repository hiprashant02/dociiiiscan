package x;

import android.util.Size;
import androidx.camera.core.j1;
import x.v;
import x.z0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_CaptureNode_In.java */
/* loaded from: classes.dex */
public final class b extends v.c {

    /* renamed from: d  reason: collision with root package name */
    private final Size f54458d;

    /* renamed from: e  reason: collision with root package name */
    private final int f54459e;

    /* renamed from: f  reason: collision with root package name */
    private final int f54460f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f54461g;

    /* renamed from: h  reason: collision with root package name */
    private final j1 f54462h;

    /* renamed from: i  reason: collision with root package name */
    private final Size f54463i;

    /* renamed from: j  reason: collision with root package name */
    private final int f54464j;

    /* renamed from: k  reason: collision with root package name */
    private final f0.u<q0> f54465k;

    /* renamed from: l  reason: collision with root package name */
    private final f0.u<z0.b> f54466l;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Size size, int i10, int i11, boolean z10, j1 j1Var, Size size2, int i12, f0.u<q0> uVar, f0.u<z0.b> uVar2) {
        if (size != null) {
            this.f54458d = size;
            this.f54459e = i10;
            this.f54460f = i11;
            this.f54461g = z10;
            this.f54462h = j1Var;
            this.f54463i = size2;
            this.f54464j = i12;
            if (uVar != null) {
                this.f54465k = uVar;
                if (uVar2 != null) {
                    this.f54466l = uVar2;
                    return;
                }
                throw new NullPointerException("Null errorEdge");
            }
            throw new NullPointerException("Null requestEdge");
        }
        throw new NullPointerException("Null size");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.v.c
    public f0.u<z0.b> b() {
        return this.f54466l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.v.c
    public j1 c() {
        return this.f54462h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.v.c
    public int d() {
        return this.f54459e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.v.c
    public int e() {
        return this.f54460f;
    }

    public boolean equals(Object obj) {
        j1 j1Var;
        Size size;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.c)) {
            return false;
        }
        v.c cVar = (v.c) obj;
        if (this.f54458d.equals(cVar.j()) && this.f54459e == cVar.d() && this.f54460f == cVar.e() && this.f54461g == cVar.l() && ((j1Var = this.f54462h) != null ? j1Var.equals(cVar.c()) : cVar.c() == null) && ((size = this.f54463i) != null ? size.equals(cVar.g()) : cVar.g() == null) && this.f54464j == cVar.f() && this.f54465k.equals(cVar.i()) && this.f54466l.equals(cVar.b())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.v.c
    public int f() {
        return this.f54464j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.v.c
    public Size g() {
        return this.f54463i;
    }

    public int hashCode() {
        int i10;
        int hashCode;
        int hashCode2 = (((((this.f54458d.hashCode() ^ 1000003) * 1000003) ^ this.f54459e) * 1000003) ^ this.f54460f) * 1000003;
        if (this.f54461g) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int i11 = (hashCode2 ^ i10) * 1000003;
        j1 j1Var = this.f54462h;
        int i12 = 0;
        if (j1Var == null) {
            hashCode = 0;
        } else {
            hashCode = j1Var.hashCode();
        }
        int i13 = (i11 ^ hashCode) * 1000003;
        Size size = this.f54463i;
        if (size != null) {
            i12 = size.hashCode();
        }
        return ((((((i13 ^ i12) * 1000003) ^ this.f54464j) * 1000003) ^ this.f54465k.hashCode()) * 1000003) ^ this.f54466l.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.v.c
    public f0.u<q0> i() {
        return this.f54465k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.v.c
    public Size j() {
        return this.f54458d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.v.c
    public boolean l() {
        return this.f54461g;
    }

    public String toString() {
        return "In{size=" + this.f54458d + ", inputFormat=" + this.f54459e + ", outputFormat=" + this.f54460f + ", virtualCamera=" + this.f54461g + ", imageReaderProxyProvider=" + this.f54462h + ", postviewSize=" + this.f54463i + ", postviewImageFormat=" + this.f54464j + ", requestEdge=" + this.f54465k + ", errorEdge=" + this.f54466l + "}";
    }
}
