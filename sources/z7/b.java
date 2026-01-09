package z7;

import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x0;
import com.cv.lufick.editor.activity.PESEditActivity;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.StickerModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.inter.StickerConfigInterface;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
/* compiled from: EditorProHelper.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    PESEditActivity f55824a;

    public b(PESEditActivity pESEditActivity) {
        this.f55824a = pESEditActivity;
    }

    public boolean a() {
        try {
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (w4.V0()) {
            return false;
        }
        for (m.e eVar : ((m) this.f55824a.w().g(m.class)).p()) {
            if (eVar instanceof t7.f) {
                StickerConfigInterface u02 = ((t7.f) eVar).u0();
                if (u02 instanceof StickerModel) {
                    return ((StickerModel) u02).f14120g;
                }
            }
        }
        return false;
    }

    public void b() {
        x0.o(this.f55824a, q3.e(R.string.you_need_to_buy_premium_version_signature_info));
    }
}
