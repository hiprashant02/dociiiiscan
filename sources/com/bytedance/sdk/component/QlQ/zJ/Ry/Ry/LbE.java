package com.bytedance.sdk.component.QlQ.zJ.Ry.Ry;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
final class LbE {
    static final Charset Ry = Charset.forName("US-ASCII");
    static final Charset tU = Charset.forName("UTF-8");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void Ry(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    Ry(file2);
                }
                if (!file2.delete()) {
                    throw new IOException("failed to delete file: ".concat(String.valueOf(file2)));
                }
            }
            return;
        }
        throw new IOException("not a readable directory: ".concat(String.valueOf(file)));
    }
}
