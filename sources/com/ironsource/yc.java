package com.ironsource;

import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.concurrent.Callable;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class yc implements Callable<eb> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f28512d = "FileWorkerThread";

    /* renamed from: e  reason: collision with root package name */
    private static final String f28513e = "X-Android-Protocols";

    /* renamed from: f  reason: collision with root package name */
    private static final String f28514f = "http/1.1,h2";

    /* renamed from: a  reason: collision with root package name */
    private final db f28515a;

    /* renamed from: b  reason: collision with root package name */
    private final String f28516b;

    /* renamed from: c  reason: collision with root package name */
    private long f28517c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public yc(db dbVar, String str, long j10) {
        this.f28515a = dbVar;
        this.f28516b = str;
        this.f28517c = j10;
    }

    int a(byte[] bArr, String str) {
        return IronSourceStorageUtils.saveFile(bArr, str);
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a */
    public eb call() {
        int i10;
        if (this.f28517c == 0) {
            this.f28517c = 1L;
        }
        eb ebVar = null;
        for (int i11 = 0; i11 < this.f28517c; i11++) {
            ebVar = a(this.f28515a.e(), i11, this.f28515a.a(), this.f28515a.c(), this.f28515a.f());
            int b10 = ebVar.b();
            if (b10 != 1008 && b10 != 1009) {
                break;
            }
        }
        if (ebVar != null && ebVar.a() != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f28516b);
            String str = File.separator;
            sb2.append(str);
            sb2.append(this.f28515a.b().getName());
            String sb3 = sb2.toString();
            String str2 = this.f28515a.d() + str + d9.E + this.f28515a.b().getName();
            try {
                if (a(ebVar.a(), str2) == 0) {
                    ebVar.a(1006);
                } else if (!a(str2, sb3)) {
                    ebVar.a(d9.f23950j);
                }
            } catch (FileNotFoundException e10) {
                o9.d().a(e10);
                i10 = 1018;
                ebVar.a(i10);
            } catch (Error e11) {
                o9.d().a(e11);
                if (!TextUtils.isEmpty(e11.getMessage())) {
                    Logger.i(f28512d, e11.getMessage());
                }
                i10 = 1019;
                ebVar.a(i10);
            } catch (Exception e12) {
                o9.d().a(e12);
                if (!TextUtils.isEmpty(e12.getMessage())) {
                    Logger.i(f28512d, e12.getMessage());
                }
                ebVar.a(1009);
            }
        }
        return ebVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c5, code lost:
        if (r4 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0104, code lost:
        if (r4 != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0106, code lost:
        r4.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x011a, code lost:
        if (r4 != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x012d, code lost:
        if (r4 != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0140, code lost:
        if (r4 != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0153, code lost:
        if (r4 != null) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087 A[Catch: all -> 0x008e, TRY_ENTER, TryCatch #9 {all -> 0x008e, blocks: (B:23:0x0087, B:24:0x008a, B:48:0x00c2), top: B:112:0x0018 }] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.net.HttpURLConnection, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    com.ironsource.eb a(java.lang.String r7, int r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.yc.a(java.lang.String, int, int, int, boolean):com.ironsource.eb");
    }

    boolean a(String str, String str2) {
        return IronSourceStorageUtils.renameFile(str, str2);
    }

    byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
        while (true) {
            int read = inputStream.read(bArr, 0, UserMetadata.MAX_INTERNAL_KEY_SIZE);
            if (read == -1) {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }
}
