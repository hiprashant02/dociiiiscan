package i7;

import android.view.View;
import android.widget.ImageView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.RedoUndoEnum;
import java.util.List;
import sg.b;
/* compiled from: HistoryStateOptionModel.java */
/* loaded from: classes2.dex */
public class k extends com.mikepenz.fastadapter.items.a<k, a> {

    /* renamed from: a  reason: collision with root package name */
    public final RedoUndoEnum f44961a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f44962b;

    public k(RedoUndoEnum redoUndoEnum, boolean z10) {
        this.f44961a = redoUndoEnum;
        this.f44962b = z10;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: g */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_list_item_quick_option;
    }

    @Override // sg.l
    public int getType() {
        return R.id.contentHolder;
    }

    public void h(boolean z10) {
        this.f44962b = z10;
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.l
    public boolean isSelectable() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: HistoryStateOptionModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<k> {

        /* renamed from: b  reason: collision with root package name */
        public ImageView f44963b;

        public a(View view) {
            super(view);
            this.f44963b = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(k kVar, List<Object> list) {
            dh.c i10 = k2.i(kVar.f44961a.getIcon());
            if (kVar.f44962b) {
                i10.k(-1);
            } else {
                i10.k(androidx.core.content.b.getColor(com.cv.lufick.common.helper.c.d(), R.color.gray_color));
            }
            this.f44963b.setImageDrawable(i10);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(k kVar) {
        }
    }
}
