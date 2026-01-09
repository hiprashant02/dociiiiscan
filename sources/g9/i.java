package g9;

import com.facebook.soloader.b0;
import com.facebook.soloader.l;
import com.facebook.soloader.w;
import com.facebook.soloader.x;
import com.facebook.soloader.z;
/* compiled from: ReunpackNonBackupSoSources.java */
/* loaded from: classes2.dex */
public class i implements f {
    @Override // g9.f
    public boolean a(UnsatisfiedLinkError unsatisfiedLinkError, z[] zVarArr) {
        String str;
        if (!(unsatisfiedLinkError instanceof x) || (unsatisfiedLinkError instanceof w)) {
            return false;
        }
        String a10 = ((x) unsatisfiedLinkError).a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Reunpacking NonApk UnpackingSoSources due to ");
        sb2.append(unsatisfiedLinkError);
        if (a10 == null) {
            str = "";
        } else {
            str = ", retrying for specific library " + a10;
        }
        sb2.append(str);
        l.b("SoLoader", sb2.toString());
        for (z zVar : zVarArr) {
            if (zVar instanceof b0) {
                b0 b0Var = (b0) zVar;
                if (b0Var instanceof com.facebook.soloader.c) {
                    continue;
                } else {
                    try {
                        l.b("SoLoader", "Runpacking " + b0Var.c());
                        b0Var.p();
                    } catch (Exception e10) {
                        l.c("SoLoader", "Encountered an exception while reunpacking " + b0Var.c() + " for library " + a10 + ": ", e10);
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
