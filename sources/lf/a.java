package lf;

import com.facebook.spectrum.image.ImageSize;
import com.lowagie.text.n0;
import java.io.InputStream;
import okhttp3.internal.http2.Settings;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: InputMeta.java */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    InputStream f48468a;

    /* renamed from: b  reason: collision with root package name */
    int f48469b;

    public a(InputStream inputStream) {
        this.f48468a = inputStream;
    }

    public int a() {
        return this.f48469b;
    }

    public int b() {
        this.f48469b++;
        return this.f48468a.read() & LoaderCallbackInterface.INIT_FAILED;
    }

    public sj.a c() {
        int b10 = b();
        int b11 = b();
        int b12 = b();
        b();
        return new sj.a(b10, b11, b12);
    }

    public int d() {
        this.f48469b += 4;
        int read = this.f48468a.read();
        if (read < 0) {
            return 0;
        }
        return read + (this.f48468a.read() << 8) + (this.f48468a.read() << 16) + (this.f48468a.read() << 24);
    }

    public int e() {
        int f10 = f();
        if (f10 > 32767) {
            return f10 - ImageSize.MAX_IMAGE_SIDE_DIMENSION;
        }
        return f10;
    }

    public int f() {
        this.f48469b += 2;
        int read = this.f48468a.read();
        if (read < 0) {
            return 0;
        }
        return (read + (this.f48468a.read() << 8)) & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
    }

    public void g(int i10) {
        this.f48469b += i10;
        n0.i(this.f48468a, i10);
    }
}
