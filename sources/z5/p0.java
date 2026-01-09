package z5;

import com.cv.lufick.cloudsystem.CloudFileSystem;
import com.cv.lufick.common.misc.SType;
/* compiled from: FileSystemFactory.java */
/* loaded from: classes2.dex */
public class p0 {
    public static synchronized CloudFileSystem a(com.cv.lufick.common.model.i iVar) {
        synchronized (p0.class) {
            SType sType = iVar.f13873a;
            if (sType == SType.GOOGLE_DRIVE) {
                return new b6.b(iVar);
            } else if (sType == SType.DROP_BOX) {
                return new c6.a(iVar);
            } else if (sType == SType.ONE_DRIVE) {
                return new g6.c(iVar);
            } else if (sType == SType.BOX_DRIVE) {
                return new a6.a(iVar);
            } else {
                return new b6.b(iVar);
            }
        }
    }
}
