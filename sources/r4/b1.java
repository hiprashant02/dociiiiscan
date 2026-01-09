package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.LocalBackupSettings;
import com.cv.lufick.cloudsystem.sync.LocalBackupDBSync;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b1 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocalBackupSettings f51347a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LocalBackupDBSync f51348b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Preference f51349c;

    public /* synthetic */ b1(LocalBackupSettings localBackupSettings, LocalBackupDBSync localBackupDBSync, Preference preference) {
        this.f51347a = localBackupSettings;
        this.f51348b = localBackupDBSync;
        this.f51349c = preference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean d02;
        d02 = LocalBackupSettings.a.d0(this.f51347a, this.f51348b, this.f51349c, preference);
        return d02;
    }
}
