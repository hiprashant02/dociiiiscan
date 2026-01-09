package o5;

import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.cv.docscanner.protection.activity.ProtectionManagerActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProtectionManagerActivity.a f49392a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SwitchPreference f49393b;

    public /* synthetic */ e(ProtectionManagerActivity.a aVar, SwitchPreference switchPreference) {
        this.f49392a = aVar;
        this.f49393b = switchPreference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean W;
        W = this.f49392a.W(this.f49393b, preference);
        return W;
    }
}
