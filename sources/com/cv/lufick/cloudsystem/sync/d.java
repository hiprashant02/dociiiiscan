package com.cv.lufick.cloudsystem.sync;

import com.cv.lufick.cloudsystem.FSFileModel;
import java.io.File;
/* compiled from: SyncHandler.java */
/* loaded from: classes2.dex */
class d {

    /* renamed from: a  reason: collision with root package name */
    public File f13107a;

    /* renamed from: b  reason: collision with root package name */
    public FSFileModel f13108b;

    /* renamed from: c  reason: collision with root package name */
    public SYNC_REMOTE_LOC f13109c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f13110d = false;

    public d(File file, FSFileModel fSFileModel, SYNC_REMOTE_LOC sync_remote_loc) {
        this.f13107a = file;
        this.f13108b = fSFileModel;
        this.f13109c = sync_remote_loc;
    }

    public boolean a() {
        if (this.f13109c == SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION) {
            return true;
        }
        return false;
    }

    public d b(boolean z10) {
        this.f13110d = z10;
        return this;
    }

    public d(File file, SYNC_REMOTE_LOC sync_remote_loc) {
        this.f13107a = file;
        this.f13109c = sync_remote_loc;
    }
}
