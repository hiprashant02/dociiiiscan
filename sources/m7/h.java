package m7;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.DocColorState;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.List;
import sg.b;
/* compiled from: DocColorComponent.java */
/* loaded from: classes2.dex */
public class h extends n7.a {

    /* renamed from: i  reason: collision with root package name */
    DocColorState f48754i;

    public h(int i10, dh.c cVar) {
        super(i10, N(), com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.o.class);
    }

    public static dh.c N() {
        return new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon3.cmd_set_left_center).D(3).k(com.lufick.globalappsmodule.theme.b.f30219c).L(32);
    }

    public DocColorState O() {
        return this.f48754i;
    }

    @Override // i7.a, sg.l
    public int getLayoutRes() {
        return R.layout.pes_doc_filter_component_item;
    }

    @Override // i7.a, sg.l
    public int getType() {
        return R.id.docFilterContainer;
    }

    @Override // i7.a, com.mikepenz.fastadapter.items.a
    /* renamed from: j */
    public b.f getViewHolder(View view) {
        return new a(view);
    }

    @Override // n7.a
    public View m(ViewGroup viewGroup, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        View m10 = super.m(viewGroup, bVar);
        this.f48754i = (DocColorState) B().g(DocColorState.class);
        return m10;
    }

    @Override // n7.a
    public void n(boolean z10) {
        super.n(z10);
        if (!z10) {
            this.f48754i.saveToDefaultValue(DocColorState.DOC_COLOR_STATE_KEY);
        }
    }

    @Override // n7.a
    protected int p() {
        return 1;
    }

    @Override // n7.a
    protected Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>[] z() {
        return new Class[]{DocColorState.class};
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: DocColorComponent.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<h> {

        /* renamed from: b  reason: collision with root package name */
        private final TextView f48755b;

        /* renamed from: c  reason: collision with root package name */
        private final ImageView f48756c;

        public a(View view) {
            super(view);
            this.f48755b = (TextView) view.findViewById(R.id.label);
            this.f48756c = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(h hVar, List<Object> list) {
            this.f48755b.setText(hVar.i());
            this.f48756c.setImageDrawable(hVar.h());
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(h hVar) {
        }
    }
}
