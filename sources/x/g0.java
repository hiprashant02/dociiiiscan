package x;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.i1;
import androidx.camera.core.impl.o;
import androidx.camera.core.internal.utils.ImageUtil;
import java.io.IOException;
import x.p0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProcessingInput2Packet.java */
/* loaded from: classes.dex */
public final class g0 implements f0.a0<p0.b, f0.b0<i1>> {
    private static f0.b0<i1> b(q0 q0Var, y.g gVar, i1 i1Var) {
        return f0.b0.k(i1Var, gVar, q0Var.b(), q0Var.f(), q0Var.g(), d(i1Var));
    }

    private static f0.b0<i1> c(q0 q0Var, y.g gVar, i1 i1Var) {
        Size size = new Size(i1Var.getWidth(), i1Var.getHeight());
        int f10 = q0Var.f() - gVar.s();
        Size e10 = e(f10, size);
        Matrix d10 = y.m.d(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), new RectF(0.0f, 0.0f, e10.getWidth(), e10.getHeight()), f10);
        return f0.b0.l(i1Var, gVar, e10, f(q0Var.b(), d10), gVar.s(), g(q0Var.g(), d10), d(i1Var));
    }

    private static androidx.camera.core.impl.o d(i1 i1Var) {
        if (i1Var.Q0() instanceof a0.b) {
            return ((a0.b) i1Var.Q0()).e();
        }
        return o.a.l();
    }

    private static Size e(int i10, Size size) {
        if (y.m.i(y.m.u(i10))) {
            return new Size(size.getHeight(), size.getWidth());
        }
        return size;
    }

    private static Rect f(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    private static Matrix g(Matrix matrix, Matrix matrix2) {
        Matrix matrix3 = new Matrix(matrix);
        matrix3.postConcat(matrix2);
        return matrix3;
    }

    @Override // f0.a0
    /* renamed from: a */
    public f0.b0<i1> apply(p0.b bVar) {
        y.g j10;
        i1 a10 = bVar.a();
        q0 b10 = bVar.b();
        if (ImageUtil.j(a10.getFormat())) {
            try {
                j10 = y.g.j(a10);
                a10.j0()[0].z().rewind();
            } catch (IOException e10) {
                throw new ImageCaptureException(1, "Failed to extract EXIF data.", e10);
            }
        } else {
            j10 = null;
        }
        if (z.f54596g.b(a10)) {
            androidx.core.util.i.h(j10, "JPEG image must have exif.");
            return c(b10, j10, a10);
        }
        return b(b10, j10, a10);
    }
}
