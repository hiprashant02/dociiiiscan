package com.mikepenz.materialdrawer.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import com.mikepenz.materialdrawer.util.DrawerImageLoader;
/* compiled from: AbstractDrawerImageLoader.java */
/* loaded from: classes2.dex */
public abstract class a implements DrawerImageLoader.b {
    @Override // com.mikepenz.materialdrawer.util.DrawerImageLoader.b
    public Drawable a(Context context, String str) {
        return c(context);
    }

    @Override // com.mikepenz.materialdrawer.util.DrawerImageLoader.b
    public void b(ImageView imageView, Uri uri, Drawable drawable, String str) {
        d(imageView, uri, drawable);
        Log.i("MaterialDrawer", "You have not specified a ImageLoader implementation through the DrawerImageLoader.init() method, or you are still overriding the deprecated method set(ImageView iv, Uri u, Drawable d) instead of set(ImageView iv, Uri u, Drawable d, String tag)");
    }

    public Drawable c(Context context) {
        return oh.a.c(context);
    }

    public void d(ImageView imageView, Uri uri, Drawable drawable) {
    }
}
