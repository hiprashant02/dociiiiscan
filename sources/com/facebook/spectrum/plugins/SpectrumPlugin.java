package com.facebook.spectrum.plugins;

import android.util.Log;
import com.facebook.jni.annotations.DoNotStrip;
@DoNotStrip
/* loaded from: classes2.dex */
public abstract class SpectrumPlugin {
    protected abstract long a();

    protected abstract void b();

    @DoNotStrip
    public final synchronized long getPlugin() {
        long a10;
        b();
        a10 = a();
        Log.d("SpectrumPlugin", String.format(null, "Created plugin at 0x%016X", Long.valueOf(a10)));
        return a10;
    }
}
