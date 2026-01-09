package l2;

import androidx.work.n;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import i2.i;
import i2.j;
import i2.o;
import i2.u;
import i2.x;
import i2.z;
import java.util.List;
import kotlin.jvm.internal.r;
/* compiled from: DiagnosticsWorker.kt */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static final String f48229a;

    static {
        String i10 = n.i("DiagnosticsWrkr");
        r.f(i10, "tagWithPrefix(\"DiagnosticsWrkr\")");
        f48229a = i10;
    }

    private static final String c(u uVar, String str, Integer num, String str2) {
        return '\n' + uVar.f44791a + "\t " + uVar.f44793c + "\t " + num + "\t " + uVar.f44792b.name() + "\t " + str + "\t " + str2 + '\t';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(o oVar, z zVar, j jVar, List<u> list) {
        Integer num;
        String S;
        String S2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        for (u uVar : list) {
            i a10 = jVar.a(x.a(uVar));
            if (a10 != null) {
                num = Integer.valueOf(a10.f44764c);
            } else {
                num = null;
            }
            S = yj.z.S(oVar.a(uVar.f44791a), SchemaConstants.SEPARATOR_COMMA, null, null, 0, null, null, 62, null);
            S2 = yj.z.S(zVar.b(uVar.f44791a), SchemaConstants.SEPARATOR_COMMA, null, null, 0, null, null, 62, null);
            sb2.append(c(uVar, S, num, S2));
        }
        String sb3 = sb2.toString();
        r.f(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }
}
