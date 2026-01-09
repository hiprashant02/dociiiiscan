package g9;

import com.facebook.soloader.l;
import com.facebook.soloader.x;
import com.facebook.soloader.z;
/* compiled from: WaitForAsyncInit.java */
/* loaded from: classes2.dex */
public class j implements f {
    @Override // g9.f
    public boolean a(UnsatisfiedLinkError unsatisfiedLinkError, z[] zVarArr) {
        String str;
        String str2;
        if (unsatisfiedLinkError instanceof x) {
            str = ((x) unsatisfiedLinkError).a();
        } else {
            str = null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Waiting on SoSources due to ");
        sb2.append(unsatisfiedLinkError);
        if (str == null) {
            str2 = "";
        } else {
            str2 = ", retrying for specific library " + str;
        }
        sb2.append(str2);
        l.b("SoLoader", sb2.toString());
        for (z zVar : zVarArr) {
            if (zVar instanceof com.facebook.soloader.b) {
                l.b("SoLoader", "Waiting on SoSource " + zVar.c());
                ((com.facebook.soloader.b) zVar).a();
            }
        }
        return true;
    }
}
