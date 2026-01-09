package m8;

import java.io.Serializable;
import org.json.JSONObject;
/* compiled from: CompressionModel.java */
/* loaded from: classes2.dex */
public class a implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private int f48767a = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f48768b = -1;

    /* renamed from: c  reason: collision with root package name */
    private int f48769c = -1;

    /* renamed from: d  reason: collision with root package name */
    private int f48770d = 100;

    /* renamed from: e  reason: collision with root package name */
    private boolean f48771e = false;

    public int a(int i10, int i11) {
        return (int) (((this.f48770d / 100.0f) * (i11 - i10)) + i10);
    }

    public int b() {
        return this.f48769c;
    }

    public int c() {
        return this.f48768b;
    }

    public JSONObject d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.f48767a);
            jSONObject.put("height", this.f48768b);
            jSONObject.put("dpi", this.f48769c);
            jSONObject.put("quality", this.f48770d);
            jSONObject.put("high_compression", this.f48771e);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("CompressionModel", jSONObject);
            return jSONObject2;
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public int e() {
        return this.f48770d;
    }

    public int f() {
        return this.f48767a;
    }

    public boolean g() {
        if (this.f48767a <= 0 && this.f48768b <= 0 && this.f48769c <= 0) {
            int i10 = this.f48770d;
            if ((i10 < 0 || i10 >= 100) && !this.f48771e) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean h() {
        return this.f48771e;
    }

    public void i(int i10) {
        this.f48769c = i10;
    }

    public void j(int i10) {
        this.f48768b = i10;
    }

    public void k(boolean z10) {
        this.f48771e = z10;
    }

    public void l(int i10) {
        this.f48770d = i10;
    }

    public void m(int i10) {
        this.f48767a = i10;
    }
}
