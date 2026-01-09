package com.ironsource.mediationsdk;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.m5;
import com.ironsource.mb;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.ms;
import com.ironsource.o5;
import com.ironsource.o9;
import com.ironsource.s4;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final String f25655a = "1";

    /* renamed from: b  reason: collision with root package name */
    private final String f25656b = "102";

    /* renamed from: c  reason: collision with root package name */
    private final String f25657c = "102";

    /* renamed from: d  reason: collision with root package name */
    private final String f25658d = "GenericNotifications";

    /* renamed from: e  reason: collision with root package name */
    private f f25659e;

    /* renamed from: f  reason: collision with root package name */
    private IronSource.AD_UNIT f25660f;

    /* renamed from: g  reason: collision with root package name */
    private o5 f25661g;

    /* renamed from: h  reason: collision with root package name */
    private s4 f25662h;

    /* renamed from: i  reason: collision with root package name */
    private ISBannerSize f25663i;

    /* loaded from: classes4.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        protected s4 f25664a;

        /* renamed from: b  reason: collision with root package name */
        protected d.a f25665b;

        /* renamed from: c  reason: collision with root package name */
        protected int f25666c;

        /* renamed from: d  reason: collision with root package name */
        protected String f25667d;

        /* renamed from: e  reason: collision with root package name */
        protected long f25668e;

        /* renamed from: f  reason: collision with root package name */
        protected int f25669f;

        /* renamed from: h  reason: collision with root package name */
        private int f25671h;

        /* renamed from: k  reason: collision with root package name */
        private final URL f25674k;

        /* renamed from: l  reason: collision with root package name */
        private final JSONObject f25675l;

        /* renamed from: m  reason: collision with root package name */
        private final boolean f25676m;

        /* renamed from: n  reason: collision with root package name */
        private final int f25677n;

        /* renamed from: o  reason: collision with root package name */
        private final long f25678o;

        /* renamed from: p  reason: collision with root package name */
        private final boolean f25679p;

        /* renamed from: q  reason: collision with root package name */
        private final boolean f25680q;

        /* renamed from: g  reason: collision with root package name */
        protected String f25670g = "other";

        /* renamed from: i  reason: collision with root package name */
        protected String f25672i = "";

        /* renamed from: j  reason: collision with root package name */
        protected int f25673j = 0;

        public a(s4 s4Var, URL url, JSONObject jSONObject, boolean z10, int i10, long j10, boolean z11, boolean z12, int i11) {
            this.f25664a = s4Var;
            this.f25674k = url;
            this.f25675l = jSONObject;
            this.f25676m = z10;
            this.f25677n = i10;
            this.f25678o = j10;
            this.f25679p = z11;
            this.f25680q = z12;
            this.f25671h = i11;
        }

        private String a() {
            return this.f25671h == 2 ? mb.b().d() : mb.b().c();
        }

        private JSONObject b(String str, String str2) {
            IronLog.INTERNAL.verbose("decrypting and decompressing auction response");
            String decryptAndDecompress = IronSourceAES.decryptAndDecompress(str, str2);
            if (decryptAndDecompress != null) {
                return new JSONObject(decryptAndDecompress);
            }
            throw new JSONException("decompression error");
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean b10 = b();
            s4 s4Var = this.f25664a;
            if (s4Var == null) {
                return;
            }
            a(b10, s4Var, new Date().getTime() - this.f25668e);
        }

        private String a(HttpURLConnection httpURLConnection) {
            InputStreamReader inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    bufferedReader.close();
                    inputStreamReader.close();
                    return sb2.toString();
                }
                sb2.append(readLine);
            }
        }

        protected boolean b() {
            long time;
            int responseCode;
            String str;
            this.f25668e = new Date().getTime();
            try {
                this.f25671h = this.f25673j == 1015 ? 1 : this.f25671h;
                this.f25669f = 0;
                HttpURLConnection httpURLConnection = null;
                while (true) {
                    int i10 = this.f25669f;
                    int i11 = this.f25677n;
                    if (i10 >= i11) {
                        this.f25669f = i11 - 1;
                        this.f25670g = "trials_fail";
                        return false;
                    }
                    try {
                        time = new Date().getTime();
                        String str2 = "Auction Handler: auction trial " + (this.f25669f + 1) + " out of " + this.f25677n + " max trials";
                        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, str2, 0);
                        IronSourceUtils.sendAutomationLog(str2);
                        httpURLConnection = a(this.f25674k, this.f25678o);
                        a(httpURLConnection, this.f25675l, this.f25679p);
                        responseCode = httpURLConnection.getResponseCode();
                    } catch (SocketTimeoutException e10) {
                        o9.d().a(e10);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f25666c = 1006;
                        this.f25667d = "Connection timed out";
                        IronLog.INTERNAL.error("Auction socket timeout exception " + e10.getMessage());
                    } catch (Throwable th2) {
                        o9.d().a(th2);
                        IronLog.INTERNAL.error("getting exception " + th2);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f25666c = 1000;
                        this.f25667d = th2.getMessage();
                        this.f25670g = "other";
                        return false;
                    }
                    if (responseCode == 200 || responseCode == 204) {
                        try {
                            a(a(httpURLConnection), this.f25676m, this.f25680q);
                            httpURLConnection.disconnect();
                            return true;
                        } catch (JSONException e11) {
                            o9.d().a(e11);
                            if (e11.getMessage() != null && e11.getMessage().equalsIgnoreCase("decryption error")) {
                                this.f25666c = 1003;
                                str = "Auction decryption error";
                            } else if (e11.getMessage() == null || !e11.getMessage().equalsIgnoreCase("decompression error")) {
                                this.f25666c = 1002;
                                str = "Auction parsing error";
                            } else {
                                this.f25666c = 1008;
                                str = "Auction decompression error";
                            }
                            this.f25667d = str;
                            this.f25670g = "parsing";
                            IronLog.INTERNAL.error("Auction handle response exception " + e11.getMessage());
                            httpURLConnection.disconnect();
                            return false;
                        }
                    }
                    this.f25666c = 1001;
                    String str3 = "Auction response code not valid, error code response from server - " + responseCode;
                    this.f25667d = str3;
                    IronLog.INTERNAL.error(str3);
                    httpURLConnection.disconnect();
                    if (this.f25669f < this.f25677n - 1) {
                        a(this.f25678o, time);
                    }
                    this.f25669f++;
                }
            } catch (Exception e12) {
                o9.d().a(e12);
                this.f25666c = 1007;
                this.f25667d = e12.getMessage();
                this.f25669f = 0;
                this.f25670g = "other";
                IronLog.INTERNAL.error("Auction request exception " + e12.getMessage());
                return false;
            }
        }

        private HttpURLConnection a(URL url, long j10) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            httpURLConnection.setReadTimeout((int) j10);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            return httpURLConnection;
        }

        private JSONObject a(String str, String str2) {
            String decode = IronSourceAES.decode(str, str2);
            if (TextUtils.isEmpty(decode)) {
                throw new JSONException("decryption error");
            }
            return new JSONObject(decode);
        }

        protected JSONObject a(JSONObject jSONObject, boolean z10) {
            String a10 = a();
            String string = jSONObject.getString(this.f25671h == 2 ? "ct" : ms.f26185n);
            return z10 ? b(a10, string) : a(a10, string);
        }

        private void a(long j10, long j11) {
            long time = j10 - (new Date().getTime() - j11);
            if (time > 0) {
                SystemClock.sleep(time);
            }
        }

        protected void a(String str, boolean z10, boolean z11) {
            if (TextUtils.isEmpty(str)) {
                throw new JSONException("empty response");
            }
            JSONObject jSONObject = new JSONObject(str);
            if (z10) {
                jSONObject = a(jSONObject, z11);
            }
            d.a a10 = d.b().a(jSONObject);
            this.f25665b = a10;
            this.f25666c = a10.c();
            this.f25667d = this.f25665b.d();
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x007c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void a(java.net.HttpURLConnection r9, org.json.JSONObject r10, boolean r11) {
            /*
                r8 = this;
                java.io.OutputStream r9 = r9.getOutputStream()
                java.io.OutputStreamWriter r0 = new java.io.OutputStreamWriter
                java.lang.String r1 = "UTF-8"
                r0.<init>(r9, r1)
                java.io.BufferedWriter r1 = new java.io.BufferedWriter
                r1.<init>(r0)
                int r2 = r8.f25671h
                r3 = 1
                r4 = 2
                if (r2 != r4) goto L4d
                com.ironsource.mb r2 = com.ironsource.mb.b()     // Catch: org.json.JSONException -> L1f
                java.lang.String r2 = r2.a()     // Catch: org.json.JSONException -> L1f
                goto L4f
            L1f:
                r2 = move-exception
                com.ironsource.o9 r5 = com.ironsource.o9.d()
                r5.a(r2)
                java.lang.String r5 = r2.getLocalizedMessage()
                r8.f25672i = r5
                r5 = 1015(0x3f7, float:1.422E-42)
                r8.f25673j = r5
                r8.f25671h = r3
                com.ironsource.mediationsdk.logger.IronLog r5 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                java.lang.String r7 = "get encrypted session key exception "
                r6.append(r7)
                java.lang.String r2 = r2.getMessage()
                r6.append(r2)
                java.lang.String r2 = r6.toString()
                r5.error(r2)
            L4d:
                java.lang.String r2 = ""
            L4f:
                java.lang.String r10 = r10.toString()
                java.lang.String r5 = r8.a()
                if (r11 == 0) goto L65
                com.ironsource.mediationsdk.logger.IronLog r11 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
                java.lang.String r6 = "compressing and encrypting auction request"
                r11.verbose(r6)
                java.lang.String r10 = com.ironsource.mediationsdk.utils.IronSourceAES.compressAndEncrypt(r5, r10)
                goto L69
            L65:
                java.lang.String r10 = com.ironsource.mediationsdk.utils.IronSourceAES.encode(r5, r10)
            L69:
                int r11 = r8.f25671h
                r5 = 0
                if (r11 != r4) goto L7c
                java.lang.Object[] r11 = new java.lang.Object[r4]
                r11[r5] = r2
                r11[r3] = r10
                java.lang.String r10 = "{\"sk\" : \"%1$s\", \"ct\" : \"%2$s\"}"
                java.lang.String r10 = java.lang.String.format(r10, r11)
                goto L87
            L7c:
                java.lang.Object[] r11 = new java.lang.Object[r3]
                r11[r5] = r10
                java.lang.String r10 = "{\"request\" : \"%1$s\"}"
                java.lang.String r10 = java.lang.String.format(r10, r11)
            L87:
                r1.write(r10)
                r1.flush()
                r1.close()
                r0.close()
                r9.close()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.e.a.a(java.net.HttpURLConnection, org.json.JSONObject, boolean):void");
        }

        protected void a(boolean z10, s4 s4Var, long j10) {
            if (z10) {
                s4Var.a(this.f25665b.h(), this.f25665b.a(), this.f25665b.e(), this.f25665b.f(), this.f25665b.b(), this.f25669f + 1, j10, this.f25673j, this.f25672i);
            } else {
                s4Var.a(this.f25666c, this.f25667d, this.f25669f + 1, this.f25670g, j10);
            }
        }
    }

    @Deprecated
    public e(IronSource.AD_UNIT ad_unit, o5 o5Var, s4 s4Var) {
        this.f25660f = ad_unit;
        this.f25661g = o5Var;
        this.f25662h = s4Var;
    }

    private JSONObject a(Map<String, Object> map, List<String> list, h hVar, int i10, boolean z10, IronSourceSegment ironSourceSegment) {
        i iVar = new i(this.f25660f);
        iVar.a(map);
        iVar.a(list);
        iVar.a(hVar);
        iVar.a(i10);
        iVar.a(this.f25663i);
        iVar.a(ironSourceSegment);
        iVar.b(z10);
        return d.b().a(iVar);
    }

    public e(f fVar) {
        this.f25659e = fVar;
    }

    public void a(Context context, i iVar, s4 s4Var) {
        try {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f25659e.a(context, iVar, s4Var));
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("execute auction exception " + e10.getMessage());
            if (s4Var != null) {
                s4Var.a(1000, e10.getMessage(), 0, "other", 0L);
            }
        }
    }

    @Deprecated
    public void a(Context context, Map<String, Object> map, List<String> list, h hVar, int i10, IronSourceSegment ironSourceSegment) {
        try {
            boolean isEncryptedResponse = IronSourceUtils.isEncryptedResponse();
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(this.f25662h, new URL(this.f25661g.a(false)), a(map, list, hVar, i10, isEncryptedResponse, ironSourceSegment), isEncryptedResponse, this.f25661g.g(), this.f25661g.m(), this.f25661g.n(), this.f25661g.o(), this.f25661g.d()));
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("execute auction exception " + e10.getMessage());
            this.f25662h.a(1000, e10.getMessage(), 0, "other", 0L);
        }
    }

    @Deprecated
    public void a(Context context, Map<String, Object> map, List<String> list, h hVar, int i10, IronSourceSegment ironSourceSegment, ISBannerSize iSBannerSize) {
        this.f25663i = iSBannerSize;
        a(context, map, list, hVar, i10, ironSourceSegment);
    }

    public void a(m5 m5Var, int i10, m5 m5Var2) {
        for (String str : m5Var.h()) {
            d.b().a("reportLoadSuccess", m5Var.c(), d.b().a(str, i10, m5Var, "", "", ""));
        }
        if (m5Var2 != null) {
            for (String str2 : m5Var2.h()) {
                d.b().a("reportLoadSuccess", "GenericNotifications", d.b().a(str2, i10, m5Var, "", "102", ""));
            }
        }
    }

    public void a(m5 m5Var, int i10, m5 m5Var2, String str) {
        for (String str2 : m5Var.b()) {
            d.b().a("reportImpression", m5Var.c(), d.b().a(str2, i10, m5Var, "", "", str));
        }
        if (m5Var2 != null) {
            for (String str3 : m5Var2.b()) {
                d.b().a("reportImpression", "GenericNotifications", d.b().a(str3, i10, m5Var, "", "102", str));
            }
        }
    }

    public void a(ArrayList<String> arrayList, ConcurrentHashMap<String, m5> concurrentHashMap, int i10, m5 m5Var, m5 m5Var2) {
        int j10 = m5Var2.j();
        Iterator<String> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            if (!next.equals(m5Var2.c())) {
                m5 m5Var3 = concurrentHashMap.get(next);
                int j11 = m5Var3.j();
                String i11 = m5Var3.i();
                String str = j11 < j10 ? "1" : "102";
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("instance=" + m5Var3.c() + ", instancePriceOrder= " + j11 + ", loseReasonCode=" + str + ", winnerInstance=" + m5Var2.c() + ", winnerInstancePriceOrder=" + j10);
                for (String str2 : m5Var3.g()) {
                    d.b().a("reportAuctionLose", m5Var3.c(), d.b().a(str2, i10, m5Var2, i11, str, ""));
                }
            }
        }
        if (m5Var != null) {
            for (String str3 : m5Var.g()) {
                d.b().a("reportAuctionLose", "GenericNotifications", d.b().a(str3, i10, m5Var2, "", "102", ""));
            }
        }
    }

    public void a(CopyOnWriteArrayList<y> copyOnWriteArrayList, ConcurrentHashMap<String, m5> concurrentHashMap, int i10, m5 m5Var, m5 m5Var2) {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<y> it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().c());
        }
        a(arrayList, concurrentHashMap, i10, m5Var, m5Var2);
    }

    public boolean a() {
        return this.f25659e.a();
    }
}
