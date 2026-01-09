package z2;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
/* compiled from: GifDecoder.java */
/* loaded from: classes.dex */
public interface a {

    /* compiled from: GifDecoder.java */
    /* renamed from: z2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0762a {
        void a(Bitmap bitmap);

        byte[] b(int i10);

        Bitmap c(int i10, int i11, Bitmap.Config config);

        int[] d(int i10);

        void e(byte[] bArr);

        void f(int[] iArr);
    }

    int a();

    Bitmap b();

    void c();

    void clear();

    int d();

    void e(Bitmap.Config config);

    int f();

    void g();

    ByteBuffer getData();

    int h();
}
