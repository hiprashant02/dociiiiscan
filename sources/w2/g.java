package w2;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import android.widget.Toast;
import com.box.sdk.android.R$drawable;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* compiled from: SdkUtils.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    protected static final int[] f54085a = {-4056997, -1231017, -103524, -680300, -551424, -675045, -4733409, -14237055, -15359317, -11221777, -15620865, -9467905, -12627501, -10011977, -5552196};

    /* renamed from: b  reason: collision with root package name */
    private static final char[] f54086b = "0123456789abcdef".toCharArray();

    /* renamed from: c  reason: collision with root package name */
    private static HashMap<Integer, Long> f54087c = new b(10);

    /* renamed from: d  reason: collision with root package name */
    public static long f54088d = 3000;

    /* renamed from: e  reason: collision with root package name */
    private static String f54089e = "%4.0f B";

    /* renamed from: f  reason: collision with root package name */
    private static String f54090f = "%4.1f KB";

    /* renamed from: g  reason: collision with root package name */
    private static String f54091g = "%4.1f MB";

    /* renamed from: h  reason: collision with root package name */
    private static String f54092h = "%4.1f GB";

    /* renamed from: i  reason: collision with root package name */
    private static String f54093i = "%4.1f TB";

    /* renamed from: j  reason: collision with root package name */
    private static String f54094j = "";

    /* compiled from: SdkUtils.java */
    /* loaded from: classes.dex */
    static class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable);
        }
    }

    /* compiled from: SdkUtils.java */
    /* loaded from: classes.dex */
    static class b extends HashMap<Integer, Long> {
        b(int i10) {
            super(i10);
        }

        private void a() {
            long currentTimeMillis = System.currentTimeMillis() - g.f54088d;
            for (Map.Entry<Integer, Long> entry : entrySet()) {
                if (entry.getValue().longValue() < currentTimeMillis) {
                    g.f54087c.remove(entry);
                }
            }
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        /* renamed from: b */
        public Long put(Integer num, Long l10) {
            Long l11 = (Long) super.put(num, l10);
            if (size() > 9) {
                a();
            }
            return l11;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SdkUtils.java */
    /* loaded from: classes.dex */
    public static class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f54095a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f54096b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f54097c;

        c(int i10, Context context, int i11) {
            this.f54095a = i10;
            this.f54096b = context;
            this.f54097c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.f54087c.put(Integer.valueOf(this.f54095a), Long.valueOf(System.currentTimeMillis()));
            Toast.makeText(this.f54096b, this.f54095a, this.f54097c).show();
        }
    }

    public static ThreadPoolExecutor b(int i10, int i11, long j10, TimeUnit timeUnit) {
        return new h(i10, i11, j10, timeUnit, new LinkedBlockingQueue(), new a());
    }

    public static boolean c(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return false;
            }
            for (File file2 : listFiles) {
                c(file2);
            }
        }
        return file.delete();
    }

    public static String d() {
        return UUID.randomUUID().toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String e(android.content.Context r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "getAssetFile"
            android.content.res.AssetManager r6 = r6.getAssets()
            r1 = 0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            r2.<init>()     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            java.io.InputStream r6 = r6.open(r7)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            r6 = 1
        L1b:
            java.lang.String r4 = r3.readLine()     // Catch: java.io.IOException -> L3b java.lang.Throwable -> L4f
            if (r4 == 0) goto L2e
            if (r6 == 0) goto L25
            r6 = 0
            goto L2a
        L25:
            r5 = 10
            r2.append(r5)     // Catch: java.io.IOException -> L3b java.lang.Throwable -> L4f
        L2a:
            r2.append(r4)     // Catch: java.io.IOException -> L3b java.lang.Throwable -> L4f
            goto L1b
        L2e:
            java.lang.String r6 = r2.toString()     // Catch: java.io.IOException -> L3b java.lang.Throwable -> L4f
            r3.close()     // Catch: java.lang.Exception -> L36
            goto L3a
        L36:
            r1 = move-exception
            w2.b.b(r0, r7, r1)
        L3a:
            return r6
        L3b:
            r6 = move-exception
            goto L41
        L3d:
            r6 = move-exception
            goto L51
        L3f:
            r6 = move-exception
            r3 = r1
        L41:
            w2.b.b(r0, r7, r6)     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L4e
            r3.close()     // Catch: java.lang.Exception -> L4a
            goto L4e
        L4a:
            r6 = move-exception
            w2.b.b(r0, r7, r6)
        L4e:
            return r1
        L4f:
            r6 = move-exception
            r1 = r3
        L51:
            if (r1 == 0) goto L5b
            r1.close()     // Catch: java.lang.Exception -> L57
            goto L5b
        L57:
            r1 = move-exception
            w2.b.b(r0, r7, r1)
        L5b:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.g.e(android.content.Context, java.lang.String):java.lang.String");
    }

    public static boolean f(String str) {
        if (str != null && str.trim().length() != 0) {
            return false;
        }
        return true;
    }

    public static boolean g(String str) {
        if (str != null && str.length() != 0) {
            return false;
        }
        return true;
    }

    public static boolean h(Context context) {
        return i((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity"));
    }

    private static boolean i(ConnectivityManager connectivityManager) {
        Network[] allNetworks = connectivityManager.getAllNetworks();
        if (allNetworks != null) {
            for (Network network : allNetworks) {
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
                if (networkInfo != null && networkInfo.isConnected() && (networkInfo.getType() == 1 || networkInfo.getType() == 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void j(Context context, TextView textView, int i10) {
        String str;
        if (i10 >= 100) {
            str = "+99";
        } else {
            str = "+" + Integer.toString(i10);
        }
        k(textView);
        textView.setTextColor(-15101218);
        textView.setText(str);
    }

    public static void k(TextView textView) {
        m(textView, -1, -15101218);
    }

    public static void l(TextView textView, int i10) {
        int[] iArr = f54085a;
        m(textView, iArr[i10 % iArr.length], -1);
    }

    public static void m(TextView textView, int i10, int i11) {
        GradientDrawable gradientDrawable = (GradientDrawable) textView.getResources().getDrawable(R$drawable.boxsdk_thumb_background);
        gradientDrawable.setColorFilter(i10, PorterDuff.Mode.MULTIPLY);
        gradientDrawable.setStroke(3, i11);
        textView.setBackground(gradientDrawable);
    }

    public static void n(Context context, TextView textView, String str) {
        char c10;
        char c11;
        char c12 = 0;
        if (str != null) {
            String[] split = str.split(TokenAuthenticationScheme.SCHEME_DELIMITER);
            if (split[0].length() > 0) {
                c11 = split[0].charAt(0);
            } else {
                c11 = 0;
            }
            if (split.length > 1) {
                c12 = split[split.length - 1].charAt(0);
            }
            c10 = c12;
            c12 = c11;
        } else {
            c10 = 0;
        }
        l(textView, c12 + c10);
        textView.setText(c12 + "" + c10);
        textView.setTextColor(-1);
    }

    public static void o(Context context, int i10, int i11) {
        Long l10 = f54087c.get(Integer.valueOf(i10));
        if (l10 != null && l10.longValue() + f54088d < System.currentTimeMillis()) {
            return;
        }
        Looper mainLooper = Looper.getMainLooper();
        if (Thread.currentThread().equals(mainLooper.getThread())) {
            f54087c.put(Integer.valueOf(i10), Long.valueOf(System.currentTimeMillis()));
            Toast.makeText(context, i10, i11).show();
            return;
        }
        new Handler(mainLooper).post(new c(i10, context, i11));
    }
}
