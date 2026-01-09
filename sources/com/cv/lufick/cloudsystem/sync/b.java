package com.cv.lufick.cloudsystem.sync;

import com.cv.lufick.cloudsystem.FSFileModel;
import java.io.File;
/* compiled from: DateAndSizeModel.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    long f13100a;

    /* renamed from: b  reason: collision with root package name */
    long f13101b;

    public b(long j10, long j11) {
        this.f13100a = j10;
        this.f13101b = j11;
    }

    public static b b(FSFileModel fSFileModel) {
        return new b(fSFileModel.getModifiedDate(), fSFileModel.getFileSize());
    }

    public static b c(File file) {
        return new b(file.lastModified(), file.length());
    }

    public String a() {
        return this.f13100a + "_" + this.f13101b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f13100a == bVar.f13100a && this.f13101b == bVar.f13101b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f13100a;
        long j11 = this.f13101b;
        return (((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) ((j11 >>> 32) ^ j11));
    }
}
