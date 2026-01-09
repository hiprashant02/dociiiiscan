package x;

import android.graphics.Bitmap;
import androidx.camera.core.i1;
import androidx.camera.core.internal.utils.ImageUtil;
import java.util.Objects;
/* compiled from: BitmapEffect.java */
/* loaded from: classes.dex */
public class j implements f0.a0<f0.b0<Bitmap>, f0.b0<Bitmap>> {

    /* renamed from: a  reason: collision with root package name */
    private final f0.y f54504a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(f0.y yVar) {
        this.f54504a = yVar;
    }

    @Override // f0.a0
    /* renamed from: a */
    public f0.b0<Bitmap> apply(f0.b0<Bitmap> b0Var) {
        i1 a10 = this.f54504a.e(new f0.v(new u0(b0Var), 1)).a();
        Objects.requireNonNull(a10);
        Bitmap d10 = ImageUtil.d(a10.j0(), a10.getWidth(), a10.getHeight());
        y.g d11 = b0Var.d();
        Objects.requireNonNull(d11);
        return f0.b0.j(d10, d11, b0Var.b(), b0Var.f(), b0Var.g(), b0Var.a());
    }
}
