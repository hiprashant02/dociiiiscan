package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TintResources.java */
/* loaded from: classes.dex */
public class o1 extends f1 {

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference<Context> f1703b;

    public o1(Context context, Resources resources) {
        super(resources);
        this.f1703b = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i10) {
        Drawable a10 = a(i10);
        Context context = this.f1703b.get();
        if (a10 != null && context != null) {
            e1.g().w(context, i10, a10);
        }
        return a10;
    }
}
