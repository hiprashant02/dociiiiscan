package e0;

import android.util.Size;
import androidx.camera.core.impl.p2;
import androidx.camera.core.impl.x0;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
/* compiled from: UseCaseConfigUtil.java */
/* loaded from: classes.dex */
public final class d {
    public static void a(p2.a<?, ?, ?> aVar, int i10) {
        Size M;
        x0 x0Var = (x0) aVar.d();
        int E = x0Var.E(-1);
        if (E == -1 || E != i10) {
            ((x0.a) aVar).b(i10);
        }
        if (E != -1 && i10 != -1 && E != i10) {
            if (Math.abs(y.b.b(i10) - y.b.b(E)) % SubsamplingScaleImageView.ORIENTATION_180 == 90 && (M = x0Var.M(null)) != null) {
                ((x0.a) aVar).c(new Size(M.getHeight(), M.getWidth()));
            }
        }
    }
}
