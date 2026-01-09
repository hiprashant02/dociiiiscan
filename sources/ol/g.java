package ol;

import com.ironsource.b9;
/* loaded from: classes5.dex */
public abstract class g {
    public static String a(int i10, int i11) {
        StringBuilder sb2;
        String str;
        if (i10 != 64) {
            if (i10 != 128) {
                if (i10 != 192) {
                    sb2 = new StringBuilder();
                    str = "[UNIVERSAL ";
                } else {
                    sb2 = new StringBuilder();
                    str = "[PRIVATE ";
                }
            } else {
                sb2 = new StringBuilder();
                str = "[CONTEXT ";
            }
        } else {
            sb2 = new StringBuilder();
            str = "[APPLICATION ";
        }
        sb2.append(str);
        sb2.append(i11);
        sb2.append(b9.i.f23668e);
        return sb2.toString();
    }
}
