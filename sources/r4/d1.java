package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.LocalBackupSettings;
import com.cv.lufick.cloudsystem.sync.LocalBackupDBSync;
import com.cv.lufick.common.helper.e0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d1 implements e0.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocalBackupDBSync f51382a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Preference f51383b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LocalBackupSettings f51384c;

    public /* synthetic */ d1(LocalBackupDBSync localBackupDBSync, Preference preference, LocalBackupSettings localBackupSettings) {
        this.f51382a = localBackupDBSync;
        this.f51383b = preference;
        this.f51384c = localBackupSettings;
    }

    @Override // com.cv.lufick.common.helper.e0.a
    public final void a(boolean z10) {
        LocalBackupSettings.a.c0(this.f51382a, this.f51383b, this.f51384c, z10);
    }
}
