package x6;

import android.opengl.GLES20;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.misc.i;
import com.cv.lufick.editor.helper.Native;
import d7.b;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: GDLText.java */
/* loaded from: classes2.dex */
public abstract class a extends b {

    /* renamed from: n  reason: collision with root package name */
    private static int f54644n;

    /* renamed from: e  reason: collision with root package name */
    private final int f54645e;

    /* renamed from: f  reason: collision with root package name */
    public int f54646f = 0;

    /* renamed from: g  reason: collision with root package name */
    public long f54647g = 0;

    /* renamed from: h  reason: collision with root package name */
    private g7.b f54648h = null;

    /* renamed from: i  reason: collision with root package name */
    private AtomicBoolean f54649i = new AtomicBoolean();

    /* renamed from: j  reason: collision with root package name */
    public int f54650j = 9728;

    /* renamed from: k  reason: collision with root package name */
    public int f54651k = 9728;

    /* renamed from: l  reason: collision with root package name */
    public int f54652l = 33071;

    /* renamed from: m  reason: collision with root package name */
    public int f54653m = 33071;

    public a(int i10) {
        this.f54645e = i10;
    }

    public static int j() {
        if (f54644n == 0) {
            int D = Native.D();
            f54644n = D;
            if (D != 0) {
                i.f13731a = D;
            }
        }
        return f54644n;
    }

    public static boolean q(int i10) {
        if (i10 == 9728 || i10 == 9729) {
            return false;
        }
        switch (i10) {
            case 9984:
            case 9985:
            case 9986:
            case 9987:
                return true;
            default:
                r2.o("GDL", "error- fltrMode is not found");
                return false;
        }
    }

    public static int y(int i10) {
        int i11 = i10 - 1;
        if ((i10 & i11) != 0) {
            int i12 = (i11 >> 1) | i11;
            int i13 = i12 | (i12 >> 2);
            int i14 = i13 | (i13 >> 4);
            return (i14 | (i14 >> 8)) + 1;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d7.b
    public void c() {
        int i10 = this.f54646f;
        if (i10 != 0) {
            Native.l(i10);
            this.f54646f = 0;
        }
    }

    public final void g() {
        if (this.f54646f == 0) {
            int z10 = Native.z();
            this.f54646f = z10;
            if (z10 != 0) {
                s(z10);
                return;
            }
            throw new RuntimeException("Failed to create texture " + GLES20.glGetError());
        }
    }

    public void h(int i10, int i11) {
        Native.a(i10, i11, m(), this.f54646f);
    }

    public long i() {
        if (this.f54649i.compareAndSet(true, false)) {
            this.f54647g++;
        }
        return this.f54647g;
    }

    public int k() {
        g();
        return this.f54646f;
    }

    public abstract int l();

    public final int m() {
        return this.f54645e;
    }

    public abstract int n();

    public g7.b o() {
        return this.f54648h;
    }

    public abstract boolean p();

    /* JADX INFO: Access modifiers changed from: protected */
    public void r() {
        this.f54649i.set(true);
    }

    public abstract void s(int i10);

    public void t(int i10, int i11) {
        u(i10, i10, i11, i11);
    }

    public void u(int i10, int i11, int i12, int i13) {
        this.f54650j = i10;
        this.f54651k = i11;
        this.f54652l = i12;
        this.f54653m = i13;
        int i14 = this.f54646f;
        if (i14 == 0) {
            g();
        } else {
            Native.K(this.f54645e, i14, i10, i11, i12, i13);
        }
    }

    public void v(g7.b bVar) {
        this.f54648h = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void w() {
        x();
        this.f54647g++;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void x() {
        if (z()) {
            Native.O(this.f54645e, this.f54646f);
        }
    }

    public boolean z() {
        if (!q(this.f54650j) && !q(this.f54651k)) {
            return false;
        }
        return true;
    }
}
