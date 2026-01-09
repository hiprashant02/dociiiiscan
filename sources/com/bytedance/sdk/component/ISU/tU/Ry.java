package com.bytedance.sdk.component.ISU.tU;

import android.text.TextUtils;
import com.bytedance.sdk.component.tU.Ry.jOT;
import com.bytedance.sdk.component.tU.Ry.yN;
import com.inmobi.unification.sdk.InitializationStatus;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import com.microsoft.identity.common.java.net.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.util.Map;
/* loaded from: classes.dex */
public class Ry extends zJ {
    private volatile boolean BOt;
    public File Ry;
    public File tU;

    public Ry(jOT jot) {
        super(jot);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ISU(Map<String, String> map) {
        return TextUtils.equals(map.get("Content-Encoding"), "gzip");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long KN(Map<String, String> map) {
        String str;
        if (map.containsKey("content-length")) {
            str = map.get("content-length");
        } else if (map.containsKey(HttpConstants.HeaderField.CONTENT_LENGTH)) {
            str = map.get(HttpConstants.HeaderField.CONTENT_LENGTH);
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str) || str == null) {
            return 0L;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void LbE() {
        try {
            this.Ry.delete();
        } catch (Throwable unused) {
        }
        try {
            this.tU.delete();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean QlQ(Map<String, String> map) {
        if (TextUtils.equals(map.get("Accept-Ranges"), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get("Content-Range");
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        if (str != null && str.startsWith("bytes")) {
            return true;
        }
        return false;
    }

    public void Ry(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.Ry = new File(str, str2);
        this.tU = new File(str, str2 + ".temp");
    }

    @Override // com.bytedance.sdk.component.ISU.tU.zJ
    public void tU() {
        this.BOt = true;
        super.tU();
    }

    public void Ry(final com.bytedance.sdk.component.ISU.Ry.Ry ry) {
        File file = this.Ry;
        if (file == null || this.tU == null) {
            if (ry != null) {
                ry.Ry(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.Ry.length() != 0 && ry != null) {
            long currentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.ISU.tU tUVar = new com.bytedance.sdk.component.ISU.tU(true, 200, InitializationStatus.SUCCESS, null, null, currentTimeMillis, currentTimeMillis);
            tUVar.Ry(this.Ry);
            ry.Ry(this, tUVar);
            return;
        }
        long length = this.tU.length();
        final long j10 = length >= 0 ? length : 0L;
        yN.Ry ry2 = new yN.Ry();
        ry2.Ry((Object) zJ());
        tU("Range", "bytes=" + j10 + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR);
        if (TextUtils.isEmpty(this.jC)) {
            ry.Ry(this, new IOException("Url is Empty"));
            return;
        }
        try {
            ry2.tU(this.jC);
            if (!TextUtils.isEmpty(this.QlQ)) {
                ry2.Ry(this.QlQ);
            }
            int i10 = this.KN;
            if (i10 > 0) {
                ry2.Ry(i10);
            }
            Ry(ry2);
            com.bytedance.sdk.component.tU.Ry.tU Ry = this.zJ.Ry(ry2.Ry().tU());
            if (Ry == null) {
                ry.Ry(this, new IOException("new call error"));
            } else {
                Ry.Ry(new com.bytedance.sdk.component.tU.Ry.zJ() { // from class: com.bytedance.sdk.component.ISU.tU.Ry.1
                    @Override // com.bytedance.sdk.component.tU.Ry.zJ
                    public void Ry(com.bytedance.sdk.component.tU.Ry.tU tUVar2, IOException iOException) {
                        com.bytedance.sdk.component.ISU.Ry.Ry ry3 = ry;
                        if (ry3 != null) {
                            ry3.Ry(Ry.this, iOException);
                        }
                        Ry.this.LbE();
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:64:0x0173, code lost:
                        r10.seek(r14);
                        r10.write(r0, 0, r11);
                        r14 = r14 + r11;
                        r11 = 0;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:144:0x0196 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:56:0x0158  */
                    @Override // com.bytedance.sdk.component.tU.Ry.zJ
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void Ry(com.bytedance.sdk.component.tU.Ry.tU r20, com.bytedance.sdk.component.tU.Ry.kj r21) {
                        /*
                            Method dump skipped, instructions count: 599
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.ISU.tU.Ry.AnonymousClass1.Ry(com.bytedance.sdk.component.tU.Ry.tU, com.bytedance.sdk.component.tU.Ry.kj):void");
                    }
                });
            }
        } catch (IllegalArgumentException unused) {
            ry.Ry(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x01d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a1 A[Catch: all -> 0x0239, TryCatch #14 {all -> 0x0239, blocks: (B:67:0x0182, B:69:0x0188, B:71:0x018c, B:72:0x0192, B:73:0x0199, B:75:0x01a1, B:77:0x01b1, B:83:0x01bd, B:85:0x01c9, B:88:0x01d2, B:89:0x01d9, B:92:0x01df, B:100:0x01f7, B:102:0x01ff, B:104:0x0209, B:106:0x0213, B:114:0x0229, B:97:0x01ed), top: B:172:0x0182 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01bd A[Catch: all -> 0x0239, TryCatch #14 {all -> 0x0239, blocks: (B:67:0x0182, B:69:0x0188, B:71:0x018c, B:72:0x0192, B:73:0x0199, B:75:0x01a1, B:77:0x01b1, B:83:0x01bd, B:85:0x01c9, B:88:0x01d2, B:89:0x01d9, B:92:0x01df, B:100:0x01f7, B:102:0x01ff, B:104:0x0209, B:106:0x0213, B:114:0x0229, B:97:0x01ed), top: B:172:0x0182 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01cd A[LOOP:1: B:73:0x0199->B:87:0x01cd, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.ISU.tU Ry() {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.ISU.tU.Ry.Ry():com.bytedance.sdk.component.ISU.tU");
    }
}
