package com.bykv.vk.openvk.preload.geckox.utils;

import android.os.Process;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class FileLock {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, Integer> f10556a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final int f10557b;

    /* renamed from: c  reason: collision with root package name */
    private final String f10558c;

    static {
        System.loadLibrary("file_lock");
    }

    private FileLock(String str, int i10) {
        this.f10558c = str;
        this.f10557b = i10;
    }

    public static FileLock a(String str) {
        try {
            int d10 = d(str);
            nLockFile(d10);
            return new FileLock(str, d10);
        } catch (Exception e10) {
            throw new RuntimeException("lock failed, file:" + str + ", pid:" + Process.myPid() + " caused by:" + e10.getMessage());
        }
    }

    public static FileLock b(String str) {
        try {
            int d10 = d(str);
            if (nTryLock(d10)) {
                return new FileLock(str, d10);
            }
            return null;
        } catch (Exception e10) {
            throw new RuntimeException("try lock failed, file:" + str + " caused by:" + e10.getMessage());
        }
    }

    public static FileLock c(String str) {
        try {
            int d10 = d(str);
            if (!nTryLock(d10)) {
                new FileLock(str, d10).b();
                return null;
            }
            return new FileLock(str, d10);
        } catch (Exception e10) {
            throw new RuntimeException("try lock failed, file:" + str + " caused by:" + e10.getMessage());
        }
    }

    private static int d(String str) {
        Integer num;
        Map<String, Integer> map = f10556a;
        synchronized (map) {
            num = map.get(str);
            if (num == null) {
                new File(str).getParentFile().mkdirs();
                num = Integer.valueOf(nGetFD(str));
                map.put(str, num);
            }
        }
        return num.intValue();
    }

    private static native int nGetFD(String str);

    private static native void nLockFile(int i10);

    private static native void nLockFileSegment(int i10, int i11);

    private static native void nRelease(int i10);

    private static native boolean nTryLock(int i10);

    private static native void nUnlockFile(int i10);

    public static FileLock a(String str, int i10) {
        try {
            int d10 = d(str);
            nLockFileSegment(d10, i10);
            return new FileLock(str, d10);
        } catch (Exception e10) {
            throw new RuntimeException("lock segment failed, file:" + str + " caused by:" + e10.getMessage());
        }
    }

    public final void b() {
        Integer remove;
        Map<String, Integer> map = f10556a;
        synchronized (map) {
            remove = map.remove(this.f10558c);
        }
        try {
            nRelease(remove.intValue());
        } catch (Exception e10) {
            throw new RuntimeException("release lock failed, file:" + this.f10558c + " caused by:" + e10.getMessage());
        }
    }

    public final void a() {
        try {
            nUnlockFile(this.f10557b);
        } catch (Exception unused) {
            throw new RuntimeException("release lock failed，path:" + this.f10558c);
        }
    }
}
