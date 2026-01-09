package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f4408a = (IconCompat) versionedParcel.v(remoteActionCompat.f4408a, 1);
        remoteActionCompat.f4409b = versionedParcel.l(remoteActionCompat.f4409b, 2);
        remoteActionCompat.f4410c = versionedParcel.l(remoteActionCompat.f4410c, 3);
        remoteActionCompat.f4411d = (PendingIntent) versionedParcel.r(remoteActionCompat.f4411d, 4);
        remoteActionCompat.f4412e = versionedParcel.h(remoteActionCompat.f4412e, 5);
        remoteActionCompat.f4413f = versionedParcel.h(remoteActionCompat.f4413f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.x(false, false);
        versionedParcel.M(remoteActionCompat.f4408a, 1);
        versionedParcel.D(remoteActionCompat.f4409b, 2);
        versionedParcel.D(remoteActionCompat.f4410c, 3);
        versionedParcel.H(remoteActionCompat.f4411d, 4);
        versionedParcel.z(remoteActionCompat.f4412e, 5);
        versionedParcel.z(remoteActionCompat.f4413f, 6);
    }
}
