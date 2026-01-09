package u2;

import android.os.SystemClock;
import com.android.volley.AuthFailureError;
import com.android.volley.ClientError;
import com.android.volley.NetworkError;
import com.android.volley.NoConnectionError;
import com.android.volley.Request;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.a;
import com.ironsource.im;
import com.microsoft.identity.common.internal.ui.webview.ProcessUtil;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.List;
/* compiled from: NetworkUtility.java */
/* loaded from: classes.dex */
final class k {

    /* compiled from: NetworkUtility.java */
    /* loaded from: classes.dex */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f53313a;

        /* renamed from: b  reason: collision with root package name */
        private final VolleyError f53314b;

        private b(String str, VolleyError volleyError) {
            this.f53313a = str;
            this.f53314b = volleyError;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Request<?> request, b bVar) {
        t2.f v10 = request.v();
        int w10 = request.w();
        try {
            v10.b(bVar.f53314b);
            request.b(String.format("%s-retry [timeout=%s]", bVar.f53313a, Integer.valueOf(w10)));
        } catch (VolleyError e10) {
            request.b(String.format("%s-timeout-giveup [timeout=%s]", bVar.f53313a, Integer.valueOf(w10)));
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t2.d b(Request<?> request, long j10, List<t2.b> list) {
        a.C0146a l10 = request.l();
        if (l10 == null) {
            return new t2.d(304, (byte[]) null, true, j10, list);
        }
        return new t2.d(304, l10.f8684a, true, j10, e.a(list, l10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] c(InputStream inputStream, int i10, c cVar) {
        byte[] bArr;
        l lVar = new l(cVar, i10);
        try {
            bArr = cVar.a(1024);
            while (true) {
                try {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    lVar.write(bArr, 0, read);
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                            com.android.volley.g.e("Error occurred when closing InputStream", new Object[0]);
                        }
                    }
                    cVar.b(bArr);
                    lVar.close();
                    throw th;
                }
            }
            byte[] byteArray = lVar.toByteArray();
            try {
                inputStream.close();
            } catch (IOException unused2) {
                com.android.volley.g.e("Error occurred when closing InputStream", new Object[0]);
            }
            cVar.b(bArr);
            lVar.close();
            return byteArray;
        } catch (Throwable th3) {
            th = th3;
            bArr = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(long j10, Request<?> request, byte[] bArr, int i10) {
        Object obj;
        if (com.android.volley.g.f8728b || j10 > 3000) {
            Object[] objArr = new Object[5];
            objArr[0] = request;
            objArr[1] = Long.valueOf(j10);
            if (bArr != null) {
                obj = Integer.valueOf(bArr.length);
            } else {
                obj = "null";
            }
            objArr[2] = obj;
            objArr[3] = Integer.valueOf(i10);
            objArr[4] = Integer.valueOf(request.v().a());
            com.android.volley.g.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b e(Request<?> request, IOException iOException, long j10, f fVar, byte[] bArr) {
        if (iOException instanceof SocketTimeoutException) {
            return new b("socket", new TimeoutError());
        }
        if (!(iOException instanceof MalformedURLException)) {
            if (fVar != null) {
                int d10 = fVar.d();
                com.android.volley.g.c("Unexpected response code %d for %s", Integer.valueOf(d10), request.y());
                if (bArr != null) {
                    t2.d dVar = new t2.d(d10, bArr, false, SystemClock.elapsedRealtime() - j10, fVar.c());
                    if (d10 != 401 && d10 != 403) {
                        if (d10 >= 400 && d10 <= 499) {
                            throw new ClientError(dVar);
                        }
                        if (d10 >= 500 && d10 <= 599 && request.O()) {
                            return new b(im.f24804a, new ServerError(dVar));
                        }
                        throw new ServerError(dVar);
                    }
                    return new b(ProcessUtil.AuthServiceProcess, new AuthFailureError(dVar));
                }
                return new b("network", new NetworkError());
            } else if (request.N()) {
                return new b("connection", new NoConnectionError());
            } else {
                throw new NoConnectionError(iOException);
            }
        }
        throw new RuntimeException("Bad URL " + request.y(), iOException);
    }
}
