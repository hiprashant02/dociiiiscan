package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.LocalBackupSettings;
import com.cv.lufick.cloudsystem.sync.LocalBackupDBSync;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class z0 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocalBackupDBSync f51672a;

    public /* synthetic */ z0(LocalBackupDBSync localBackupDBSync) {
        this.f51672a = localBackupDBSync;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean Z;
        Z = LocalBackupSettings.a.Z(this.f51672a, preference);
        return Z;
    }
}
