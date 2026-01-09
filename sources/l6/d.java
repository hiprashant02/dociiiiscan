package l6;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import java.util.List;
import sg.b;
/* compiled from: BSDividerItem.java */
/* loaded from: classes2.dex */
public class d extends l6.a {

    /* renamed from: a  reason: collision with root package name */
    int f48283a;

    /* renamed from: b  reason: collision with root package name */
    String f48284b;

    /* renamed from: c  reason: collision with root package name */
    Integer f48285c = null;

    public d(int i10) {
        this.f48283a = i10;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    public d g(int i10) {
        this.f48285c = Integer.valueOf(i10);
        return this;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.bottomsheetbuilder_list_divider_custom;
    }

    @Override // sg.l
    public int getType() {
        return R.id.divider_layout;
    }

    public d(int i10, String str) {
        this.f48283a = i10;
        this.f48284b = str;
    }

    /* compiled from: BSDividerItem.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<d> {

        /* renamed from: b  reason: collision with root package name */
        View f48286b;

        /* renamed from: c  reason: collision with root package name */
        View f48287c;

        /* renamed from: d  reason: collision with root package name */
        TextView f48288d;

        a(View view) {
            super(view);
            this.f48286b = view.findViewById(R.id.divider_view);
            this.f48287c = view.findViewById(R.id.text_divider_layout);
            this.f48288d = (TextView) view.findViewById(R.id.divider_text);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(d dVar, List<Object> list) {
            if (TextUtils.isEmpty(dVar.f48284b)) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f48286b.getLayoutParams();
                marginLayoutParams.leftMargin = q3.c(dVar.f48283a);
                Integer num = dVar.f48285c;
                if (num != null) {
                    marginLayoutParams.topMargin = q3.c(num.intValue());
                    marginLayoutParams.bottomMargin = q3.c(dVar.f48285c.intValue());
                }
                this.f48286b.setVisibility(0);
                this.f48287c.setVisibility(8);
                return;
            }
            this.f48286b.setVisibility(8);
            this.f48287c.setVisibility(0);
            this.f48288d.setText(dVar.f48284b);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(d dVar) {
        }
    }
}
