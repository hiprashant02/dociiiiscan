package bg;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lufick.globalappsmodule.R$id;
import com.lufick.globalappsmodule.R$layout;
import java.util.List;
import sg.b;
/* compiled from: UserCommentBean.java */
/* loaded from: classes4.dex */
public class j extends com.mikepenz.fastadapter.items.a<j, a> {

    /* renamed from: a  reason: collision with root package name */
    String f7684a;

    /* renamed from: b  reason: collision with root package name */
    String f7685b;

    /* renamed from: c  reason: collision with root package name */
    String f7686c;

    /* renamed from: d  reason: collision with root package name */
    String f7687d;

    public j(String str, String str2, String str3, String str4) {
        this.f7684a = str;
        this.f7685b = str2;
        this.f7686c = str3;
        this.f7687d = str4;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R$layout.inflate_user_comment_layout;
    }

    @Override // sg.l
    public int getType() {
        return R$id.parent_layout;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: UserCommentBean.java */
    /* loaded from: classes4.dex */
    public static class a extends b.f<j> {

        /* renamed from: b  reason: collision with root package name */
        TextView f7688b;

        /* renamed from: c  reason: collision with root package name */
        TextView f7689c;

        /* renamed from: d  reason: collision with root package name */
        TextView f7690d;

        /* renamed from: e  reason: collision with root package name */
        ImageView f7691e;

        public a(View view) {
            super(view);
            this.f7688b = (TextView) view.findViewById(R$id.name_txt);
            this.f7689c = (TextView) view.findViewById(R$id.date_txt);
            this.f7690d = (TextView) view.findViewById(R$id.comment_txt);
            this.f7691e = (ImageView) view.findViewById(R$id.user_img);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(j jVar, List<Object> list) {
            this.f7688b.setText(jVar.f7684a);
            this.f7689c.setText(jVar.f7685b);
            this.f7690d.setText(jVar.f7686c);
            com.bumptech.glide.b.u(this.f7691e.getContext()).u(jVar.f7687d).I0(this.f7691e);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(j jVar) {
        }
    }
}
