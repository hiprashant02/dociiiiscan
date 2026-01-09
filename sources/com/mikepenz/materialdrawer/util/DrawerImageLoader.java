package com.mikepenz.materialdrawer.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.microsoft.identity.common.java.AuthenticationConstants;
/* loaded from: classes2.dex */
public class DrawerImageLoader {

    /* renamed from: c  reason: collision with root package name */
    private static DrawerImageLoader f40248c;

    /* renamed from: a  reason: collision with root package name */
    private b f40249a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f40250b = false;

    /* loaded from: classes2.dex */
    public enum Tags {
        PROFILE,
        PROFILE_DRAWER_ITEM,
        ACCOUNT_HEADER
    }

    /* loaded from: classes2.dex */
    static class a extends com.mikepenz.materialdrawer.util.a {
        a() {
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        Drawable a(Context context, String str);

        void b(ImageView imageView, Uri uri, Drawable drawable, String str);
    }

    private DrawerImageLoader(b bVar) {
        this.f40249a = bVar;
    }

    public static DrawerImageLoader a() {
        if (f40248c == null) {
            f40248c = new DrawerImageLoader(new a());
        }
        return f40248c;
    }

    public boolean b(ImageView imageView, Uri uri, String str) {
        if (!this.f40250b && !"http".equals(uri.getScheme()) && !AuthenticationConstants.HTTPS_PROTOCOL_STRING.equals(uri.getScheme())) {
            return false;
        }
        b bVar = this.f40249a;
        if (bVar != null) {
            this.f40249a.b(imageView, uri, bVar.a(imageView.getContext(), str), str);
            return true;
        }
        return true;
    }
}
