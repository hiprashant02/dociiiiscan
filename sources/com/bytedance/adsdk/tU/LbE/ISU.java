package com.bytedance.adsdk.tU.LbE;

import android.util.Pair;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class ISU {
    private final QlQ Ry;

    public ISU(QlQ qlQ) {
        this.Ry = qlQ;
    }

    private File tU(String str) {
        File file = new File(Ry(), Ry(str, zJ.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(Ry(), Ry(str, zJ.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public Pair<zJ, InputStream> Ry(String str) {
        zJ zJVar;
        try {
            File tU = tU(str);
            if (tU == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(tU);
            if (tU.getAbsolutePath().endsWith(".zip")) {
                zJVar = zJ.ZIP;
            } else {
                zJVar = zJ.JSON;
            }
            tU.getAbsolutePath();
            return new Pair<>(zJVar, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File Ry(String str, InputStream inputStream, zJ zJVar) {
        File file = new File(Ry(), Ry(str, zJVar, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return file;
                }
            }
        } finally {
            inputStream.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(String str, zJ zJVar) {
        File file = new File(Ry(), Ry(str, zJVar, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean renameTo = file.renameTo(file2);
        file2.toString();
        if (renameTo) {
            return;
        }
        file.getAbsolutePath();
        file2.getAbsolutePath();
    }

    private File Ry() {
        File Ry = this.Ry.Ry();
        if (Ry.isFile()) {
            Ry.delete();
        }
        if (!Ry.exists()) {
            Ry.mkdirs();
        }
        return Ry;
    }

    private static String Ry(String str, zJ zJVar, boolean z10) {
        StringBuilder sb2 = new StringBuilder("lottie_cache_");
        sb2.append(str.replaceAll("\\W+", ""));
        sb2.append(z10 ? zJVar.Ry() : zJVar.zJ);
        return sb2.toString();
    }
}
