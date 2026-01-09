package g3;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
/* compiled from: ByteBufferEncoder.java */
/* loaded from: classes.dex */
public class c implements b3.a<ByteBuffer> {
    @Override // b3.a
    /* renamed from: c */
    public boolean a(ByteBuffer byteBuffer, File file, b3.d dVar) {
        try {
            t3.a.f(byteBuffer, file);
            return true;
        } catch (IOException e10) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e10);
            }
            return false;
        }
    }
}
