package rh;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
/* compiled from: ImageHolder.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private Uri f51922a;

    /* renamed from: b  reason: collision with root package name */
    private Drawable f51923b;

    /* renamed from: c  reason: collision with root package name */
    private Bitmap f51924c;

    /* renamed from: d  reason: collision with root package name */
    private int f51925d = -1;

    public c(Drawable drawable) {
        this.f51923b = drawable;
    }

    public static void a(Drawable drawable, int i10, Drawable drawable2, int i11, boolean z10, ImageView imageView) {
        if (drawable != null) {
            if (drawable2 != null) {
                if (z10) {
                    imageView.setImageDrawable(new qh.a(drawable, drawable2, i10, i11));
                } else {
                    imageView.setImageDrawable(sh.a.c(drawable, drawable2));
                }
            } else if (z10) {
                imageView.setImageDrawable(new qh.a(drawable, i10, i11));
            } else {
                imageView.setImageDrawable(drawable);
            }
            imageView.setVisibility(0);
            return;
        }
        imageView.setVisibility(8);
    }

    public Bitmap b() {
        return this.f51924c;
    }

    public Drawable c() {
        return this.f51923b;
    }

    public int d() {
        return this.f51925d;
    }

    public Uri e() {
        return this.f51922a;
    }
}
