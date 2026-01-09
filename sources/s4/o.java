package s4;

import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.misc.ExportModeEnum;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import sg.b;
/* compiled from: PdfQualityDialogModel.java */
/* loaded from: classes.dex */
public class o extends com.mikepenz.fastadapter.items.a<o, a> {

    /* renamed from: a  reason: collision with root package name */
    public ExportModeEnum f52255a;

    public o(ExportModeEnum exportModeEnum) {
        this.f52255a = exportModeEnum;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pdf_quality_dialog_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.quality_dialog_parent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: PdfQualityDialogModel.java */
    /* loaded from: classes.dex */
    public static class a extends b.f<o> {

        /* renamed from: b  reason: collision with root package name */
        TextView f52256b;

        /* renamed from: c  reason: collision with root package name */
        MaterialCardView f52257c;

        public a(View view) {
            super(view);
            this.f52256b = (TextView) view.findViewById(R.id.quality_text);
            this.f52257c = (MaterialCardView) view.findViewById(R.id.button_card);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(o oVar, List<Object> list) {
            this.f52256b.setText(oVar.f52255a.getName());
            if (oVar.isSelected()) {
                this.f52257c.setStrokeColor(com.lufick.globalappsmodule.theme.b.f());
                this.f52257c.setStrokeWidth(3);
                return;
            }
            this.f52257c.setStrokeColor(-7829368);
            this.f52257c.setStrokeWidth(1);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(o oVar) {
        }
    }
}
