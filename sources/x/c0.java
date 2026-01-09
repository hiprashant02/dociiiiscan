package x;

import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.f2;
import androidx.camera.core.i1;
import androidx.camera.core.k1;
import java.util.Objects;
/* compiled from: JpegBytes2Image.java */
/* loaded from: classes.dex */
public class c0 implements f0.a0<f0.b0<byte[]>, f0.b0<i1>> {
    @Override // f0.a0
    /* renamed from: a */
    public f0.b0<i1> apply(f0.b0<byte[]> b0Var) {
        f2 f2Var = new f2(k1.a(b0Var.h().getWidth(), b0Var.h().getHeight(), 256, 2));
        i1 e10 = ImageProcessingUtil.e(f2Var, b0Var.c());
        f2Var.m();
        Objects.requireNonNull(e10);
        y.g d10 = b0Var.d();
        Objects.requireNonNull(d10);
        return f0.b0.k(e10, d10, b0Var.b(), b0Var.f(), b0Var.g(), b0Var.a());
    }
}
