package d3;

import android.graphics.Bitmap;
/* compiled from: LruPoolStrategy.java */
/* loaded from: classes.dex */
interface l {
    String a(Bitmap bitmap);

    String b(int i10, int i11, Bitmap.Config config);

    void c(Bitmap bitmap);

    Bitmap d(int i10, int i11, Bitmap.Config config);

    int e(Bitmap bitmap);

    Bitmap removeLast();
}
