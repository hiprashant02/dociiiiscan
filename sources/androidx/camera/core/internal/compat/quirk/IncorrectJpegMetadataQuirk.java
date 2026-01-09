package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.i1;
import androidx.camera.core.impl.q1;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
/* loaded from: classes.dex */
public final class IncorrectJpegMetadataQuirk implements q1 {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f3176a = new HashSet(Arrays.asList("A24"));

    private boolean c(byte[] bArr) {
        byte b10;
        int i10 = 2;
        while (i10 + 4 <= bArr.length && (b10 = bArr[i10]) == -1) {
            if (b10 == -1 && bArr[i10 + 1] == -38) {
                return true;
            }
            i10 += (((bArr[i10 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[i10 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) + 2;
        }
        return false;
    }

    private int d(byte[] bArr) {
        int i10 = 2;
        while (true) {
            int i11 = i10 + 1;
            if (i11 > bArr.length) {
                return -1;
            }
            if (bArr[i10] == -1 && bArr[i11] == -40) {
                return i10;
            }
            i10 = i11;
        }
    }

    private static boolean e() {
        if ("Samsung".equalsIgnoreCase(Build.BRAND) && f3176a.contains(Build.DEVICE.toUpperCase(Locale.US))) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean g() {
        return e();
    }

    public byte[] f(i1 i1Var) {
        int i10 = 0;
        ByteBuffer z10 = i1Var.j0()[0].z();
        byte[] bArr = new byte[z10.capacity()];
        z10.rewind();
        z10.get(bArr);
        if (!c(bArr) && (i10 = d(bArr)) == -1) {
            return bArr;
        }
        return Arrays.copyOfRange(bArr, i10, z10.limit());
    }
}
