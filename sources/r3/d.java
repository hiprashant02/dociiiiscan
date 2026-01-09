package r3;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import r3.f;
/* compiled from: DrawableCrossFadeTransition.java */
/* loaded from: classes.dex */
public class d implements f<Drawable> {

    /* renamed from: a  reason: collision with root package name */
    private final int f51323a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f51324b;

    public d(int i10, boolean z10) {
        this.f51323a = i10;
        this.f51324b = z10;
    }

    @Override // r3.f
    /* renamed from: b */
    public boolean a(Drawable drawable, f.a aVar) {
        Drawable c10 = aVar.c();
        if (c10 == null) {
            c10 = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{c10, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f51324b);
        transitionDrawable.startTransition(this.f51323a);
        aVar.b(transitionDrawable);
        return true;
    }
}
