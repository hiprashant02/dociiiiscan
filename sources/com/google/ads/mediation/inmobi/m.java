package com.google.ads.mediation.inmobi;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: InMobiMemoryCache.java */
/* loaded from: classes2.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Drawable> f16368a = Collections.synchronizedMap(new LinkedHashMap(10, 1.5f, true));

    /* renamed from: b  reason: collision with root package name */
    long f16369b = 0;

    /* renamed from: c  reason: collision with root package name */
    private long f16370c = 1000000;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m() {
        e(Runtime.getRuntime().maxMemory() / 4);
    }

    private void a() {
        Log.i("MemoryCache", "cache size=" + this.f16369b + " length=" + this.f16368a.size());
        if (this.f16369b > this.f16370c) {
            Iterator<Map.Entry<String, Drawable>> it2 = this.f16368a.entrySet().iterator();
            while (it2.hasNext()) {
                this.f16369b -= c(((BitmapDrawable) it2.next().getValue()).getBitmap());
                it2.remove();
                if (this.f16369b <= this.f16370c) {
                    break;
                }
            }
            Log.i("MemoryCache", "Clean cache. New size " + this.f16368a.size());
        }
    }

    private long c(Bitmap bitmap) {
        if (bitmap == null) {
            return 0L;
        }
        return bitmap.getRowBytes() * bitmap.getHeight();
    }

    private void e(long j10) {
        this.f16370c = j10;
        Log.i("MemoryCache", "MemoryCache will use up to " + ((this.f16370c / 1024.0d) / 1024.0d) + "MB");
    }

    public Drawable b(String str) {
        try {
            if (!this.f16368a.containsKey(str)) {
                return null;
            }
            return this.f16368a.get(str);
        } catch (NullPointerException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(String str, Drawable drawable) {
        try {
            if (this.f16368a.containsKey(str)) {
                this.f16369b -= c(((BitmapDrawable) this.f16368a.get(str)).getBitmap());
            }
            this.f16368a.put(str, drawable);
            this.f16369b += c(((BitmapDrawable) drawable).getBitmap());
            a();
            Log.d("MemoryCache", "Drawable used from cache");
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
