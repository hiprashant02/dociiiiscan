package r5;

import android.content.Context;
import com.cv.docscanner.R;
/* compiled from: SBGameInfoBanner.java */
/* loaded from: classes2.dex */
public class h extends b {
    public h(Context context, t tVar, l lVar, n nVar) {
        super(context, tVar, lVar, nVar);
    }

    @Override // r5.b, sg.l
    public int getLayoutRes() {
        return R.layout.blast_blade_game_banner_layout;
    }

    @Override // r5.b, sg.l
    public int getType() {
        return R.id.game_parent_layout;
    }
}
