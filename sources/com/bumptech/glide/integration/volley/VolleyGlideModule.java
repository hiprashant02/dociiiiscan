package com.bumptech.glide.integration.volley;

import android.content.Context;
import com.bumptech.glide.Registry;
import com.bumptech.glide.c;
import com.bumptech.glide.integration.volley.a;
import g3.h;
import java.io.InputStream;
import o3.b;
@Deprecated
/* loaded from: classes.dex */
public class VolleyGlideModule implements b {
    @Override // o3.b
    public void b(Context context, com.bumptech.glide.b bVar, Registry registry) {
        registry.r(h.class, InputStream.class, new a.C0157a(context));
    }

    @Override // o3.b
    public void a(Context context, c cVar) {
    }
}
