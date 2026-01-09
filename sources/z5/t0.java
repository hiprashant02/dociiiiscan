package z5;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import com.cv.lufick.cloudsystem.CloudUserLayout;
import com.cv.lufick.cloudsystem.sync.CloudSyncWorker;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.google.logging.type.LogSeverity;
import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: ProfilePictureHelper.java */
/* loaded from: classes2.dex */
public class t0 {
    public static /* synthetic */ File c(AtomicReference atomicReference, Uri uri) {
        try {
            atomicReference.set(CloudSyncWorker.a());
            return e(uri);
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public static /* synthetic */ Object d(AtomicReference atomicReference, CloudUserLayout cloudUserLayout, Activity activity, m2.e eVar) {
        if (!eVar.m()) {
            CVDatabaseHandler.c2().m3(((File) eVar.j()).getPath(), ((com.cv.lufick.common.model.i) atomicReference.get()).f13874b);
            to.c.d().p(new com.cv.lufick.common.misc.j0());
            cloudUserLayout.O0();
            return null;
        }
        w4.z1(activity, o6.a.h(eVar.i()));
        return null;
    }

    public static File e(Uri uri) {
        FileOutputStream fileOutputStream;
        Throwable th2;
        Bitmap bitmap;
        try {
            bitmap = (Bitmap) com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).c().M0(uri).h().g(com.bumptech.glide.load.engine.i.f9681b).o0(true).i().U0(LogSeverity.EMERGENCY_VALUE, LogSeverity.EMERGENCY_VALUE).get();
            try {
                if (bitmap != null) {
                    File file = new File(x3.A(), "profile_" + System.currentTimeMillis() + ".jpg");
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 70, fileOutputStream);
                        if (file.exists()) {
                            w4.q(fileOutputStream);
                            com.cv.lufick.common.helper.e0.T(bitmap);
                            return file;
                        }
                        throw new DSException("Unable to read image file", false);
                    } catch (Throwable th3) {
                        th2 = th3;
                        w4.q(fileOutputStream);
                        com.cv.lufick.common.helper.e0.T(bitmap);
                        throw th2;
                    }
                }
                throw new DSException("Unable to read image file", false);
            } catch (Throwable th4) {
                fileOutputStream = null;
                th2 = th4;
            }
        } catch (Throwable th5) {
            fileOutputStream = null;
            th2 = th5;
            bitmap = null;
        }
    }

    public static void f(Activity activity, Uri uri, CloudUserLayout cloudUserLayout) {
        if (uri == null) {
            return;
        }
        AtomicReference atomicReference = new AtomicReference();
        m2.e.d(new r0(atomicReference, uri)).g(new s0(atomicReference, cloudUserLayout, activity), m2.e.f48664k);
    }
}
