package com.facebook.soloader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
/* compiled from: SoFileLoaderImpl.java */
/* loaded from: classes2.dex */
public class s implements r {

    /* renamed from: a  reason: collision with root package name */
    private final Runtime f16009a = Runtime.getRuntime();

    /* renamed from: b  reason: collision with root package name */
    private final Method f16010b;

    /* renamed from: c  reason: collision with root package name */
    private final String f16011c;

    /* renamed from: d  reason: collision with root package name */
    private final String f16012d;

    public s() {
        String str;
        Method nativeLoadRuntimeMethod = SysUtil.getNativeLoadRuntimeMethod();
        this.f16010b = nativeLoadRuntimeMethod;
        if (nativeLoadRuntimeMethod != null) {
            str = SysUtil.getClassLoaderLdLoadLibrary();
        } else {
            str = null;
        }
        this.f16011c = str;
        this.f16012d = SysUtil.m(str);
    }

    private String b(String str) {
        try {
            File file = new File(str);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read > 0) {
                        messageDigest.update(bArr, 0, read);
                    } else {
                        String format = String.format("%32x", new BigInteger(1, messageDigest.digest()));
                        fileInputStream.close();
                        return format;
                    }
                }
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException | SecurityException | NoSuchAlgorithmException e10) {
            return e10.toString();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
        if (r1 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
        com.facebook.soloader.l.b("SoFileLoaderImpl", "Error when loading library: " + r1 + ", library hash is " + b(r9) + ", LD_LIBRARY_PATH is " + r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // com.facebook.soloader.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r9, int r10) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.s.a(java.lang.String, int):void");
    }
}
