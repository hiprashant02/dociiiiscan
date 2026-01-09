package com.bytedance.sdk.component.tU.Ry;

import java.nio.charset.Charset;
/* loaded from: classes.dex */
public final class QM {
    private String Ry;
    private String tU;

    private QM(String str) {
        this.Ry = str;
    }

    public static QM Ry(String str) {
        return new QM(str);
    }

    public String Ry() {
        return this.Ry;
    }

    public Charset Ry(Charset charset) {
        try {
            String str = this.tU;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
