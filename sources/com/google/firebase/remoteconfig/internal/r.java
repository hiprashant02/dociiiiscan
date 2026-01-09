package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.ironsource.cc;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
/* compiled from: ConfigRealtimeHttpClient.java */
/* loaded from: classes2.dex */
public class r {

    /* renamed from: q */
    static final int[] f19807q = {2, 4, 8, 16, 32, 64, 128, 256};

    /* renamed from: r */
    private static final Pattern f19808r = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* renamed from: a */
    private final Set<jd.c> f19809a;

    /* renamed from: c */
    private int f19811c;

    /* renamed from: g */
    private final ScheduledExecutorService f19815g;

    /* renamed from: h */
    private final ConfigFetchHandler f19816h;

    /* renamed from: i */
    private final com.google.firebase.e f19817i;

    /* renamed from: j */
    private final bd.e f19818j;

    /* renamed from: k */
    f f19819k;

    /* renamed from: l */
    private final Context f19820l;

    /* renamed from: m */
    private final String f19821m;

    /* renamed from: p */
    private final o f19824p;

    /* renamed from: f */
    private final int f19814f = 8;

    /* renamed from: b */
    private boolean f19810b = false;

    /* renamed from: n */
    private final Random f19822n = new Random();

    /* renamed from: o */
    private final Clock f19823o = DefaultClock.getInstance();

    /* renamed from: d */
    private boolean f19812d = false;

    /* renamed from: e */
    private boolean f19813e = false;

