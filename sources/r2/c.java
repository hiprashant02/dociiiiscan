package r2;

import android.content.Context;
import android.graphics.Typeface;
import androidx.collection.h;
/* compiled from: TypefaceHelper.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final h<String, Typeface> f51314a = new h<>();

    public static Typeface a(Context context, String str) {
        h<String, Typeface> hVar = f51314a;
        synchronized (hVar) {
            if (!hVar.containsKey(str)) {
                try {
                    Typeface createFromAsset = Typeface.createFromAsset(context.getAssets(), String.format("fonts/%s", str));
                    hVar.put(str, createFromAsset);
                    return createFromAsset;
                } catch (RuntimeException unused) {
                    return null;
                }
            }
            return hVar.get(str);
        }
    }
}
