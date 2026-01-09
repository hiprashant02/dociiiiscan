package i7;

import android.graphics.PointF;
import java.util.Map;
/* compiled from: CropRotateModel.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public Map<Integer, PointF> f44949a;

    /* renamed from: b  reason: collision with root package name */
    public int f44950b;

    /* renamed from: c  reason: collision with root package name */
    public int f44951c;

    /* renamed from: d  reason: collision with root package name */
    public float f44952d;

    public h(Map<Integer, PointF> map, float f10) {
        this.f44949a = z7.a.b(map);
        this.f44952d = f10;
    }

    public boolean a() {
        Map<Integer, PointF> map = this.f44949a;
        if (map != null && map.size() == 4 && this.f44950b > 0 && this.f44951c > 0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f44950b != hVar.f44950b || this.f44951c != hVar.f44951c || Float.compare(hVar.f44952d, this.f44952d) != 0) {
            return false;
        }
        return this.f44949a.equals(hVar.f44949a);
    }

    public int hashCode() {
        int i10;
        int hashCode = ((((this.f44949a.hashCode() * 31) + this.f44950b) * 31) + this.f44951c) * 31;
        float f10 = this.f44952d;
        if (f10 != 0.0f) {
            i10 = Float.floatToIntBits(f10);
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }
}
