package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.box.androidsdk.content.models.BoxUser;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.android.datatransport.cct.internal.i;
import com.google.android.datatransport.cct.internal.j;
import com.google.android.datatransport.cct.internal.k;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.firebase.encoders.EncodingException;
import com.ironsource.b9;
import com.ironsource.ge;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.microsoft.identity.common.java.commands.SilentTokenCommand;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import ia.h;
import ja.k;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import zendesk.core.Constants;
/* compiled from: CctTransportBackend.java */
/* loaded from: classes2.dex */
public final class d implements k {

    /* renamed from: a */
    private final lc.a f16465a;

    /* renamed from: b */
    private final ConnectivityManager f16466b;

    /* renamed from: c */
    private final Context f16467c;

    /* renamed from: d */
    final URL f16468d;

    /* renamed from: e */
    private final ra.a f16469e;

    /* renamed from: f */
    private final ra.a f16470f;

    /* renamed from: g */
    private final int f16471g;

    /* compiled from: CctTransportBackend.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a */
        final URL f16472a;

        /* renamed from: b */
        final i f16473b;

        /* renamed from: c */
        final String f16474c;

        a(URL url, i iVar, String str) {
            this.f16472a = url;
            this.f16473b = iVar;
            this.f16474c = str;
        }

        a a(URL url) {
            return new a(url, this.f16473b, this.f16474c);
        }
    }

    /* compiled from: CctTransportBackend.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a */
        final int f16475a;

        /* renamed from: b */
        final URL f16476b;

        /* renamed from: c */
        final long f16477c;

        b(int i10, URL url, long j10) {
            this.f16475a = i10;
            this.f16476b = url;
            this.f16477c = j10;
        }
    }

    d(Context context, ra.a aVar, ra.a aVar2, int i10) {
        this.f16465a = i.b();
        this.f16467c = context;
        this.f16466b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f16468d = n(com.google.android.datatransport.cct.a.f16456c);
        this.f16469e = aVar2;
        this.f16470f = aVar;
        this.f16471g = i10;
    }

    public b e(a aVar) {
        la.a.f("CctTransportBackend", "Making request to: %s", aVar.f16472a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f16472a.openConnection();
        httpURLConnection.setConnectTimeout(SilentTokenCommand.ACQUIRE_TOKEN_SILENT_DEFAULT_TIMEOUT_MILLISECONDS);
        httpURLConnection.setReadTimeout(this.f16471g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty(Constants.USER_AGENT_HEADER_KEY, String.format("datatransport/%s android/", "3.1.8"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f16474c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                this.f16465a.a(aVar.f16473b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                la.a.f("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                la.a.b("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                la.a.b("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream m10 = m(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        b bVar = new b(responseCode, null, ha.b.b(new BufferedReader(new InputStreamReader(m10))).c());
                        if (m10 != null) {
                            m10.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return bVar;
                    } catch (Throwable th2) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
                return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
            } catch (Throwable th4) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                }
                throw th4;
            }
        } catch (EncodingException e10) {
            e = e10;
            la.a.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        } catch (ConnectException e11) {
            e = e11;
            la.a.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (UnknownHostException e12) {
            e = e12;
            la.a.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (IOException e13) {
            e = e13;
            la.a.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        }
    }

    private static int f(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE.getValue();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return NetworkConnectionInfo.MobileSubtype.COMBINED.getValue();
        }
        if (NetworkConnectionInfo.MobileSubtype.forNumber(subtype) == null) {
            return 0;
        }
        return subtype;
    }

    private static int g(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return NetworkConnectionInfo.NetworkType.NONE.getValue();
        }
        return networkInfo.getType();
    }

    private static int h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e10) {
            la.a.d("CctTransportBackend", "Unable to find version code for package", e10);
            return -1;
        }
    }

    private i i(ja.e eVar) {
        j.a j10;
        HashMap hashMap = new HashMap();
        for (ia.i iVar : eVar.b()) {
            String j11 = iVar.j();
            if (!hashMap.containsKey(j11)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(iVar);
                hashMap.put(j11, arrayList);
            } else {
                ((List) hashMap.get(j11)).add(iVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            ia.i iVar2 = (ia.i) ((List) entry.getValue()).get(0);
            k.a b10 = com.google.android.datatransport.cct.internal.k.a().f(QosTier.DEFAULT).g(this.f16470f.a()).h(this.f16469e.a()).b(ClientInfo.a().c(ClientInfo.ClientType.ANDROID_FIREBASE).b(com.google.android.datatransport.cct.internal.a.a().m(Integer.valueOf(iVar2.g("sdk-version"))).j(iVar2.b(ge.B)).f(iVar2.b("hardware")).d(iVar2.b(b9.h.G)).l(iVar2.b("product")).k(iVar2.b("os-uild")).h(iVar2.b("manufacturer")).e(iVar2.b("fingerprint")).c(iVar2.b(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY)).g(iVar2.b(IDToken.LOCALE)).i(iVar2.b("mcc_mnc")).b(iVar2.b("application_build")).a()).a());
            try {
                b10.i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                b10.j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (ia.i iVar3 : (List) entry.getValue()) {
                h e10 = iVar3.e();
                ga.b b11 = e10.b();
                if (b11.equals(ga.b.b("proto"))) {
                    j10 = j.j(e10.a());
                } else if (b11.equals(ga.b.b("json"))) {
                    j10 = j.i(new String(e10.a(), Charset.forName("UTF-8")));
                } else {
                    la.a.g("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", b11);
                }
                j10.c(iVar3.f()).d(iVar3.k()).h(iVar3.h("tz-offset")).e(NetworkConnectionInfo.a().c(NetworkConnectionInfo.NetworkType.forNumber(iVar3.g("net-type"))).b(NetworkConnectionInfo.MobileSubtype.forNumber(iVar3.g("mobile-subtype"))).a());
                if (iVar3.d() != null) {
                    j10.b(iVar3.d());
                }
                arrayList3.add(j10.a());
            }
            b10.c(arrayList3);
            arrayList2.add(b10.a());
        }
        return i.a(arrayList2);
    }

    private static TelephonyManager j(Context context) {
        return (TelephonyManager) context.getSystemService(BoxUser.FIELD_PHONE);
    }

    static long k() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    public static /* synthetic */ a l(a aVar, b bVar) {
        URL url = bVar.f16476b;
        if (url != null) {
            la.a.b("CctTransportBackend", "Following redirect to: %s", url);
            return aVar.a(bVar.f16476b);
        }
        return null;
    }

    private static InputStream m(InputStream inputStream, String str) {
        if ("gzip".equals(str)) {
            return new GZIPInputStream(inputStream);
        }
        return inputStream;
    }

    private static URL n(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException("Invalid url: " + str, e10);
        }
    }

    @Override // ja.k
    public ia.i a(ia.i iVar) {
        NetworkInfo activeNetworkInfo = this.f16466b.getActiveNetworkInfo();
        return iVar.l().a("sdk-version", Build.VERSION.SDK_INT).c(ge.B, Build.MODEL).c("hardware", Build.HARDWARE).c(b9.h.G, Build.DEVICE).c("product", Build.PRODUCT).c("os-uild", Build.ID).c("manufacturer", Build.MANUFACTURER).c("fingerprint", Build.FINGERPRINT).b("tz-offset", k()).a("net-type", g(activeNetworkInfo)).a("mobile-subtype", f(activeNetworkInfo)).c(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, Locale.getDefault().getCountry()).c(IDToken.LOCALE, Locale.getDefault().getLanguage()).c("mcc_mnc", j(this.f16467c).getSimOperator()).c("application_build", Integer.toString(h(this.f16467c))).d();
    }

    @Override // ja.k
    public BackendResponse b(ja.e eVar) {
        i i10 = i(eVar);
        URL url = this.f16468d;
        String str = null;
        if (eVar.c() != null) {
            try {
                com.google.android.datatransport.cct.a c10 = com.google.android.datatransport.cct.a.c(eVar.c());
                if (c10.d() != null) {
                    str = c10.d();
                }
                if (c10.e() != null) {
                    url = n(c10.e());
                }
            } catch (IllegalArgumentException unused) {
                return BackendResponse.a();
            }
        }
        try {
            b bVar = (b) ma.b.a(5, new a(url, i10, str), new com.google.android.datatransport.cct.b(this), new c());
            int i11 = bVar.f16475a;
            if (i11 == 200) {
                return BackendResponse.e(bVar.f16477c);
            }
            if (i11 < 500 && i11 != 404) {
                if (i11 == 400) {
                    return BackendResponse.d();
                }
                return BackendResponse.a();
            }
            return BackendResponse.f();
        } catch (IOException e10) {
            la.a.d("CctTransportBackend", "Could not make request to the backend", e10);
            return BackendResponse.f();
        }
    }

    public d(Context context, ra.a aVar, ra.a aVar2) {
        this(context, aVar, aVar2, 130000);
    }
}
