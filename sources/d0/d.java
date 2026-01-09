package d0;

import androidx.camera.core.i1;
import androidx.camera.core.impl.v1;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import java.nio.ByteBuffer;
/* compiled from: JpegMetadataCorrector.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final IncorrectJpegMetadataQuirk f41265a;

    public d(v1 v1Var) {
        this.f41265a = (IncorrectJpegMetadataQuirk) v1Var.b(IncorrectJpegMetadataQuirk.class);
    }

    public byte[] a(i1 i1Var) {
        IncorrectJpegMetadataQuirk incorrectJpegMetadataQuirk = this.f41265a;
        if (incorrectJpegMetadataQuirk == null) {
            ByteBuffer z10 = i1Var.j0()[0].z();
            byte[] bArr = new byte[z10.capacity()];
            z10.rewind();
            z10.get(bArr);
            return bArr;
        }
        return incorrectJpegMetadataQuirk.f(i1Var);
    }
}
