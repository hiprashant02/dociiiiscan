package m7;

import android.view.View;
import android.view.ViewGroup;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.StickerOpenMode;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.StickerModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.StickerComponent;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.l0;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
/* compiled from: StickerMenuComponent.java */
/* loaded from: classes2.dex */
public class o extends StickerComponent {

    /* renamed from: l  reason: collision with root package name */
    private StickerModel f48764l;

    /* renamed from: m  reason: collision with root package name */
    public StickerOpenMode f48765m;

    public o() {
        super(R.string.sticker_options, k2.i(CommunityMaterial.Icon3.cmd_sticker_emoji), l0.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n7.a
    public void C() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j A = A();
        if (A != null) {
            if (this.f48764l != null) {
                A.B(this.f49116g - 1, this.f49117h);
            } else {
                A.F(this.f49116g - 1, z());
            }
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.StickerComponent, n7.a
    public View m(ViewGroup viewGroup, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        View m10 = super.m(viewGroup, bVar);
        StickerModel stickerModel = this.f48764l;
        if (stickerModel != null) {
            P(stickerModel);
            this.f14132k = f0().z();
            this.f48764l = null;
        }
        return m10;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.StickerComponent, n7.a
    protected int p() {
        return 1;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.StickerComponent, n7.a
    protected Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>[] z() {
        return new Class[]{com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.class};
    }

    public o(StickerModel stickerModel, StickerOpenMode stickerOpenMode) {
        super(R.string.sticker_options, k2.i(CommunityMaterial.Icon3.cmd_sticker_emoji), l0.class);
        this.f48764l = stickerModel;
        this.f48765m = stickerOpenMode;
    }
}
