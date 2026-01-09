package d7;

import com.cv.lufick.editor.helper.Native;
/* compiled from: GDLAbstractShd.java */
/* loaded from: classes2.dex */
public abstract class a extends b {

    /* renamed from: e  reason: collision with root package name */
    protected final int f41356e;

    /* renamed from: f  reason: collision with root package name */
    protected final String f41357f;

    /* renamed from: g  reason: collision with root package name */
    protected int f41358g = 0;

    public a(String str, int i10) {
        this.f41357f = str;
        this.f41356e = i10;
    }

    @Override // d7.b
    protected void c() {
        int i10 = this.f41358g;
        if (i10 != 0) {
            Native.k(i10);
            this.f41358g = 0;
        }
    }

    protected void g() {
        if (this.f41358g == 0) {
            this.f41358g = Native.A(i(this.f41357f), this.f41356e);
        }
    }

    public int h() {
        g();
        return this.f41358g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String i(String str) {
        return str;
    }
}
