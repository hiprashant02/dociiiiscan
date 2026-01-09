package m3;

import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.t;
import java.io.File;
import java.io.IOException;
/* compiled from: GifDrawableEncoder.java */
/* loaded from: classes.dex */
public class d implements b3.f<c> {
    @Override // b3.f
    public EncodeStrategy b(b3.d dVar) {
        return EncodeStrategy.SOURCE;
    }

    @Override // b3.a
    /* renamed from: c */
    public boolean a(t<c> tVar, File file, b3.d dVar) {
        try {
            t3.a.f(tVar.get().c(), file);
            return true;
        } catch (IOException e10) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e10);
            }
            return false;
        }
    }
}
