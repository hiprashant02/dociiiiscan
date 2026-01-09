package kb;

import android.graphics.RectF;
import java.util.Arrays;
/* compiled from: AdjustedCornerSize.java */
/* loaded from: classes3.dex */
public final class b implements c {

    /* renamed from: a  reason: collision with root package name */
    private final c f47595a;

    /* renamed from: b  reason: collision with root package name */
    private final float f47596b;

    public b(float f10, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f47595a;
            f10 += ((b) cVar).f47596b;
        }
        this.f47595a = cVar;
        this.f47596b = f10;
    }

    @Override // kb.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f47595a.a(rectF) + this.f47596b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f47595a.equals(bVar.f47595a) && this.f47596b == bVar.f47596b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f47595a, Float.valueOf(this.f47596b)});
    }
}
