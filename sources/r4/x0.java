package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.LocalBackupSettings;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class x0 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocalBackupSettings.a f51647a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Preference f51648b;

    public /* synthetic */ x0(LocalBackupSettings.a aVar, Preference preference) {
        this.f51647a = aVar;
        this.f51648b = preference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean X;
        X = this.f51647a.X(this.f51648b, preference);
        return X;
    }
}
