package com.apm.insight.l;

import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;
/* compiled from: DigestPrintWriter.java */
/* loaded from: classes.dex */
public final class e extends PrintWriter {

    /* renamed from: a  reason: collision with root package name */
    private MessageDigest f9090a;

    /* renamed from: b  reason: collision with root package name */
    private Charset f9091b;

    /* renamed from: c  reason: collision with root package name */
    private a f9092c;

    /* compiled from: DigestPrintWriter.java */
    /* loaded from: classes.dex */
    public static class a {
        public boolean a(String str) {
            return true;
        }
    }

    public e(OutputStream outputStream, MessageDigest messageDigest, a aVar) {
        super(outputStream);
        this.f9091b = null;
        this.f9090a = messageDigest;
        this.f9092c = aVar;
        if (messageDigest != null) {
            this.f9091b = Charset.defaultCharset();
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public final void write(char[] cArr, int i10, int i11) {
        super.write(cArr, i10, i11);
        MessageDigest messageDigest = this.f9090a;
        if (messageDigest != null) {
            messageDigest.update(this.f9091b.encode(CharBuffer.wrap(cArr)).array());
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public final void write(int i10) {
        super.write(i10);
        MessageDigest messageDigest = this.f9090a;
        if (messageDigest != null) {
            messageDigest.update((byte) i10);
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public final void write(String str, int i10, int i11) {
        super.write(str, i10, i11);
        if (this.f9090a != null) {
            a aVar = this.f9092c;
            if (aVar == null || aVar.a(str)) {
                this.f9090a.update(this.f9091b.encode(CharBuffer.wrap(str, i10, i11 + i10)).array());
            }
        }
    }
}