    /* compiled from: ConfigRealtimeHttpClient.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        a() {
            r.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            r.this.d();
        }
    }

    public r(com.google.firebase.e eVar, bd.e eVar2, ConfigFetchHandler configFetchHandler, f fVar, Context context, String str, Set<jd.c> set, o oVar, ScheduledExecutorService scheduledExecutorService) {
        this.f19809a = set;
        this.f19815g = scheduledExecutorService;
        this.f19811c = Math.max(8 - oVar.g().b(), 1);
        this.f19817i = eVar;
        this.f19816h = configFetchHandler;
        this.f19818j = eVar2;
        this.f19819k = fVar;
        this.f19820l = context;
        this.f19821m = str;
        this.f19824p = oVar;
    }

    private void C(Date date) {
        int b10 = this.f19824p.g().b() + 1;
        this.f19824p.n(b10, new Date(date.getTime() + m(b10)));
    }

    private synchronized boolean e() {
        boolean z10;
        if (!this.f19809a.isEmpty() && !this.f19810b && !this.f19812d) {
            if (!this.f19813e) {
                z10 = true;
            }
        }
        z10 = false;
        return z10;
    }

    private JSONObject h() {
        HashMap hashMap = new HashMap();
        hashMap.put("project", j(this.f19817i.n().c()));
        hashMap.put("namespace", this.f19821m);
        hashMap.put("lastKnownVersionNumber", Long.toString(this.f19816h.r()));
        hashMap.put("appId", this.f19817i.n().c());
        hashMap.put("sdkVersion", "21.4.0");
        return new JSONObject(hashMap);
    }

    public synchronized void i() {
        this.f19812d = true;
    }

    private static String j(String str) {
        Matcher matcher = f19808r.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    private String k() {
        try {
            Context context = this.f19820l;
            byte[] packageCertificateHashBytes = AndroidUtilsLight.getPackageCertificateHashBytes(context, context.getPackageName());
            if (packageCertificateHashBytes == null) {
                Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + this.f19820l.getPackageName());
                return null;
            }
            return Hex.bytesToStringUppercase(packageCertificateHashBytes, false);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.i("FirebaseRemoteConfig", "No such package: " + this.f19820l.getPackageName());
            return null;
        }
    }

    private void l(HttpURLConnection httpURLConnection) {
        this.f19818j.a(false).onSuccessTask(this.f19815g, new q(httpURLConnection));
    }

    private long m(int i10) {
        int[] iArr = f19807q;
        int length = iArr.length;
        if (i10 >= length) {
            i10 = length;
        }
        long millis = TimeUnit.MINUTES.toMillis(iArr[i10 - 1]);
        return (millis / 2) + this.f19822n.nextInt((int) millis);
    }

    private String n(String str) {
        return String.format("https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/%s/namespaces/%s:streamFetchInvalidations", j(this.f19817i.n().c()), str);
    }

    private URL o() {
        try {
            return new URL(n(this.f19821m));
        } catch (MalformedURLException unused) {
            Log.e("FirebaseRemoteConfig", "URL is malformed");
            return null;
        }
    }

    private boolean p(int i10) {
        if (i10 != 408 && i10 != 429 && i10 != 502 && i10 != 503 && i10 != 504) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ Task q(HttpURLConnection httpURLConnection, com.google.firebase.installations.f fVar) {
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", fVar.b());
        return Tasks.forResult(null);
    }

    private synchronized void r(long j10) {
        if (!e()) {
            return;
        }
        int i10 = this.f19811c;
        if (i10 > 0) {
            this.f19811c = i10 - 1;
            this.f19815g.schedule(new a(), j10, TimeUnit.MILLISECONDS);
        } else if (!this.f19813e) {
            t(new FirebaseRemoteConfigClientException("Unable to connect to the server. Check your connection and try again.", FirebaseRemoteConfigException.Code.CONFIG_UPDATE_STREAM_ERROR));
        }
    }

    private String s(InputStream inputStream) {
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb2.append(readLine);
            }
        } catch (IOException unused) {
            if (sb2.length() == 0) {
                return "Unable to connect to the server, access is forbidden. HTTP status code: 403";
            }
        }
        return sb2.toString();
    }

    public synchronized void t(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        for (jd.c cVar : this.f19809a) {
            cVar.a(firebaseRemoteConfigException);
        }
    }

    private synchronized void u() {
        this.f19811c = 8;
    }

    private void w(HttpURLConnection httpURLConnection) {
        l(httpURLConnection);
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.f19817i.n().b());
        httpURLConnection.setRequestProperty("X-Android-Package", this.f19820l.getPackageName());
        httpURLConnection.setRequestProperty("X-Android-Cert", k());
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Accept-Response-Streaming", "true");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
    }

    private synchronized void x(boolean z10) {
        this.f19810b = z10;
    }

    private void z(HttpURLConnection httpURLConnection) {
        httpURLConnection.setRequestMethod("POST");
        byte[] bytes = h().toString().getBytes(cc.N);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bytes);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    public synchronized com.google.firebase.remoteconfig.internal.b A(HttpURLConnection httpURLConnection) {
        return new com.google.firebase.remoteconfig.internal.b(httpURLConnection, this.f19816h, this.f19819k, this.f19809a, new b(), this.f19815g);
    }

    public void B() {
        r(0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x012c  */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d() {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.remoteconfig.internal.r.d():void");
    }

    public void f(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            try {
                httpURLConnection.getInputStream().close();
                if (httpURLConnection.getErrorStream() != null) {
                    httpURLConnection.getErrorStream().close();
                }
            } catch (IOException unused) {
            }
        }
    }

    public HttpURLConnection g() {
        HttpURLConnection httpURLConnection = (HttpURLConnection) o().openConnection();
        w(httpURLConnection);
        z(httpURLConnection);
        return httpURLConnection;
    }

    public synchronized void v() {
        r(Math.max(0L, this.f19824p.g().a().getTime() - new Date(this.f19823o.currentTimeMillis()).getTime()));
    }

    public void y(boolean z10) {
        this.f19813e = z10;
    }

    /* compiled from: ConfigRealtimeHttpClient.java */
    /* loaded from: classes2.dex */
    public class b implements jd.c {
        b() {
            r.this = r1;
        }

        @Override // jd.c
        public void a(FirebaseRemoteConfigException firebaseRemoteConfigException) {
            r.this.i();
            r.this.t(firebaseRemoteConfigException);
        }

        @Override // jd.c
        public void b(jd.b bVar) {
        }
    }
}
