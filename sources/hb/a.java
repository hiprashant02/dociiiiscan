package hb;

import android.graphics.Typeface;
/* compiled from: CancelableFontCallback.java */
/* loaded from: classes3.dex */
public final class a extends f {

    /* renamed from: a  reason: collision with root package name */
    private final Typeface f44370a;

    /* renamed from: b  reason: collision with root package name */
    private final InterfaceC0564a f44371b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f44372c;

    /* compiled from: CancelableFontCallback.java */
    /* renamed from: hb.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0564a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0564a interfaceC0564a, Typeface typeface) {
        this.f44370a = typeface;
        this.f44371b = interfaceC0564a;
    }

    private void d(Typeface typeface) {
        if (!this.f44372c) {
            this.f44371b.a(typeface);
        }
    }

    @Override // hb.f
    public void a(int i10) {
        d(this.f44370a);
    }

    @Override // hb.f
    public void b(Typeface typeface, boolean z10) {
        d(typeface);
    }

    public void c() {
        this.f44372c = true;
    }
}
