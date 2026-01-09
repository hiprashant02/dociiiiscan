package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import com.facebook.soloader.b0;
import com.facebook.soloader.j;
import java.io.File;
import java.io.IOException;
import java.util.zip.ZipEntry;
/* compiled from: BackupSoSource.java */
/* loaded from: classes2.dex */
public class c extends j {

    /* renamed from: h  reason: collision with root package name */
    private final int f15967h;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: BackupSoSource.java */
    /* loaded from: classes2.dex */
    public class a extends j.b {

        /* renamed from: e  reason: collision with root package name */
        private final boolean f15968e;

        /* renamed from: f  reason: collision with root package name */
        private final File f15969f;

        /* renamed from: g  reason: collision with root package name */
        private final int f15970g;

        a(j jVar, boolean z10) {
            super(jVar);
            this.f15968e = z10;
            this.f15969f = new File(c.this.f15956d.getApplicationInfo().nativeLibraryDir);
            this.f15970g = c.this.f15967h;
        }

        @Override // com.facebook.soloader.j.b
        protected j.a[] k() {
            j.a[] aVarArr = this.f15994a;
            if (aVarArr != null) {
                return aVarArr;
            }
            j.a[] f10 = f();
            this.f15994a = f10;
            if (this.f15968e) {
                l.g("BackupSoSource", "Unconditonally extracting all DSOs from zip");
                return this.f15994a;
            } else if ((this.f15970g & 1) == 0) {
                l.g("BackupSoSource", "Self-extraction preferred (PREFER_ANDROID_LIBS_DRIECTORY not set)");
                return this.f15994a;
            } else {
                for (j.a aVar : f10) {
                    if (n(aVar.f15992c, aVar.f15963a)) {
                        return this.f15994a;
                    }
                }
                j.a[] aVarArr2 = new j.a[0];
                this.f15994a = aVarArr2;
                return aVarArr2;
            }
        }

        boolean n(ZipEntry zipEntry, String str) {
            String name = zipEntry.getName();
            File file = new File(this.f15969f, str);
            try {
                if (!file.getCanonicalPath().startsWith(this.f15969f.getCanonicalPath())) {
                    l.a("BackupSoSource", "Not allowing consideration of " + name + ": " + str + " not in lib dir.");
                    return false;
                } else if (!file.isFile()) {
                    l.g("BackupSoSource", "Allowing consideration of " + name + ": " + str + " not in system lib dir");
                    return true;
                } else {
                    long length = file.length();
                    long size = zipEntry.getSize();
                    if (length != size) {
                        l.g("BackupSoSource", "Allowing consideration of " + file + ": sysdir file length is " + length + ", but the file is " + size + " bytes long in the APK");
                        return true;
                    }
                    l.g("BackupSoSource", "Not allowing consideration of " + name + ": deferring to libdir");
                    return false;
                }
            } catch (IOException e10) {
                l.g("BackupSoSource", "Not allowing consideration of " + name + ": " + str + ", IOException when constructing path: " + e10.toString());
                return false;
            }
        }
    }

    public c(Context context, File file, String str, int i10) {
        super(context, str, file, "^lib/([^/]+)/([^/]+\\.so)$");
        this.f15967h = i10;
    }

    @Override // com.facebook.soloader.e, com.facebook.soloader.z
    public String c() {
        return "BackupSoSource";
    }

    @Override // com.facebook.soloader.b0
    protected byte[] m() {
        File canonicalFile = this.f15990f.getCanonicalFile();
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeByte((byte) 2);
            obtain.writeString(canonicalFile.getPath());
            obtain.writeLong(canonicalFile.lastModified());
            obtain.writeInt(SysUtil.g(this.f15956d));
            if ((this.f15967h & 1) == 0) {
                obtain.writeByte((byte) 0);
                return obtain.marshall();
            }
            String str = this.f15956d.getApplicationInfo().nativeLibraryDir;
            if (str == null) {
                obtain.writeByte((byte) 1);
                return obtain.marshall();
            }
            File canonicalFile2 = new File(str).getCanonicalFile();
            if (!canonicalFile2.exists()) {
                obtain.writeByte((byte) 1);
                return obtain.marshall();
            }
            obtain.writeByte((byte) 2);
            obtain.writeString(canonicalFile2.getPath());
            obtain.writeLong(canonicalFile2.lastModified());
            return obtain.marshall();
        } finally {
            obtain.recycle();
        }
    }

    @Override // com.facebook.soloader.b0
    protected b0.e o(boolean z10) {
        return new a(this, z10);
    }

    public boolean v() {
        boolean z10 = false;
        a aVar = new a(this, false);
        try {
            if (aVar.f().length != 0) {
                z10 = true;
            }
            aVar.close();
            return z10;
        } catch (Throwable th2) {
            try {
                aVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
