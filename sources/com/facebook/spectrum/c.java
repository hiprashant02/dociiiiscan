package com.facebook.spectrum;

import android.graphics.Bitmap;
import com.facebook.spectrum.e;
import com.facebook.spectrum.options.EncodeOptions;
import com.facebook.spectrum.options.Options;
import com.facebook.spectrum.options.TranscodeOptions;
import com.facebook.spectrum.plugins.SpectrumPlugin;
/* compiled from: Spectrum.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final SpectrumHybrid f16050a;

    /* renamed from: b  reason: collision with root package name */
    private final h9.c f16051b;

    private c(h9.c cVar, Configuration configuration, SpectrumPlugin[] spectrumPluginArr) {
        this.f16050a = new SpectrumHybrid(configuration, spectrumPluginArr);
        this.f16051b = (h9.c) i9.a.b(cVar);
    }

    private SpectrumResult b(e eVar, Options options, Object obj) {
        i9.a.b(eVar);
        Object a10 = this.f16051b.a(options, obj);
        try {
            try {
                SpectrumResult a11 = eVar.a(this.f16050a);
                this.f16051b.b(a10, a11);
                return a11;
            } catch (SpectrumException e10) {
                this.f16051b.c(a10, e10);
                throw e10;
            } catch (Exception e11) {
                this.f16051b.c(a10, e11);
                throw new SpectrumException(e11);
            }
        } catch (Throwable th2) {
            this.f16051b.b(a10, null);
            throw th2;
        }
    }

    public static c c(h9.c cVar, SpectrumPlugin[] spectrumPluginArr) {
        return new c(cVar, Configuration.b(), spectrumPluginArr);
    }

    public SpectrumResult a(Bitmap bitmap, a aVar, EncodeOptions encodeOptions, Object obj) {
        return b(new e.a(bitmap, aVar, encodeOptions), encodeOptions, obj);
    }

    public SpectrumResult d(b bVar, a aVar, TranscodeOptions transcodeOptions, Object obj) {
        return b(new e.c(bVar, aVar, transcodeOptions), transcodeOptions, obj);
    }
}
