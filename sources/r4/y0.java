package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.LocalBackupSettings;
import com.cv.lufick.cloudsystem.sync.LocalBackupDBSync;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class y0 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocalBackupSettings.a f51658a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LocalBackupDBSync f51659b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Preference f51660c;

    public /* synthetic */ y0(LocalBackupSettings.a aVar, LocalBackupDBSync localBackupDBSync, Preference preference) {
        this.f51658a = aVar;
        this.f51659b = localBackupDBSync;
        this.f51660c = preference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean Y;
        Y = this.f51658a.Y(this.f51659b, this.f51660c, preference);
        return Y;
    }
}
