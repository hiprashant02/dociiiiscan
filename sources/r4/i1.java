package r4;

import com.cv.docscanner.activity.ManualSaveToCloudActivity;
import com.cv.lufick.common.enums.UploadFormatEnum;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i1 implements com.cv.lufick.common.helper.i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ManualSaveToCloudActivity f51451a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f51452b;

    public /* synthetic */ i1(ManualSaveToCloudActivity manualSaveToCloudActivity, String str) {
        this.f51451a = manualSaveToCloudActivity;
        this.f51452b = str;
    }

    @Override // com.cv.lufick.common.helper.i
    public final void a(UploadFormatEnum uploadFormatEnum) {
        this.f51451a.V(this.f51452b, uploadFormatEnum);
    }
}
