package com.cv.docscanner.ocr;

import android.app.IntentService;
import android.content.Intent;
import android.util.Log;
import com.cv.docscanner.R;
import com.cv.docscanner.views.e0;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x1;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.model.v;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import to.l;
/* loaded from: classes2.dex */
public class DownloadLanguageService extends IntentService {

    /* renamed from: a  reason: collision with root package name */
    String f12264a;

    /* renamed from: b  reason: collision with root package name */
    String f12265b;

    /* renamed from: c  reason: collision with root package name */
    boolean f12266c;

    /* loaded from: classes2.dex */
    public static class a {
    }

    public DownloadLanguageService() {
        super("DownloadLanguageService");
        this.f12266c = false;
    }

    public void a(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists() && x1.e(file)) {
                file.delete();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r7v2 */
    public boolean b(String str) {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        long j10;
        URL url = new URL("https://bitbucket.org/cvinfotech/doc-scanner-ocr/downloads/" + str);
        File file = new File(x3.i(c.d()), "tessdata");
        if (!file.exists()) {
            file.mkdirs();
        }
        String str2 = null;
        try {
            Log.e("test", "test");
            httpURLConnection = (HttpURLConnection) url.openConnection();
            try {
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() == 200) {
                    int contentLength = httpURLConnection.getContentLength();
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        String str3 = file + File.separator + str;
                        try {
                            fileOutputStream2 = new FileOutputStream(str3);
                            try {
                                byte[] bArr = new byte[4096];
                                long j11 = 0;
                                while (true) {
                                    int read = inputStream.read(bArr);
                                    if (read == -1 || this.f12266c) {
                                        break;
                                    }
                                    long j12 = j11 + read;
                                    if (contentLength > 0) {
                                        j10 = j12;
                                        to.c.d().m(new e0.j(R.string.downloading, (int) ((100 * j12) / contentLength)));
                                    } else {
                                        j10 = j12;
                                    }
                                    fileOutputStream2.write(bArr, 0, read);
                                    j11 = j10;
                                }
                                if (this.f12266c) {
                                    to.c.d().m(new e0.i(q3.e(R.string.cancel)));
                                    try {
                                        fileOutputStream2.close();
                                    } catch (Exception unused) {
                                    }
                                    try {
                                        inputStream.close();
                                    } catch (Exception unused2) {
                                    }
                                    try {
                                        httpURLConnection.disconnect();
                                    } catch (Exception unused3) {
                                    }
                                    if (this.f12266c) {
                                        a(str3);
                                    }
                                    return false;
                                }
                                v vVar = new v();
                                vVar.c(this.f12264a);
                                vVar.d(str);
                                vVar.e(str3);
                                CVDatabaseHandler.c2().q(vVar);
                                u4 H0 = w4.H0(c.d());
                                H0.o("CURRENT_OCR_LANGUAGE", this.f12265b);
                                H0.o("CURRENT_OCR_MODE", this.f12264a);
                                try {
                                    fileOutputStream2.close();
                                } catch (Exception unused4) {
                                }
                                try {
                                    inputStream.close();
                                } catch (Exception unused5) {
                                }
                                try {
                                    httpURLConnection.disconnect();
                                } catch (Exception unused6) {
                                }
                                if (this.f12266c) {
                                    a(str3);
                                    return true;
                                }
                                return true;
                            } catch (Throwable th2) {
                                th = th2;
                                str2 = str3;
                                fileOutputStream = fileOutputStream2;
                                try {
                                    a(str2);
                                    throw th;
                                } catch (Throwable th3) {
                                    if (fileOutputStream != 0) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Exception unused7) {
                                        }
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception unused8) {
                                        }
                                    }
                                    if (httpURLConnection != null) {
                                        try {
                                            httpURLConnection.disconnect();
                                        } catch (Exception unused9) {
                                        }
                                    }
                                    if (this.f12266c) {
                                        a(str2);
                                    }
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            fileOutputStream2 = null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        fileOutputStream = 0;
                    }
                } else {
                    throw new Exception("Server returned HTTP " + httpURLConnection.getResponseCode() + TokenAuthenticationScheme.SCHEME_DELIMITER + httpURLConnection.getResponseMessage());
                }
            } catch (Throwable th6) {
                th = th6;
                inputStream = null;
                fileOutputStream = inputStream;
                a(str2);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection = null;
            inputStream = null;
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
        to.c.d().r(this);
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        to.c.d().w(this);
        super.onDestroy();
    }

    @l
    public void onEvent(a aVar) {
        this.f12266c = true;
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        this.f12264a = intent.getStringExtra("childName");
        String stringExtra = intent.getStringExtra("oName");
        this.f12265b = stringExtra;
        String str = this.f12264a;
        if (str == null || stringExtra == null) {
            return;
        }
        try {
            b(str);
            to.c.d().m(new e0.g());
            to.c.d().m(new e0.i(q3.e(R.string.download_successful)));
        } catch (Throwable th2) {
            to.c.d().m(new e0.g());
            if (w4.s(th2.getMessage(), "No space left on device")) {
                to.c.d().m(new e0.i(q3.e(R.string.insufficient_space)));
            } else if (w4.s(th2.getMessage(), "Software caused connection abort")) {
                to.c.d().m(new e0.i(q3.e(R.string.network_error)));
            } else {
                to.c.d().m(new e0.i(o6.a.h(th2)));
            }
        }
    }
}
