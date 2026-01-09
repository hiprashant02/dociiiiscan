package androidx.core.app;

import android.os.Bundle;
import androidx.core.app.l;
import androidx.core.graphics.drawable.IconCompat;
import com.ironsource.b9;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NotificationCompatJellybean.java */
/* loaded from: classes.dex */
public class g0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f4454a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static final Object f4455b = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bundle a(l.a aVar) {
        int i10;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        IconCompat d10 = aVar.d();
        if (d10 != null) {
            i10 = d10.l();
        } else {
            i10 = 0;
        }
        bundle2.putInt(b9.h.H0, i10);
        bundle2.putCharSequence(b9.h.D0, aVar.h());
        bundle2.putParcelable("actionIntent", aVar.a());
        if (aVar.c() != null) {
            bundle = new Bundle(aVar.c());
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        bundle2.putBundle("extras", bundle);
        bundle2.putParcelableArray("remoteInputs", c(aVar.e()));
        bundle2.putBoolean("showsUserInterface", aVar.g());
        bundle2.putInt("semanticAction", aVar.f());
        return bundle2;
    }

    private static Bundle b(b1 b1Var) {
        new Bundle();
        throw null;
    }

    private static Bundle[] c(b1[] b1VarArr) {
        if (b1VarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[b1VarArr.length];
        for (int i10 = 0; i10 < b1VarArr.length; i10++) {
            b1 b1Var = b1VarArr[i10];
            bundleArr[i10] = b(null);
        }
        return bundleArr;
    }
}
