package g5;

import android.app.Activity;
import com.cv.docscanner.model.BannerModel;
import com.cv.lufick.common.enums.OurAppEnum;
import g5.x8;
import okhttp3.Response;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class w8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Response f43576a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BannerModel f43577b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f2 f43578c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Activity f43579d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ OurAppEnum f43580e;

    public /* synthetic */ w8(Response response, BannerModel bannerModel, f2 f2Var, Activity activity, OurAppEnum ourAppEnum) {
        this.f43576a = response;
        this.f43577b = bannerModel;
        this.f43578c = f2Var;
        this.f43579d = activity;
        this.f43580e = ourAppEnum;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x8.a.d(this.f43576a, this.f43577b, this.f43578c, this.f43579d, this.f43580e);
    }
}
