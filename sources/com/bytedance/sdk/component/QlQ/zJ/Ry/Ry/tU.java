package com.bytedance.sdk.component.QlQ.zJ.Ry.Ry;

import android.util.Log;
import com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.Ry;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;
/* loaded from: classes.dex */
public class tU implements com.bytedance.sdk.component.QlQ.zJ {
    private long Ry;
    private Ry tU;

    public tU(File file, long j10, ExecutorService executorService) {
        this.Ry = j10;
        try {
            this.tU = Ry.Ry(file, 20210302, 1, j10, executorService);
        } catch (IOException e10) {
            Log.w("LruCountDiskCache", e10.toString());
        }
    }

    @Override // com.bytedance.sdk.component.QlQ.Ry
    /* renamed from: zJ */
    public boolean tU(String str) {
        boolean z10 = false;
        try {
            try {
                Ry.zJ Ry = this.tU.Ry(str);
                if (Ry != null) {
                    z10 = true;
                }
                com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(Ry);
                return z10;
            } catch (IOException e10) {
                Log.w("LruCountDiskCache", e10.getMessage());
                com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(null);
                return false;
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(null);
            throw th2;
        }
    }

    @Override // com.bytedance.sdk.component.QlQ.Ry
    /* renamed from: tU  reason: avoid collision after fix types in other method */
    public byte[] Ry(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        Ry ry = this.tU;
        InputStream inputStream2 = null;
        if (ry == null || str == null) {
            return null;
        }
        try {
            Ry.zJ Ry = ry.Ry(str);
            if (Ry == null) {
                com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(null);
                com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(null);
                return null;
            }
            inputStream = Ry.Ry(0);
            if (inputStream != null) {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int read = inputStream.read(bArr);
                                if (read == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, read);
                            }
                        } catch (IOException e10) {
                            e = e10;
                            Log.w("LruCountDiskCache", e.toString());
                            com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(inputStream);
                            com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(byteArrayOutputStream);
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream2 = inputStream;
                        com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(inputStream2);
                        com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(byteArrayOutputStream);
                        throw th;
                    }
                } catch (IOException e11) {
                    e = e11;
                    byteArrayOutputStream = null;
                    Log.w("LruCountDiskCache", e.toString());
                    com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(inputStream);
                    com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(byteArrayOutputStream);
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                    inputStream2 = inputStream;
                    com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(inputStream2);
                    com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(byteArrayOutputStream);
                    throw th;
                }
            } else {
                byteArrayOutputStream = null;
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(inputStream);
            com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(byteArrayOutputStream);
            return byteArray;
        } catch (IOException e12) {
            e = e12;
            inputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
            com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(inputStream2);
            com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(byteArrayOutputStream);
            throw th;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.QlQ.zJ
    public InputStream Ry(String str) {
        Ry ry = this.tU;
        if (ry == null) {
            return null;
        }
        try {
            Ry.zJ Ry = ry.Ry(str);
            if (Ry != null) {
                return Ry.Ry(0);
            }
        } catch (IOException e10) {
            Log.w("LruCountDiskCache", e10.getMessage());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.QlQ.Ry
    public boolean Ry(String str, byte[] bArr) {
        Closeable closeable;
        Ry.C0196Ry tU;
        Ry ry = this.tU;
        if (ry == null || bArr == null || str == null) {
            return false;
        }
        Ry.C0196Ry c0196Ry = null;
        Closeable closeable2 = null;
        try {
            try {
                tU = ry.tU(str);
            } catch (Throwable th2) {
                th = th2;
                com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(closeable2);
                throw th;
            }
        } catch (IOException e10) {
            e = e10;
            closeable = null;
        }
        try {
            if (tU == null) {
                Log.w("LruCountDiskCache", "save " + str + " failed for edit null");
                com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(null);
                return false;
            }
            OutputStream Ry = tU.Ry(0);
            if (Ry == Ry.zJ) {
                Log.w("LruCountDiskCache", "save " + str + " failed for null OutputStream");
                com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(Ry);
                return false;
            }
            Ry.write(bArr);
            tU.Ry();
            this.tU.Ry();
            com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(Ry);
            return true;
        } catch (IOException e11) {
            e = e11;
            closeable = null;
            c0196Ry = tU;
            try {
                Log.w("LruCountDiskCache", e.toString());
                if (c0196Ry != null) {
                    try {
                        c0196Ry.tU();
                    } catch (IOException unused) {
                    }
                }
                com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(closeable);
                return false;
            } catch (Throwable th3) {
                th = th3;
                closeable2 = closeable;
                com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(closeable2);
                throw th;
            }
        }
    }
}
