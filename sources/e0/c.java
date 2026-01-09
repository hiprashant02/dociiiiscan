package e0;

import android.util.Size;
import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: SizeUtil.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final Size f41744a = new Size(0, 0);

    /* renamed from: b  reason: collision with root package name */
    public static final Size f41745b = new Size(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 240);

    /* renamed from: c  reason: collision with root package name */
    public static final Size f41746c = new Size(640, 480);

    /* renamed from: d  reason: collision with root package name */
    public static final Size f41747d = new Size(720, 480);

    /* renamed from: e  reason: collision with root package name */
    public static final Size f41748e = new Size(1280, 720);

    /* renamed from: f  reason: collision with root package name */
    public static final Size f41749f = new Size(1920, 1080);

    /* renamed from: g  reason: collision with root package name */
    public static final Size f41750g = new Size(1920, 1440);

    public static int a(int i10, int i11) {
        return i10 * i11;
    }

    public static int b(Size size) {
        return a(size.getWidth(), size.getHeight());
    }

    public static boolean c(Size size, Size size2) {
        if (b(size) < b(size2)) {
            return true;
        }
        return false;
    }
}
