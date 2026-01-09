package com.facebook.soloader;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileLock;
/* compiled from: FileLocker.java */
/* loaded from: classes2.dex */
public final class k implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final FileOutputStream f15998a;

    /* renamed from: b  reason: collision with root package name */
    private final FileLock f15999b;

    private k(File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        this.f15998a = fileOutputStream;
        try {
            FileLock lock = fileOutputStream.getChannel().lock();
            if (lock == null) {
                fileOutputStream.close();
            }
            this.f15999b = lock;
        } catch (Throwable th2) {
            this.f15998a.close();
            throw th2;
        }
    }

    public static k b(File file) {
        return new k(file);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            FileLock fileLock = this.f15999b;
            if (fileLock != null) {
                fileLock.release();
            }
        } finally {
            this.f15998a.close();
        }
    }
}
