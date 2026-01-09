package i7;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.StickerSettingsOptionEnum;
import java.util.List;
import sg.b;
/* compiled from: StickerSettingsModel.java */
/* loaded from: classes2.dex */
public class o extends com.mikepenz.fastadapter.items.a<o, a> {

    /* renamed from: a  reason: collision with root package name */
    public final StickerSettingsOptionEnum f44974a;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: StickerSettingsModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<o> {

        /* renamed from: b  reason: collision with root package name */
        TextView f44975b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f44976c;

        public a(View view) {
            super(view);
            this.f44975b = (TextView) view.findViewById(R.id.label);
            this.f44976c = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(o oVar, List<Object> list) {
            this.f44975b.setText(oVar.f44974a.getName());
            this.f44976c.setImageDrawable(k2.i(oVar.f44974a.getIcon()));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(o oVar) {
            this.f44975b.setText((CharSequence) null);
        }
    }

    public o(StickerSettingsOptionEnum stickerSettingsOptionEnum) {
        this.f44974a = stickerSettingsOptionEnum;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_component_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.contentHolder;
    }
}
