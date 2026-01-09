package y6;

import android.graphics.Bitmap;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.editor.helper.Native;
/* compiled from: GDLImgText.java */
/* loaded from: classes2.dex */
public class c extends x6.a {

    /* renamed from: o  reason: collision with root package name */
    private int f55169o;

    /* renamed from: p  reason: collision with root package name */
    private int f55170p;

    public c() {
        super(3553);
        this.f55169o = 0;
        this.f55170p = 0;
    }

    public void A(Bitmap bitmap) {
        int j10 = x6.a.j();
        B(bitmap, j10, j10);
    }

    public void B(Bitmap bitmap, int i10, int i11) {
        g();
        int j10 = x6.a.j();
        int min = Math.min(x6.a.y(i10), j10);
        int min2 = Math.min(x6.a.y(i11), j10);
        if (bitmap.getWidth() > min || bitmap.getHeight() > min2) {
            bitmap = Bitmap.createScaledBitmap(bitmap, Math.min(j10, bitmap.getWidth()), Math.min(j10, bitmap.getHeight()), true);
        }
        this.f55169o = bitmap.getWidth();
        this.f55170p = bitmap.getHeight();
        int i12 = this.f54646f;
        if (i12 != 0) {
            Native.P(i12, bitmap);
            w();
            return;
        }
        r2.o("Text", "text load failed");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // x6.a, d7.b
    public void c() {
        super.c();
        this.f55169o = 0;
        this.f55170p = 0;
    }

    @Override // x6.a
    public int l() {
        return this.f55170p;
    }

    @Override // x6.a
    public int n() {
        return this.f55169o;
    }

    @Override // x6.a
    public boolean p() {
        return false;
    }

    @Override // x6.a
    public void s(int i10) {
        u(this.f54651k, this.f54650j, this.f54652l, this.f54653m);
    }
}
