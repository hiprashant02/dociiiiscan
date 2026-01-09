package ae;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.mlkit.common.sdkinternal.i;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
@KeepForSdk
/* loaded from: classes2.dex */
public final class a {
    @KeepForSdk
    public static boolean a(AtomicReference<Boolean> atomicReference, String str) {
        boolean z10;
        if (atomicReference.get() != null) {
            return atomicReference.get().booleanValue();
        }
        if (DynamiteModule.getLocalVersion(i.c().b(), str) > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        atomicReference.set(Boolean.valueOf(z10));
        return z10;
    }
}
