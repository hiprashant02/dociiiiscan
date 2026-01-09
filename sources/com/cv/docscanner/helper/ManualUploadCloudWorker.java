package com.cv.docscanner.helper;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.f;
import androidx.work.m;
import com.cv.docscanner.R;
import com.cv.lufick.cloudsystem.CloudFileSystem;
import com.cv.lufick.cloudsystem.sync.CloudSyncWorker;
import com.cv.lufick.cloudsystem.sync.SYNC_REMOTE_LOC;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.enums.UploadFormatEnum;
import com.cv.lufick.common.enums.UploadStatusEnum;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.h0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.helper.x4;
import com.cv.lufick.common.helper.y2;
import com.cv.lufick.common.misc.SType;
import com.cv.lufick.common.misc.v;
import com.cv.lufick.common.model.i;
import com.cv.lufick.common.model.p;
import com.cv.lufick.common.model.q;
import com.cv.lufick.common.model.t;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import o6.a;
import z5.p0;
/* loaded from: classes2.dex */
public class ManualUploadCloudWorker extends Worker {

    /* renamed from: a  reason: collision with root package name */
    public int f12176a;

    public ManualUploadCloudWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f12176a = 0;
    }

    private void a() {
        try {
            if (LocalDatabase.I0().o0().size() == 0) {
                e0.c(new File(x3.t()).getPath());
            }
        } catch (Exception e10) {
            a.h(e10);
        }
    }

    public static i b(String str) {
        i iVar;
        Iterator<i> it2 = CVDatabaseHandler.c2().a1().iterator();
        while (true) {
            if (it2.hasNext()) {
                iVar = it2.next();
                if (w4.L(str, iVar.e())) {
                    break;
                }
            } else {
                iVar = null;
                break;
            }
        }
        if (iVar != null) {
            return iVar;
        }
        throw new DSException(q3.e(R.string.cloud_storage_not_found), false);
    }

    private UploadFormatEnum c(t tVar) {
        try {
            return tVar.f13987e;
        } catch (Exception e10) {
            a.h(e10);
            return UploadFormatEnum.PDF;
        }
    }

    private ArrayList<File> d(q qVar) {
        ArrayList<File> arrayList = new ArrayList<>();
        ArrayList<p> s12 = CVDatabaseHandler.c2().s1(qVar.A());
        if (s12 != null && s12.size() != 0) {
            String i10 = x3.i(c.d());
            File P = p.P(i10);
            File f10 = p.f(i10);
            Iterator<p> it2 = s12.iterator();
            while (it2.hasNext()) {
                File R = it2.next().R(P, f10);
                if (R.exists()) {
                    arrayList.add(R);
                }
            }
            if (arrayList.size() != 0) {
                return arrayList;
            }
            throw DSException.g(null);
        }
        throw DSException.g(null);
    }

    private File g(t tVar) {
        File file = null;
        if (c(tVar) == UploadFormatEnum.PDF) {
            q S1 = CVDatabaseHandler.c2().S1(tVar.f13984b);
            if (S1 != null && S1.A() > 0) {
                file = f(S1);
            }
        } else if (c(tVar) == UploadFormatEnum.JPG) {
            q S12 = CVDatabaseHandler.c2().S1(tVar.f13984b);
            if (S12 != null && S12.A() != 0) {
                file = h(S12);
            }
        } else if (c(tVar) == UploadFormatEnum.FILE && !TextUtils.isEmpty(tVar.f13986d)) {
            file = new File(tVar.f13986d);
        }
        if (file != null && file.exists()) {
            return file;
        }
        throw DSException.f(e0.g(file), false);
    }

    private File h(q qVar) {
        ArrayList<File> d10 = d(qVar);
        String t10 = x3.t();
        File file = new File(t10, qVar.D() + ".zip");
        x4.a(d10, file, null);
        return file;
    }

    private boolean i(t tVar) {
        try {
            if (LocalDatabase.I0().R0(tVar.f13983a) == null) {
                return true;
            }
            return false;
        } catch (Exception e10) {
            a.h(e10);
            return false;
        }
    }

    private void k() {
        i iVar;
        int i10;
        File file;
        SType sType = null;
        try {
            int i11 = 0;
            if (w4.U0()) {
                ArrayList<t> o02 = LocalDatabase.I0().o0();
                r2.j("ManualCloud: total files found to upload:" + o02.size(), 3);
                Iterator<t> it2 = o02.iterator();
                iVar = null;
                while (it2.hasNext()) {
                    try {
                        t next = it2.next();
                        i11++;
                        if (!i(next)) {
                            j(i11, o02.size(), UploadStatusEnum.RUNNING, next.f13983a);
                            r2.j("ManualCloud: getting file for document:" + next.f13983a, 3);
                            try {
                                file = g(next);
                                if (file != null) {
                                    try {
                                        if (file.exists()) {
                                            iVar = b(next.f13985c);
                                            l(file, next, p0.a(iVar));
                                            j(i11, o02.size(), UploadStatusEnum.COMPLETE, next.f13983a);
                                            r2.j("ManualCloud: upload success", 3);
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        r2.j("ManualCloud: failed to upload file:" + e0.g(file) + "| error:" + e.getMessage(), 3);
                                        a.h(e);
                                        LocalDatabase I0 = LocalDatabase.I0();
                                        long j10 = next.f13983a;
                                        UploadStatusEnum uploadStatusEnum = UploadStatusEnum.FAILED;
                                        I0.u1(j10, uploadStatusEnum, e.getMessage());
                                        j(i11, o02.size(), uploadStatusEnum, next.f13983a);
                                    }
                                }
                                throw DSException.g(null);
                                break;
                            } catch (Exception e11) {
                                e = e11;
                                file = null;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        a.h(th);
                        to.c d10 = to.c.d();
                        if (iVar != null) {
                            sType = iVar.f13873a;
                        }
                        d10.p(new v(th, sType));
                        return;
                    }
                }
                if (LocalDatabase.I0().o0().size() > 0 && (i10 = this.f12176a) < 2) {
                    this.f12176a = i10 + 1;
                    k();
                }
                a();
                return;
            }
            throw new DSException(q3.e(R.string.network_error), false);
        } catch (Throwable th3) {
            th = th3;
            iVar = null;
        }
    }

    private void l(File file, t tVar, CloudFileSystem cloudFileSystem) {
        try {
            r2.j("ManualCloud: starting upload file:" + e0.g(file), 3);
            cloudFileSystem.c(SYNC_REMOTE_LOC.USER_DOC_SCANNER_LOCATION, file.getPath());
            LocalDatabase.I0().u1(tVar.f13983a, UploadStatusEnum.COMPLETE, null);
            if (c(tVar) == UploadFormatEnum.PDF || c(tVar) == UploadFormatEnum.JPG) {
                LocalDatabase.I0().v1(tVar.f13983a, file.getPath());
            }
            file.delete();
        } finally {
            if (tVar.f13984b > 0) {
                file.delete();
            }
        }
    }

    @Override // androidx.work.Worker
    public m.a doWork() {
        try {
            synchronized (CloudSyncWorker.f13076b) {
                k();
            }
            return m.a.c();
        } catch (Throwable th2) {
            r2.j("Manual And Auto Sync Error:" + th2.getMessage(), 1);
            return m.a.a();
        }
    }

    public File f(q qVar) {
        return new File(h0.d(new y2(new File(x3.t()).getPath(), d(qVar), qVar.D())));
    }

    public void j(int i10, int i11, UploadStatusEnum uploadStatusEnum, long j10) {
        setProgressAsync(new f.a().f("MANUAL_AUTO_CLOUD_PROGRESS", i10).f("MANUAL_AUTO_CLOUD_PROGRESS_MAX", i11).h("MANUAL_AUTO_CLOUD_PROGRESS_MSG", uploadStatusEnum.name()).g("MANUAL_AUTO_UPLOAD_CLOUD_ID", j10).a());
        Thread.sleep(100L);
    }
}
