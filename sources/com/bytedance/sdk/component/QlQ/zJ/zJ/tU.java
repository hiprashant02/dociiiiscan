package com.bytedance.sdk.component.QlQ.zJ.zJ;

import java.io.Closeable;
/* loaded from: classes.dex */
public class tU {
    public static void Ry(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }
}
