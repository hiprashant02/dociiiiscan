package x;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.d1;
import androidx.camera.core.i1;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
/* compiled from: TakePictureRequest.java */
/* loaded from: classes.dex */
public abstract class f1 {

    /* renamed from: a */
    private int f54489a = new d0.a().a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TakePictureRequest.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(f1 f1Var);
    }

    public /* synthetic */ void q(int i10) {
        if (l() != null) {
            l().onCaptureProcessProgressed(i10);
        } else if (j() != null) {
            j().a(i10);
        }
    }

    public /* synthetic */ void r(ImageCaptureException imageCaptureException) {
        boolean z10;
        boolean z11 = true;
        if (j() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (l() == null) {
            z11 = false;
        }
        if (z10 && !z11) {
            d1.e j10 = j();
            Objects.requireNonNull(j10);
            j10.d(imageCaptureException);
        } else if (z11 && !z10) {
            d1.f l10 = l();
            Objects.requireNonNull(l10);
            l10.c(imageCaptureException);
        } else {
            throw new IllegalStateException("One and only one callback is allowed.");
        }
    }

    public /* synthetic */ void s(Bitmap bitmap) {
        if (l() != null) {
            l().b(bitmap);
        } else if (j() != null) {
            j().e(bitmap);
        }
    }

    public /* synthetic */ void t(d1.h hVar) {
        d1.f l10 = l();
        Objects.requireNonNull(l10);
        Objects.requireNonNull(hVar);
        l10.d(hVar);
    }

    public /* synthetic */ void u(i1 i1Var) {
        d1.e j10 = j();
        Objects.requireNonNull(j10);
        Objects.requireNonNull(i1Var);
        j10.c(i1Var);
    }

    public static f1 v(Executor executor, d1.e eVar, d1.f fVar, d1.g gVar, Rect rect, Matrix matrix, int i10, int i11, int i12, List<androidx.camera.core.impl.m> list) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14 = true;
        if (fVar == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (gVar == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 == z11) {
            z12 = true;
        } else {
            z12 = false;
        }
        androidx.core.util.i.b(z12, "onDiskCallback and outputFileOptions should be both null or both non-null.");
        if (fVar == null) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (eVar != null) {
            z14 = false;
        }
        androidx.core.util.i.b(z14 ^ z13, "One and only one on-disk or in-memory callback should be present.");
        return new h(executor, eVar, fVar, gVar, rect, matrix, i10, i11, i12, list);
    }

    public void A(i1 i1Var) {
        g().execute(new e1(this, i1Var));
    }

    public boolean f() {
        y.l.a();
        int i10 = this.f54489a;
        if (i10 > 0) {
            this.f54489a = i10 - 1;
            return true;
        }
        return false;
    }

    public abstract Executor g();

    public abstract int h();

    public abstract Rect i();

    public abstract d1.e j();

    public abstract int k();

    public abstract d1.f l();

    public abstract d1.g m();

    public abstract int n();

    public abstract Matrix o();

    public abstract List<androidx.camera.core.impl.m> p();

    public void w(int i10) {
        g().execute(new b1(this, i10));
    }

    public void x(ImageCaptureException imageCaptureException) {
        g().execute(new a1(this, imageCaptureException));
    }

    public void y(Bitmap bitmap) {
        g().execute(new c1(this, bitmap));
    }

    public void z(d1.h hVar) {
        g().execute(new d1(this, hVar));
    }
}
