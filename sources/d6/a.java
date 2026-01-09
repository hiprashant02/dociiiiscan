package d6;

import com.cv.lufick.common.helper.c4;
import java.io.File;
/* compiled from: CamScannerDocProvider.java */
/* loaded from: classes2.dex */
public class a extends x {
    @Override // d6.x
    public String a() {
        return "Camera scanner documents " + vf.c.g();
    }

    @Override // d6.x
    public File b() {
        return new File(c(), ".originals");
    }

    @Override // d6.x
    public File c() {
        return new File(d(), ".images");
    }

    public File d() {
        return new File(new File(c4.v()), "CamScanner");
    }
}
