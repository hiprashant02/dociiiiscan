package ci;

import com.ironsource.cc;
import hk.k;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.jvm.internal.r;
import yj.z;
/* compiled from: WebViewYouTubePlayer.kt */
/* loaded from: classes3.dex */
public final class d {
    public static final String a(InputStream inputStream) {
        String S;
        r.g(inputStream, "inputStream");
        try {
            try {
                S = z.S(k.f(new BufferedReader(new InputStreamReader(inputStream, cc.N))), "\n", null, null, 0, null, null, 62, null);
                hk.b.a(inputStream, null);
                return S;
            } catch (Exception unused) {
                throw new RuntimeException("Can't parse HTML file.");
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                hk.b.a(inputStream, th2);
                throw th3;
            }
        }
    }
}
