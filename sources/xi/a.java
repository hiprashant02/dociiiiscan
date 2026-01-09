package xi;

import org.opencv.android.LoaderCallbackInterface;
/* compiled from: ObjectId.java */
/* loaded from: classes5.dex */
public class a {
    public static byte[] a(int i10) {
        return i10 == 126 ? new byte[]{126} : new byte[]{(byte) ((i10 >> 16) & LoaderCallbackInterface.INIT_FAILED), (byte) ((i10 >> 8) & LoaderCallbackInterface.INIT_FAILED), (byte) (i10 & LoaderCallbackInterface.INIT_FAILED)};
    }
}
