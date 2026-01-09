package m7;

import android.view.View;
import android.view.ViewGroup;
import com.cv.docscanner.R;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.TextComponent;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.TextMenuComponentView;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.TextDrawModel;
/* compiled from: TextMenuComponent.java */
/* loaded from: classes2.dex */
public class p extends TextComponent {

    /* renamed from: m  reason: collision with root package name */
    private TextDrawModel f48766m;

    public p() {
        super((int) R.string.text_options, TextMenuComponentView.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n7.a
    public void C() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j A = A();
        if (A != null) {
            if (this.f48766m != null) {
                A.B(this.f49116g - 1, this.f49117h);
            } else {
                A.F(this.f49116g - 1, this.f49117h);
            }
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.TextComponent, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.StickerComponent, n7.a
    public View m(ViewGroup viewGroup, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        View m10 = super.m(viewGroup, bVar);
        TextDrawModel textDrawModel = this.f48766m;
        if (textDrawModel != null) {
            Q(textDrawModel);
            this.f14132k = f0().z();
            this.f48766m = null;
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

    public p(TextDrawModel textDrawModel) {
        super((int) R.string.text_options, TextMenuComponentView.class);
        this.f48766m = textDrawModel;
        this.f14133l = textDrawModel.isWaterMark();
    }
}
