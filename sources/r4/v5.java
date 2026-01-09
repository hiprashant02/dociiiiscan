package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.SettingsNativeActivity;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class v5 implements g5.y2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Preference f51629a;

    public /* synthetic */ v5(Preference preference) {
        this.f51629a = preference;
    }

    @Override // g5.y2
    public final void a(ColorOptionEnum colorOptionEnum) {
        SettingsNativeActivity.a.G0(this.f51629a, colorOptionEnum);
    }
}
