package zendesk.classic.messaging.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import zendesk.classic.messaging.R$drawable;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
/* loaded from: classes5.dex */
public class ActionOptionsView extends LinearLayout implements c0<b> {

    /* renamed from: a  reason: collision with root package name */
    private AvatarView f56260a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f56261b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f56262c;

    /* renamed from: d  reason: collision with root package name */
    private View f56263d;

    /* renamed from: e  reason: collision with root package name */
    private View f56264e;

    /* renamed from: f  reason: collision with root package name */
    private ViewGroup f56265f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f56266a;

        /* renamed from: b  reason: collision with root package name */
        private final View.OnClickListener f56267b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(String str, View.OnClickListener onClickListener) {
            this.f56266a = str;
            this.f56267b = onClickListener;
        }

        String a() {
            return this.f56266a;
        }

        View.OnClickListener b() {
            return this.f56267b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f56268a;

        /* renamed from: b  reason: collision with root package name */
        private final String f56269b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f56270c;

        /* renamed from: d  reason: collision with root package name */
        private final s f56271d;

        /* renamed from: e  reason: collision with root package name */
        private final List<a> f56272e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f56273f;

        /* renamed from: g  reason: collision with root package name */
        private final zendesk.classic.messaging.ui.a f56274g;

        /* renamed from: h  reason: collision with root package name */
        private final d f56275h;

        public b(String str, String str2, boolean z10, s sVar, List<a> list, boolean z11, zendesk.classic.messaging.ui.a aVar, d dVar) {
            this.f56268a = str;
            this.f56269b = str2;
            this.f56270c = z10;
            this.f56271d = sVar;
            this.f56272e = list;
            this.f56273f = z11;
            this.f56274g = aVar;
            this.f56275h = dVar;
        }

        List<a> a() {
            return this.f56272e;
        }

        zendesk.classic.messaging.ui.a b() {
            return this.f56274g;
        }

        public d c() {
            return this.f56275h;
        }

        String d() {
            return this.f56268a;
        }

        String e() {
            return this.f56269b;
        }

        s f() {
            return this.f56271d;
        }

        boolean g() {
            return this.f56270c;
        }

        boolean h() {
            return this.f56273f;
        }
    }

    public ActionOptionsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a() {
        setOrientation(0);
        View.inflate(getContext(), R$layout.zui_view_action_options_content, this);
        this.f56260a = (AvatarView) findViewById(R$id.zui_agent_message_avatar);
        this.f56261b = (TextView) findViewById(R$id.zui_answer_bot_action_options_header);
        this.f56263d = findViewById(R$id.zui_cell_status_view);
        this.f56262c = (TextView) findViewById(R$id.zui_cell_label_text_field);
        this.f56264e = findViewById(R$id.zui_cell_label_supplementary_label);
        this.f56265f = (ViewGroup) findViewById(R$id.zui_cell_action_options_container);
    }

    private void c(List<a> list, boolean z10) {
        this.f56265f.removeAllViews();
        this.f56265f.addView(this.f56261b);
        LayoutInflater from = LayoutInflater.from(getContext());
        for (a aVar : list) {
            View inflate = from.inflate(R$layout.zui_view_action_option, this.f56265f, false);
            ((TextView) inflate.findViewById(R$id.zui_action_option_name)).setText(aVar.a());
            inflate.setOnClickListener(aVar.b());
            if (list.indexOf(aVar) == list.size() - 1) {
                inflate.setBackgroundResource(R$drawable.zui_background_cell_options_footer);
            }
            inflate.setEnabled(z10);
            this.f56265f.addView(inflate);
        }
    }

    @Override // zendesk.classic.messaging.ui.c0
    /* renamed from: b */
    public void update(b bVar) {
        int i10;
        this.f56261b.setText(bVar.d());
        this.f56262c.setText(bVar.e());
        View view = this.f56264e;
        if (bVar.g()) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        view.setVisibility(i10);
        c(bVar.a(), bVar.h());
        bVar.c().a(bVar.b(), this.f56260a);
        bVar.f().c(this, this.f56263d, this.f56260a);
    }
}
