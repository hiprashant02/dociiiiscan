package y4;

import com.cv.docscanner.conversion.ConversionListActivity;
import com.cv.docscanner.model.SuccessInfoModel;
import com.cv.lufick.common.helper.i4;
import java.util.ArrayList;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements i4.g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConversionListActivity f55041a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f55042b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SuccessInfoModel f55043c;

    public /* synthetic */ f(ConversionListActivity conversionListActivity, ArrayList arrayList, SuccessInfoModel successInfoModel) {
        this.f55041a = conversionListActivity;
        this.f55042b = arrayList;
        this.f55043c = successInfoModel;
    }

    @Override // com.cv.lufick.common.helper.i4.g
    public final void a(String[] strArr) {
        this.f55041a.Y(this.f55042b, this.f55043c, strArr);
    }
}
