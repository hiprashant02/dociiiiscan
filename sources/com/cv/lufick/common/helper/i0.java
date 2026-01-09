package com.cv.lufick.common.helper;

import android.graphics.Bitmap;
import com.facebook.spectrum.Configuration;
import com.facebook.spectrum.image.EncodedImageFormat;
import com.facebook.spectrum.image.ImageChromaSamplingMode;
import com.facebook.spectrum.image.ImageSize;
import com.facebook.spectrum.options.EncodeOptions;
import com.facebook.spectrum.options.TranscodeOptions;
import com.facebook.spectrum.plugins.SpectrumPlugin;
import com.facebook.spectrum.plugins.SpectrumPluginJpeg;
import com.facebook.spectrum.requirements.EncodeRequirement;
import com.facebook.spectrum.requirements.ResizeRequirement;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.File;
/* compiled from: CompressHelper.java */
/* loaded from: classes2.dex */
public class i0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f13421a = new Object();

    public static Configuration a() {
        Configuration.b a10 = Configuration.a();
        Boolean bool = Boolean.FALSE;
        return a10.g(bool).b(ImageChromaSamplingMode.S422).f(bool).e(bool).d(Boolean.TRUE).c(bool).a();
    }

    public static com.facebook.spectrum.c b() {
        return com.facebook.spectrum.c.c(new h9.b(6), new SpectrumPlugin[]{SpectrumPluginJpeg.c()});
    }

    public static void c(File file, int i10) {
        synchronized (f13421a) {
            File file2 = null;
            if (file != null) {
                try {
                    if (file.exists()) {
                        String j10 = x3.j(c.d());
                        File file3 = new File(j10, "rotation_temp_" + w4.L0() + "_" + file.getName());
                        try {
                            w4.u(file, file3);
                            b().d(com.facebook.spectrum.b.b(file3), com.facebook.spectrum.a.b(file), TranscodeOptions.b(new EncodeRequirement(EncodedImageFormat.f16060b, com.cv.lufick.common.misc.i.l(), EncodeRequirement.Mode.ANY)).b(ResizeRequirement.Mode.EXACT_OR_SMALLER, new ImageSize(UserMetadata.MAX_INTERNAL_KEY_SIZE, UserMetadata.MAX_INTERNAL_KEY_SIZE)).a(a()).d(i10).f(), "image_rotate");
                            e0.f(file3);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            file2 = file3;
                            e0.f(file2);
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            e0.f(null);
        }
    }

    public static void d(Bitmap bitmap, com.facebook.spectrum.a aVar) {
        r2.j("Libjpeg compressing at level:" + com.cv.lufick.common.misc.i.l(), 3);
        b().a(bitmap, aVar, EncodeOptions.b(new EncodeRequirement(EncodedImageFormat.f16060b, com.cv.lufick.common.misc.i.l(), EncodeRequirement.Mode.LOSSY)).b(ResizeRequirement.Mode.EXACT_OR_SMALLER, new ImageSize(bitmap.getWidth(), bitmap.getHeight())).a(a()).f(), "compress_camera_scan_bitmap");
    }
}
