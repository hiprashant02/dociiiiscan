package com.facebook.soloader;

import android.content.Context;
import com.facebook.soloader.b0;
import java.io.File;
import java.io.FileInputStream;
/* compiled from: ExoSoSource.java */
/* loaded from: classes2.dex */
public final class i extends b0 {

    /* compiled from: ExoSoSource.java */
    /* loaded from: classes2.dex */
    private final class a extends b0.e {

        /* renamed from: a  reason: collision with root package name */
        private final b[] f15987a;

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00f9, code lost:
            throw new java.lang.RuntimeException("illegal line in exopackage metadata: [" + r12 + com.ironsource.b9.i.f23668e);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        a(com.facebook.soloader.b0 r20) {
            /*
                Method dump skipped, instructions count: 321
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.i.a.<init>(com.facebook.soloader.i, com.facebook.soloader.b0):void");
        }

        @Override // com.facebook.soloader.b0.e
        public b0.c[] c() {
            return this.f15987a;
        }

        @Override // com.facebook.soloader.b0.e
        public void d(File file) {
            b[] bVarArr;
            byte[] bArr = new byte[32768];
            for (b bVar : this.f15987a) {
                FileInputStream fileInputStream = new FileInputStream(bVar.f15989c);
                try {
                    b0.d dVar = new b0.d(bVar, fileInputStream);
                    b(dVar, bArr, file);
                    dVar.close();
                } catch (Throwable th2) {
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th2;
                }
            }
        }
    }

    /* compiled from: ExoSoSource.java */
    /* loaded from: classes2.dex */
    private static final class b extends b0.c {

        /* renamed from: c  reason: collision with root package name */
        final File f15989c;

        b(String str, String str2, File file) {
            super(str, str2);
            this.f15989c = file;
        }
    }

    public i(Context context, String str) {
        super(context, str);
    }

    @Override // com.facebook.soloader.e, com.facebook.soloader.z
    public String c() {
        return "ExoSoSource";
    }

    @Override // com.facebook.soloader.b0
    protected b0.e o(boolean z10) {
        return new a(this);
    }
}
