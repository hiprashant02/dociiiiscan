package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.VersionedParcel;
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f4637a = versionedParcel.p(iconCompat.f4637a, 1);
        iconCompat.f4639c = versionedParcel.j(iconCompat.f4639c, 2);
        iconCompat.f4640d = versionedParcel.r(iconCompat.f4640d, 3);
        iconCompat.f4641e = versionedParcel.p(iconCompat.f4641e, 4);
        iconCompat.f4642f = versionedParcel.p(iconCompat.f4642f, 5);
        iconCompat.f4643g = (ColorStateList) versionedParcel.r(iconCompat.f4643g, 6);
        iconCompat.f4645i = versionedParcel.t(iconCompat.f4645i, 7);
        iconCompat.f4646j = versionedParcel.t(iconCompat.f4646j, 8);
        iconCompat.r();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.x(true, true);
        iconCompat.s(versionedParcel.f());
        int i10 = iconCompat.f4637a;
        if (-1 != i10) {
            versionedParcel.F(i10, 1);
        }
        byte[] bArr = iconCompat.f4639c;
        if (bArr != null) {
            versionedParcel.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f4640d;
        if (parcelable != null) {
            versionedParcel.H(parcelable, 3);
        }
        int i11 = iconCompat.f4641e;
        if (i11 != 0) {
            versionedParcel.F(i11, 4);
        }
        int i12 = iconCompat.f4642f;
        if (i12 != 0) {
            versionedParcel.F(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f4643g;
        if (colorStateList != null) {
            versionedParcel.H(colorStateList, 6);
        }
        String str = iconCompat.f4645i;
        if (str != null) {
            versionedParcel.J(str, 7);
        }
        String str2 = iconCompat.f4646j;
        if (str2 != null) {
            versionedParcel.J(str2, 8);
        }
    }
}
