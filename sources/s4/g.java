package s4;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.DateTimeFormatEnum;
import com.cv.lufick.common.helper.w4;
import java.util.List;
import sg.b;
/* compiled from: DateFormatAdapter.java */
/* loaded from: classes.dex */
public class g extends com.mikepenz.fastadapter.items.a<g, a> {

    /* renamed from: c  reason: collision with root package name */
    public static String f52229c = "date_time_format";

    /* renamed from: a  reason: collision with root package name */
    public DateTimeFormatEnum f52230a;

    /* renamed from: b  reason: collision with root package name */
    boolean f52231b = false;

    public g(DateTimeFormatEnum dateTimeFormatEnum) {
        this.f52230a = dateTimeFormatEnum;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    public boolean g() {
        return this.f52231b;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.date_time_format_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.format_parent;
    }

    public g h(boolean z10) {
        this.f52231b = z10;
        return this;
    }

    /* compiled from: DateFormatAdapter.java */
    /* loaded from: classes.dex */
    public class a extends b.f<g> {

        /* renamed from: b  reason: collision with root package name */
        public RadioButton f52232b;

        /* renamed from: c  reason: collision with root package name */
        public LinearLayout f52233c;

        /* renamed from: d  reason: collision with root package name */
        TextView f52234d;

        /* renamed from: e  reason: collision with root package name */
        TextView f52235e;

        public a(View view) {
            super(view);
            this.f52232b = (RadioButton) view.findViewById(R.id.radio_btn);
            this.f52234d = (TextView) view.findViewById(R.id.format_tv);
            this.f52235e = (TextView) view.findViewById(R.id.example_tv);
            this.f52233c = (LinearLayout) view.findViewById(R.id.format_parent);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(g gVar, List list) {
            StringBuilder sb2 = new StringBuilder();
            this.f52232b.setChecked(gVar.f52231b);
            this.f52234d.setText(gVar.f52230a.getName());
            sb2.append("eg. ");
            if (TextUtils.isEmpty(gVar.f52230a.getExampleFormat())) {
                sb2.append(w4.N(w4.T(), false));
            } else {
                sb2.append(gVar.f52230a.getExampleFormat());
            }
            this.f52235e.setText(sb2);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(g gVar) {
        }
    }
}
