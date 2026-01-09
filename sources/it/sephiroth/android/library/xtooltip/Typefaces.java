package it.sephiroth.android.library.xtooltip;

import android.content.Context;
import android.graphics.Typeface;
import android.util.LruCache;
import gp.a;
import kotlin.jvm.internal.r;
/* compiled from: Typefaces.kt */
/* loaded from: classes5.dex */
public final class Typefaces {
    public static final Typefaces INSTANCE = new Typefaces();
    private static final LruCache<String, Typeface> FONT_CACHE = new LruCache<>(4);

    private Typefaces() {
    }

    public final Typeface get(Context c10, String assetPath) {
        Typeface typeface;
        r.h(c10, "c");
        r.h(assetPath, "assetPath");
        LruCache<String, Typeface> lruCache = FONT_CACHE;
        synchronized (lruCache) {
            typeface = lruCache.get(assetPath);
            if (typeface == null) {
                try {
                    typeface = Typeface.createFromAsset(c10.getAssets(), assetPath);
                    lruCache.put(assetPath, typeface);
                } catch (Exception e10) {
                    a.b("Could not get typeface '" + assetPath + "' because " + e10.getMessage(), new Object[0]);
                    return null;
                }
            }
        }
        return typeface;
    }
}
