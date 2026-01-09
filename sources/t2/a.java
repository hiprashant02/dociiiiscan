package t2;

import com.android.volley.VolleyError;
import com.ironsource.mediationsdk.demandOnly.e;
/* compiled from: DefaultRetryPolicy.java */
/* loaded from: classes.dex */
public class a implements f {

    /* renamed from: a  reason: collision with root package name */
    private int f52787a;

    /* renamed from: b  reason: collision with root package name */
    private int f52788b;

    /* renamed from: c  reason: collision with root package name */
    private final int f52789c;

    /* renamed from: d  reason: collision with root package name */
    private final float f52790d;

    public a() {
        this(e.b.f25543p, 1, 1.0f);
    }

    @Override // t2.f
    public int a() {
        return this.f52788b;
    }

    @Override // t2.f
    public void b(VolleyError volleyError) {
        this.f52788b++;
        int i10 = this.f52787a;
        this.f52787a = i10 + ((int) (i10 * this.f52790d));
        if (d()) {
            return;
        }
        throw volleyError;
    }

    @Override // t2.f
    public int c() {
        return this.f52787a;
    }

    protected boolean d() {
        if (this.f52788b <= this.f52789c) {
            return true;
        }
        return false;
    }

    public a(int i10, int i11, float f10) {
        this.f52787a = i10;
        this.f52789c = i11;
        this.f52790d = f10;
    }
}
