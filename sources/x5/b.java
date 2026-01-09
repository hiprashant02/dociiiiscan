package x5;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.cv.lufick.common.helper.w4;
import g3.o;
/* compiled from: GlidePdfThumbLoader.java */
/* loaded from: classes2.dex */
public class b implements o<String, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f54633a;

    public b(Context context) {
        this.f54633a = context;
    }

    @Override // g3.o
    /* renamed from: c */
    public o.a<Bitmap> a(String str, int i10, int i11, b3.d dVar) {
        int i12 = 0;
        float f10 = 0.0f;
        try {
            if (str.contains("?pageNo=")) {
                String[] split = str.split("\\?pageNo=|\\?angle=");
                str = split[0];
                i12 = Integer.parseInt(split[1]);
                if (split.length > 2) {
                    f10 = Float.parseFloat(split[2]);
                }
            }
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
        return new o.a<>(w4.D0(str, i12, f10), new f(str, this.f54633a, i12, f10));
    }

    @Override // g3.o
    /* renamed from: d */
    public boolean b(String str) {
        if (str.contains("?pageNo=")) {
            str = str.split("\\?pageNo=")[0];
        }
        if (TextUtils.isEmpty(str) || !str.toLowerCase().endsWith(".pdf")) {
            return false;
        }
        return true;
    }
}
