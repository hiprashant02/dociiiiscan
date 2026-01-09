package m7;

import android.view.View;
import android.view.ViewGroup;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.model.EDITING_MODE;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.h0;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
/* compiled from: MenuBarComponent.java */
/* loaded from: classes2.dex */
public class m extends n7.a {
    public m() {
        super(O(), k2.i(CommunityMaterial.Icon2.cmd_file_document), h0.class);
    }

    static int O() {
        if (com.cv.lufick.editor.activity.a.f14048e == EDITING_MODE.PASSPORT_PHOTO_EDITING) {
            return R.string.passport_photo;
        }
        return R.string.document_editor;
    }

    public void N(j7.a aVar) {
        if (aVar instanceof n7.a) {
            ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k) B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k.class)).z((n7.a) aVar);
        }
    }

    public void P() {
        H();
    }

    public void Q() {
        L();
    }

    @Override // i7.a
    public String i() {
        return q3.e(O());
    }

    @Override // n7.a
    public View m(ViewGroup viewGroup, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        return super.m(viewGroup, bVar);
    }

    @Override // n7.a
    protected int p() {
        return 0;
    }

    @Override // n7.a
    protected Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>[] z() {
        return new Class[0];
    }
}
