package kb;

import android.graphics.RectF;
import java.util.Arrays;
/* compiled from: RelativeCornerSize.java */
/* loaded from: classes3.dex */
public final class i implements c {

    /* renamed from: a  reason: collision with root package name */
    private final float f47648a;

    public i(float f10) {
        this.f47648a = f10;
    }

    private static float b(RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // kb.c
    public float a(RectF rectF) {
        return this.f47648a * b(rectF);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof i) && this.f47648a == ((i) obj).f47648a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f47648a)});
    }
}
