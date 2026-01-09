package r5;

import android.content.Context;
import com.cv.docscanner.R;
/* compiled from: SBOfferBannerInfoModel.java */
/* loaded from: classes2.dex */
public class m extends b {
    public m(Context context, t tVar, l lVar, n nVar) {
        super(context, tVar, lVar, nVar);
    }

    @Override // r5.b, sg.l
    public int getLayoutRes() {
        return R.layout.offer_info_banner;
    }

    @Override // r5.b, sg.l
    public int getType() {
        return R.id.banner_card_view;
    }
}
