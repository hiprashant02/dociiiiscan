package com.cv.lufick.common.misc;

import android.graphics.Typeface;
import android.util.LruCache;
/* compiled from: LoadFontStyle.java */
/* loaded from: classes2.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    private static final LruCache<String, Typeface> f13735a = new LruCache<>(12);

    public static Typeface a(String str) {
        try {
            String[] split = str.split("/");
            String str2 = split[split.length - 1];
            LruCache<String, Typeface> lruCache = f13735a;
            Typeface typeface = lruCache.get(str2);
            if (typeface == null) {
                typeface = Typeface.createFromAsset(com.cv.lufick.common.helper.c.d().getAssets(), str);
                lruCache.put(str2, typeface);
            }
            if (typeface == null) {
                return Typeface.create((String) null, 0);
            }
            return typeface;
        } catch (Exception e10) {
            o6.a.h(e10);
            return Typeface.create((String) null, 0);
        }
    }
}
