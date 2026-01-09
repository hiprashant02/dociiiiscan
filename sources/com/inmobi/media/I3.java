package com.inmobi.media;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
/* loaded from: classes4.dex */
public final class I3 {

    /* renamed from: a  reason: collision with root package name */
    public final J3 f21562a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean[] f21563b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f21564c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ L3 f21565d;

    public I3(L3 l32, J3 j32) {
        boolean[] zArr;
        this.f21565d = l32;
        this.f21562a = j32;
        if (j32.f21590c) {
            zArr = null;
        } else {
            zArr = new boolean[l32.f21650h];
        }
        this.f21563b = zArr;
    }

    public final OutputStream a(int i10) {
        FileOutputStream fileOutputStream;
        H3 h32;
        synchronized (this.f21565d) {
            J3 j32 = this.f21562a;
            if (j32.f21591d == this) {
                if (!j32.f21590c) {
                    this.f21563b[i10] = true;
                }
                File b10 = j32.b(i10);
                try {
                    fileOutputStream = new FileOutputStream(b10);
                } catch (FileNotFoundException unused) {
                    this.f21565d.f21643a.mkdirs();
                    try {
                        fileOutputStream = new FileOutputStream(b10);
                    } catch (FileNotFoundException unused2) {
                        return L3.f21642q;
                    }
                }
                h32 = new H3(this, fileOutputStream);
            } else {
                throw new IllegalStateException();
            }
        }
        return h32;
    }

    public final void a(String str, int i10) {
        OutputStreamWriter outputStreamWriter = null;
        try {
            OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(a(i10), Wc.f22061b);
            try {
                outputStreamWriter2.write(str);
                Wc.a(outputStreamWriter2);
            } catch (Throwable th2) {
                th = th2;
                outputStreamWriter = outputStreamWriter2;
                Wc.a(outputStreamWriter);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
