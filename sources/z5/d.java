package z5;

import androidx.preference.Preference;
import com.cv.lufick.cloudsystem.AutoUploadSetting;
import com.cv.lufick.common.enums.UploadFormatEnum;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements com.cv.lufick.common.helper.i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Preference f55707a;

    public /* synthetic */ d(Preference preference) {
        this.f55707a = preference;
    }

    @Override // com.cv.lufick.common.helper.i
    public final void a(UploadFormatEnum uploadFormatEnum) {
        AutoUploadSetting.a.Q(this.f55707a, uploadFormatEnum);
    }
}
