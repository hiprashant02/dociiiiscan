package z5;

import androidx.preference.Preference;
import com.cv.lufick.cloudsystem.CloudSyncSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class k0 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CloudSyncSetting.a f55719a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f55720b;

    public /* synthetic */ k0(CloudSyncSetting.a aVar, boolean z10) {
        this.f55719a = aVar;
        this.f55720b = z10;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean g02;
        g02 = this.f55719a.g0(this.f55720b, preference);
        return g02;
    }
}
