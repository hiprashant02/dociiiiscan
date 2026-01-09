package u2;

import android.os.SystemClock;
import com.android.volley.Request;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
/* compiled from: BasicNetwork.java */
/* loaded from: classes.dex */
public class b implements t2.c {
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    protected final g f53280a;

    /* renamed from: b  reason: collision with root package name */
    private final a f53281b;

    /* renamed from: c  reason: collision with root package name */
    protected final c f53282c;

    public b(a aVar) {
        this(aVar, new c(4096));
    }

    @Override // t2.c
    public t2.d a(Request<?> request) {
        IOException iOException;
        f fVar;
        byte[] bArr;
        f a10;
        int d10;
        List<t2.b> c10;
        byte[] bArr2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Collections.emptyList();
            try {
                a10 = this.f53281b.a(request, e.c(request.l()));
                try {
                    d10 = a10.d();
                    c10 = a10.c();
                    break;
                } catch (IOException e10) {
                    bArr = null;
                    fVar = a10;
                    iOException = e10;
                }
            } catch (IOException e11) {
                iOException = e11;
                fVar = null;
                bArr = null;
            }
            k.a(request, k.e(request, iOException, elapsedRealtime, fVar, bArr));
        }
        if (d10 == 304) {
            return k.b(request, SystemClock.elapsedRealtime() - elapsedRealtime, c10);
        }
        InputStream a11 = a10.a();
        if (a11 != null) {
            bArr2 = k.c(a11, a10.b(), this.f53282c);
        } else {
            bArr2 = new byte[0];
        }
        k.d(SystemClock.elapsedRealtime() - elapsedRealtime, request, bArr2, d10);
        if (d10 >= 200 && d10 <= 299) {
            return new t2.d(d10, bArr2, false, SystemClock.elapsedRealtime() - elapsedRealtime, c10);
        }
        throw new IOException();
    }

    public b(a aVar, c cVar) {
        this.f53281b = aVar;
        this.f53280a = aVar;
        this.f53282c = cVar;
    }
}
