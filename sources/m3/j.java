package m3;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.t;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import okhttp3.internal.http2.Http2;
/* compiled from: StreamGifDecoder.java */
/* loaded from: classes.dex */
public class j implements b3.e<InputStream, c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ImageHeaderParser> f48736a;

    /* renamed from: b  reason: collision with root package name */
    private final b3.e<ByteBuffer, c> f48737b;

    /* renamed from: c  reason: collision with root package name */
    private final d3.b f48738c;

    public j(List<ImageHeaderParser> list, b3.e<ByteBuffer, c> eVar, d3.b bVar) {
        this.f48736a = list;
        this.f48737b = eVar;
        this.f48738c = bVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Http2.INITIAL_MAX_FRAME_SIZE);
        try {
            byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e10) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e10);
                return null;
            }
            return null;
        }
    }

    @Override // b3.e
    /* renamed from: c */
    public t<c> b(InputStream inputStream, int i10, int i11, b3.d dVar) {
        byte[] e10 = e(inputStream);
        if (e10 == null) {
            return null;
        }
        return this.f48737b.b(ByteBuffer.wrap(e10), i10, i11, dVar);
    }

    @Override // b3.e
    /* renamed from: d */
    public boolean a(InputStream inputStream, b3.d dVar) {
        if (!((Boolean) dVar.c(i.f48735b)).booleanValue() && com.bumptech.glide.load.a.f(this.f48736a, inputStream, this.f48738c) == ImageHeaderParser.ImageType.GIF) {
            return true;
        }
        return false;
    }
}
