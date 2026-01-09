package com.bytedance.sdk.component.pglcrypt;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.ironsource.cc;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPInputStream;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class PglCryptUtils {
    public static final int BASE64_FAILED = 504;
    public static final int COMPRESS_FAILED = 503;
    public static final int CRYPT_OK = 0;
    public static final int CYPHER_VERSION = 4;
    public static final int DECRYPT_FAILED = 506;
    public static final int ENCRYPT_FAILED = 505;
    public static final int INPUT_INVALID = 502;
    public static final String KEY_CYPHER = "cypher";
    public static final String KEY_MESSAGE = "message";
    public static final int LOAD_SO_FAILED = 501;
    private static volatile PglCryptUtils Ry = null;
    private static volatile boolean tU = true;

    private PglCryptUtils() {
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0065 A[Catch: Exception -> 0x0061, TRY_LEAVE, TryCatch #7 {Exception -> 0x0061, blocks: (B:35:0x005d, B:39:0x0065), top: B:48:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static byte[] Ry(java.lang.String r5) {
        /*
            java.lang.String r0 = "ARMOR"
            r1 = 0
            if (r5 == 0) goto L74
            int r2 = r5.length()
            if (r2 != 0) goto Ld
            goto L74
        Ld:
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            r2.<init>()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            java.util.zip.GZIPOutputStream r3 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.lang.String r4 = "utf-8"
            byte[] r5 = r5.getBytes(r4)     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L59
            r3.write(r5)     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L59
            r3.close()     // Catch: java.lang.Exception -> L45
            byte[] r1 = r2.toByteArray()     // Catch: java.lang.Exception -> L45
            r2.close()     // Catch: java.lang.Exception -> L45
            goto L58
        L2b:
            r5 = move-exception
            goto L38
        L2d:
            r5 = move-exception
            goto L5b
        L2f:
            r5 = move-exception
            r3 = r1
            goto L38
        L32:
            r5 = move-exception
            r2 = r1
            goto L5b
        L35:
            r5 = move-exception
            r2 = r1
            r3 = r2
        L38:
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L59
            android.util.Log.e(r0, r5)     // Catch: java.lang.Throwable -> L59
            if (r3 == 0) goto L47
            r3.close()     // Catch: java.lang.Exception -> L45
            goto L47
        L45:
            r5 = move-exception
            goto L51
        L47:
            if (r2 == 0) goto L58
            byte[] r1 = r2.toByteArray()     // Catch: java.lang.Exception -> L45
            r2.close()     // Catch: java.lang.Exception -> L45
            goto L58
        L51:
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r0, r5)
        L58:
            return r1
        L59:
            r5 = move-exception
            r1 = r3
        L5b:
            if (r1 == 0) goto L63
            r1.close()     // Catch: java.lang.Exception -> L61
            goto L63
        L61:
            r1 = move-exception
            goto L6c
        L63:
            if (r2 == 0) goto L73
            r2.toByteArray()     // Catch: java.lang.Exception -> L61
            r2.close()     // Catch: java.lang.Exception -> L61
            goto L73
        L6c:
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r0, r1)
        L73:
            throw r5
        L74:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.pglcrypt.PglCryptUtils.Ry(java.lang.String):byte[]");
    }

    public static native byte[] bc(int i10, byte[] bArr);

    public static PglCryptUtils getInstance() {
        if (Ry == null) {
            synchronized (PglCryptUtils.class) {
                if (Ry == null) {
                    System.loadLibrary("pglarmor");
                    Ry = new PglCryptUtils();
                }
            }
        }
        return Ry;
    }

    public Pair<Integer, String> cypher4Decrypt(String str) {
        byte[] bArr;
        if (!tU) {
            return new Pair<>(501, null);
        }
        if (str != null && str.length() != 0) {
            byte[] decode = Base64.decode(str, 0);
            if (decode != null && decode.length != 0) {
                try {
                    bArr = bc(1011, decode);
                } catch (Throwable th2) {
                    Log.e("ARMOR", th2.toString());
                    bArr = null;
                }
                if (bArr != null && bArr.length != 0) {
                    String Ry2 = Ry(bArr);
                    if (TextUtils.isEmpty(Ry2)) {
                        return new Pair<>(503, null);
                    }
                    return new Pair<>(0, Ry2);
                }
                return new Pair<>(506, null);
            }
            return new Pair<>(Integer.valueOf((int) BASE64_FAILED), null);
        }
        return new Pair<>(502, null);
    }

    public Pair<Integer, JSONObject> cypher4Encrypt(JSONObject jSONObject) {
        byte[] bArr;
        if (tU) {
            if (jSONObject == null) {
                return new Pair<>(502, null);
            }
            byte[] Ry2 = Ry(jSONObject.toString());
            if (Ry2 != null && Ry2.length != 0) {
                try {
                    bArr = bc(1010, Ry2);
                } catch (Throwable th2) {
                    Log.e("ARMOR", th2.toString());
                    bArr = null;
                }
                if (bArr != null && bArr.length != 0) {
                    String encodeToString = Base64.encodeToString(bArr, 0);
                    JSONObject jSONObject2 = new JSONObject();
                    if (TextUtils.isEmpty(encodeToString)) {
                        return new Pair<>(Integer.valueOf((int) BASE64_FAILED), null);
                    }
                    jSONObject2.put("message", encodeToString);
                    jSONObject2.put("cypher", 4);
                    return new Pair<>(0, jSONObject2);
                }
                return new Pair<>(505, null);
            }
            return new Pair<>(503, null);
        }
        return new Pair<>(501, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r8v0, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r8v9 */
    private static String Ry(byte[] bArr) {
        GZIPInputStream gZIPInputStream;
        Throwable th2;
        Exception exc;
        String str;
        String str2 = null;
        String str3 = null;
        r1 = null;
        GZIPInputStream gZIPInputStream2 = null;
        if (bArr != 0) {
            try {
                if (bArr.length != 0) {
                    try {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                        bArr = new ByteArrayOutputStream();
                        try {
                            gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                        } catch (Exception e10) {
                            exc = e10;
                            str = null;
                            bArr = bArr;
                        }
                        try {
                            byte[] bArr2 = new byte[1024];
                            while (true) {
                                int read = gZIPInputStream.read(bArr2);
                                if (read != -1) {
                                    bArr.write(bArr2, 0, read);
                                } else {
                                    str3 = bArr.toString(cc.N);
                                    byteArrayInputStream.close();
                                    try {
                                        gZIPInputStream.close();
                                        bArr.close();
                                        return str3;
                                    } catch (Exception e11) {
                                        Log.e("ARMOR", e11.toString());
                                        return str3;
                                    }
                                }
                            }
                        } catch (Exception e12) {
                            str = str3;
                            gZIPInputStream2 = gZIPInputStream;
                            exc = e12;
                            bArr = bArr;
                            Log.e("ARMOR", exc.toString());
                            if (gZIPInputStream2 != null) {
                                try {
                                    gZIPInputStream2.close();
                                } catch (Exception e13) {
                                    bArr = e13.toString();
                                    Log.e("ARMOR", bArr);
                                    str2 = str;
                                    return str2;
                                }
                            }
                            if (bArr != 0) {
                                bArr.close();
                            }
                            str2 = str;
                            return str2;
                        } catch (Throwable th3) {
                            th2 = th3;
                            if (gZIPInputStream != null) {
                                try {
                                    gZIPInputStream.close();
                                } catch (Exception e14) {
                                    Log.e("ARMOR", e14.toString());
                                    throw th2;
                                }
                            }
                            if (bArr != 0) {
                                bArr.close();
                            }
                            throw th2;
                        }
                    } catch (Exception e15) {
                        bArr = 0;
                        exc = e15;
                        str = null;
                    } catch (Throwable th4) {
                        gZIPInputStream = null;
                        th2 = th4;
                        bArr = 0;
                    }
                }
            } catch (Throwable th5) {
                gZIPInputStream = str2;
                th2 = th5;
            }
        }
        return null;
    }

    public Pair<Integer, byte[]> cypher4Encrypt(byte[] bArr) {
        byte[] bArr2;
        if (!tU) {
            return new Pair<>(501, null);
        }
        if (bArr != null && bArr.length != 0) {
            try {
                bArr2 = bc(1010, bArr);
            } catch (Throwable th2) {
                Log.e("ARMOR", th2.toString());
                bArr2 = null;
            }
            if (bArr2 != null && bArr2.length != 0) {
                return new Pair<>(0, bArr2);
            }
            return new Pair<>(505, null);
        }
        return new Pair<>(502, null);
    }
}
