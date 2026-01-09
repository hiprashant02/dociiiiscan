package kh;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.io.FileNotFoundException;
/* compiled from: ImageHolder.java */
/* loaded from: classes2.dex */
public class d extends rh.c {

    /* renamed from: e  reason: collision with root package name */
    private hh.a f47789e;

    public d(Drawable drawable) {
        super(drawable);
    }

    public static void f(d dVar, ImageView imageView, int i10, boolean z10, int i11) {
        if (dVar != null && imageView != null) {
            Drawable h10 = h(dVar, imageView.getContext(), i10, z10, i11);
            if (h10 != null) {
                imageView.setImageDrawable(h10);
                imageView.setVisibility(0);
            } else if (dVar.b() != null) {
                imageView.setImageBitmap(dVar.b());
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        } else if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public static Drawable h(d dVar, Context context, int i10, boolean z10, int i11) {
        if (dVar == null) {
            return null;
        }
        return dVar.g(context, i10, z10, i11);
    }

    public Drawable g(Context context, int i10, boolean z10, int i11) {
        Drawable c10 = c();
        if (this.f47789e != null) {
            c10 = new dh.c(context, this.f47789e).k(i10).L(24).D(i11);
        } else if (d() != -1) {
            c10 = g.a.b(context, d());
        } else if (e() != null) {
            try {
                c10 = Drawable.createFromStream(context.getContentResolver().openInputStream(e()), e().toString());
            } catch (FileNotFoundException unused) {
            }
        }
        if (c10 != null && z10 && this.f47789e == null) {
            Drawable mutate = c10.mutate();
            mutate.setColorFilter(i10, PorterDuff.Mode.SRC_IN);
            return mutate;
        }
        return c10;
    }
}
