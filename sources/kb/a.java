package kb;

import android.graphics.RectF;
import java.util.Arrays;
/* compiled from: AbsoluteCornerSize.java */
/* loaded from: classes3.dex */
public final class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private final float f47594a;

    public a(float f10) {
        this.f47594a = f10;
    }

    @Override // kb.c
    public float a(RectF rectF) {
        return this.f47594a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && this.f47594a == ((a) obj).f47594a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f47594a)});
    }
}
