package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;
/* compiled from: LocaleOverlayHelper.java */
/* loaded from: classes.dex */
final class w {
    private static androidx.core.os.k a(androidx.core.os.k kVar, androidx.core.os.k kVar2) {
        Locale c10;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i10 = 0; i10 < kVar.f() + kVar2.f(); i10++) {
            if (i10 < kVar.f()) {
                c10 = kVar.c(i10);
            } else {
                c10 = kVar2.c(i10 - kVar.f());
            }
            if (c10 != null) {
                linkedHashSet.add(c10);
            }
        }
        return androidx.core.os.k.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static androidx.core.os.k b(androidx.core.os.k kVar, androidx.core.os.k kVar2) {
        if (kVar != null && !kVar.e()) {
            return a(kVar, kVar2);
        }
        return androidx.core.os.k.d();
    }
}
