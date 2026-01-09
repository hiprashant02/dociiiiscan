package xh;

import android.widget.ImageView;
/* compiled from: ZoomVariables.kt */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private float f54821a;

    /* renamed from: b  reason: collision with root package name */
    private float f54822b;

    /* renamed from: c  reason: collision with root package name */
    private float f54823c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView.ScaleType f54824d;

    public c(float f10, float f11, float f12, ImageView.ScaleType scaleType) {
        this.f54821a = f10;
        this.f54822b = f11;
        this.f54823c = f12;
        this.f54824d = scaleType;
    }

    public final float a() {
        return this.f54822b;
    }

    public final float b() {
        return this.f54823c;
    }

    public final float c() {
        return this.f54821a;
    }

    public final ImageView.ScaleType d() {
        return this.f54824d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Float.compare(this.f54821a, cVar.f54821a) == 0 && Float.compare(this.f54822b, cVar.f54822b) == 0 && Float.compare(this.f54823c, cVar.f54823c) == 0 && this.f54824d == cVar.f54824d) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = ((((Float.hashCode(this.f54821a) * 31) + Float.hashCode(this.f54822b)) * 31) + Float.hashCode(this.f54823c)) * 31;
        ImageView.ScaleType scaleType = this.f54824d;
        if (scaleType == null) {
            hashCode = 0;
        } else {
            hashCode = scaleType.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        float f10 = this.f54821a;
        float f11 = this.f54822b;
        float f12 = this.f54823c;
        ImageView.ScaleType scaleType = this.f54824d;
        return "ZoomVariables(scale=" + f10 + ", focusX=" + f11 + ", focusY=" + f12 + ", scaleType=" + scaleType + ")";
    }
}
