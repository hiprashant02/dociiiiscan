package com.ironsource.mediationsdk.server;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.p;
import com.ironsource.o9;
import com.ironsource.ye;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* loaded from: classes4.dex */
public class HttpFunctions {
    public static final String ERROR_PREFIX = "ERROR:";

    /* renamed from: a  reason: collision with root package name */
    private static final int f25997a = 15000;

    /* renamed from: b  reason: collision with root package name */
    private static final String f25998b = "GET";

    /* renamed from: c  reason: collision with root package name */
    private static final String f25999c = "POST";

    /* renamed from: d  reason: collision with root package name */
    private static final String f26000d = "UTF-8";

    /* renamed from: e  reason: collision with root package name */
    private static final String f26001e = "Bad Request - 400";

    /* renamed from: f  reason: collision with root package name */
    private static final ExecutorService f26002f = Executors.newSingleThreadExecutor();

    /* loaded from: classes4.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26003a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f26004b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ye f26005c;

        a(String str, String str2, ye yeVar) {
            this.f26003a = str;
            this.f26004b = str2;
            this.f26005c = yeVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpURLConnection httpURLConnection;
            OutputStream outputStream;
            boolean z10;
            try {
                httpURLConnection = HttpFunctions.b(this.f26003a);
                try {
                    outputStream = httpURLConnection.getOutputStream();
                    try {
                        try {
                            HttpFunctions.b(this.f26004b, outputStream);
                            int responseCode = httpURLConnection.getResponseCode();
                            if (responseCode == 200) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!z10) {
                                IronLog.INTERNAL.error("invalid response code " + responseCode + " sending request");
                            }
                            this.f26005c.a(z10);
                        } catch (Exception e10) {
                            e = e10;
                            o9.d().a(e);
                            IronLog.INTERNAL.error("exception while sending request " + e.getMessage());
                            this.f26005c.a(false);
                            HttpFunctions.b(outputStream, httpURLConnection, null);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        HttpFunctions.b(outputStream, httpURLConnection, null);
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                    outputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    outputStream = null;
                    HttpFunctions.b(outputStream, httpURLConnection, null);
                    throw th;
                }
            } catch (Exception e12) {
                e = e12;
                httpURLConnection = null;
                outputStream = null;
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = null;
                outputStream = null;
            }
            HttpFunctions.b(outputStream, httpURLConnection, null);
        }
    }

    private static String a(BufferedReader bufferedReader) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            sb2.append(readLine);
        }
        String sb3 = sb2.toString();
        if (TextUtils.isEmpty(sb3)) {
            return null;
        }
        return sb3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HttpURLConnection b(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        return httpURLConnection;
    }

    public static String getStringFromURL(String str) {
        return getStringFromURL(str, null);
    }

    public static String sendPostRequest(String str, String str2, p.c cVar) {
        BufferedReader bufferedReader;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        Exception e10;
        BufferedReader bufferedReader2;
        Throwable th2;
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = b(str);
            try {
                httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                outputStream = httpURLConnection.getOutputStream();
            } catch (Exception e11) {
                e = e11;
                outputStream = null;
            } catch (Throwable th3) {
                th = th3;
                outputStream = null;
                httpURLConnection2 = httpURLConnection;
                bufferedReader = null;
            }
            try {
                b(str2, outputStream);
                int responseCode = httpURLConnection.getResponseCode();
                if (!(responseCode == 200)) {
                    if (responseCode == 400 && cVar != null) {
                        cVar.a(f26001e);
                    }
                    b(outputStream, httpURLConnection, null);
                    return null;
                }
                bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                try {
                    String a10 = a(bufferedReader2);
                    b(outputStream, httpURLConnection, bufferedReader2);
                    return a10;
                } catch (Exception e12) {
                    e10 = e12;
                    try {
                        o9.d().a(e10);
                        IronLog.INTERNAL.error("exception while sending request " + e10.getMessage());
                        b(outputStream, httpURLConnection, bufferedReader2);
                        return null;
                    } catch (Throwable th4) {
                        httpURLConnection2 = httpURLConnection;
                        bufferedReader = bufferedReader2;
                        th = th4;
                        th2 = th;
                        bufferedReader2 = bufferedReader;
                        httpURLConnection = httpURLConnection2;
                        b(outputStream, httpURLConnection, bufferedReader2);
                        throw th2;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    b(outputStream, httpURLConnection, bufferedReader2);
                    throw th2;
                }
            } catch (Exception e13) {
                e = e13;
                e10 = e;
                bufferedReader2 = null;
                o9.d().a(e10);
                IronLog.INTERNAL.error("exception while sending request " + e10.getMessage());
                b(outputStream, httpURLConnection, bufferedReader2);
                return null;
            } catch (Throwable th6) {
                th = th6;
                httpURLConnection2 = httpURLConnection;
                bufferedReader = null;
                th2 = th;
                bufferedReader2 = bufferedReader;
                httpURLConnection = httpURLConnection2;
                b(outputStream, httpURLConnection, bufferedReader2);
                throw th2;
            }
        } catch (Exception e14) {
            e = e14;
            httpURLConnection = null;
            outputStream = null;
        } catch (Throwable th7) {
            th = th7;
            bufferedReader = null;
            outputStream = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(OutputStream outputStream, HttpURLConnection httpURLConnection, BufferedReader bufferedReader) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e10) {
                o9.d().a(e10);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("exception while closing output stream " + e10.getMessage());
            }
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (IOException e11) {
                o9.d().a(e11);
                IronLog ironLog2 = IronLog.INTERNAL;
                ironLog2.error("exception while closing reader " + e11.getMessage());
            }
        }
    }

    public static String getStringFromURL(String str, p.c cVar) {
        HttpURLConnection httpURLConnection;
        BufferedReader bufferedReader;
        Exception e10;
        BufferedReader bufferedReader2;
        Throwable th2;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setDoInput(true);
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() == 400) {
                    if (cVar != null) {
                        cVar.a(f26001e);
                    }
                    b(null, httpURLConnection, null);
                    return null;
                }
                bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                try {
                    String a10 = a(bufferedReader2);
                    b(null, httpURLConnection, bufferedReader2);
                    return a10;
                } catch (Exception e11) {
                    e10 = e11;
                    try {
                        o9.d().a(e10);
                        b(null, httpURLConnection, bufferedReader2);
                        return null;
                    } catch (Throwable th3) {
                        bufferedReader = bufferedReader2;
                        th = th3;
                        BufferedReader bufferedReader3 = bufferedReader;
                        th2 = th;
                        bufferedReader2 = bufferedReader3;
                        b(null, httpURLConnection, bufferedReader2);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    b(null, httpURLConnection, bufferedReader2);
                    throw th2;
                }
            } catch (Exception e12) {
                e = e12;
                e10 = e;
                bufferedReader2 = null;
                o9.d().a(e10);
                b(null, httpURLConnection, bufferedReader2);
                return null;
            } catch (Throwable th5) {
                th = th5;
                bufferedReader = null;
                BufferedReader bufferedReader32 = bufferedReader;
                th2 = th;
                bufferedReader2 = bufferedReader32;
                b(null, httpURLConnection, bufferedReader2);
                throw th2;
            }
        } catch (Exception e13) {
            e = e13;
            httpURLConnection = null;
        } catch (Throwable th6) {
            th = th6;
            httpURLConnection = null;
            bufferedReader = null;
        }
    }

    public static void sendPostRequest(String str, String str2, ye yeVar) {
        f26002f.submit(new a(str, str2, yeVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, OutputStream outputStream) {
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
        bufferedWriter.write(str);
        bufferedWriter.flush();
        bufferedWriter.close();
    }
}
