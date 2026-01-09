package w4;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.cv.docscanner.R;
import com.cv.docscanner.collage.SheetEnum;
import com.cv.docscanner.collage.i;
import java.util.List;
import sg.b;
/* compiled from: BottomListModel.java */
/* loaded from: classes2.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, C0736a> {

    /* renamed from: a  reason: collision with root package name */
    public String f54105a;

    /* renamed from: b  reason: collision with root package name */
    public int f54106b;

    /* renamed from: c  reason: collision with root package name */
    public int f54107c;

    /* renamed from: d  reason: collision with root package name */
    public SheetEnum f54108d;

    /* renamed from: e  reason: collision with root package name */
    public int f54109e;

    /* renamed from: f  reason: collision with root package name */
    public String f54110f;

    public a(String str, int i10, int i11) {
        this.f54105a = str;
        this.f54106b = i10;
        this.f54107c = i11;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public C0736a getViewHolder(View view) {
        return new C0736a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.bottom_list_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.bottom_list_item_layout;
    }

    public a(SheetEnum sheetEnum) {
        this.f54108d = sheetEnum;
    }

    public a(int i10, String str) {
        this.f54109e = i10;
        this.f54110f = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: BottomListModel.java */
    /* renamed from: w4.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0736a extends b.f<a> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f54111b;

        /* renamed from: c  reason: collision with root package name */
        TextView f54112c;

        /* renamed from: d  reason: collision with root package name */
        RelativeLayout f54113d;

        /* renamed from: e  reason: collision with root package name */
        CardView f54114e;

        public C0736a(View view) {
            super(view);
            this.f54111b = (ImageView) view.findViewById(R.id.bottom_list__item_image);
            this.f54112c = (TextView) view.findViewById(R.id.bottom_list__item_text);
            this.f54113d = (RelativeLayout) view.findViewById(R.id.image_border);
            this.f54114e = (CardView) view.findViewById(R.id.cardview_color);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a aVar, List<Object> list) {
            int i10;
            this.f54112c.setVisibility(0);
            int i11 = aVar.f54106b;
            if (i11 != 0 && (i10 = aVar.f54107c) != 0) {
                this.f54111b.setImageBitmap(i.b(i11, i10));
                this.f54112c.setText(aVar.f54105a);
            } else if (aVar.f54108d != null) {
                TextView textView = this.f54112c;
                textView.setText(aVar.f54108d.getSheetWidth() + "x" + aVar.f54108d.getSheetHeight());
                ImageView imageView = this.f54111b;
                imageView.setImageBitmap(i.a(imageView.getContext(), aVar.f54108d.name(), 96, 96));
            } else {
                int i12 = aVar.f54109e;
                if (i12 != 0) {
                    this.f54111b.setBackgroundColor(i12);
                    this.f54114e.setRadius(20.0f);
                    this.f54112c.setText("");
                    this.f54112c.setVisibility(8);
                    if (aVar.f54110f.equals("custom")) {
                        ImageView imageView2 = this.f54111b;
                        imageView2.setImageBitmap(i.a(imageView2.getContext(), this.f54111b.getContext().getString(R.string.custom), 76, 76));
                    }
                }
            }
            if (aVar.isSelected()) {
                this.f54113d.setBackgroundColor(com.lufick.globalappsmodule.theme.b.f30219c);
                this.f54112c.setTextColor(com.lufick.globalappsmodule.theme.b.f30219c);
                return;
            }
            this.f54113d.setBackgroundColor(-16777216);
            this.f54112c.setTextColor(-1);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(a aVar) {
        }
    }
}
