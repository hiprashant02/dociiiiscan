package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.LocalBackupSettings;
import com.cv.lufick.cloudsystem.sync.LocalBackupDBSync;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a1 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocalBackupDBSync f51328a;

    public /* synthetic */ a1(LocalBackupDBSync localBackupDBSync) {
        this.f51328a = localBackupDBSync;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean b02;
        b02 = LocalBackupSettings.a.b0(this.f51328a, preference);
        return b02;
    }
}
