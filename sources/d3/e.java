package d3;

import android.graphics.Bitmap;
/* compiled from: BitmapPoolAdapter.java */
/* loaded from: classes.dex */
public class e implements d {
    @Override // d3.d
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // d3.d
    public Bitmap d(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // d3.d
    public Bitmap e(int i10, int i11, Bitmap.Config config) {
        return d(i10, i11, config);
    }

    @Override // d3.d
    public void b() {
    }

    @Override // d3.d
    public void a(int i10) {
    }
}
