package zendesk.classic.messaging.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import zendesk.classic.messaging.R$drawable;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
import zendesk.classic.messaging.R$string;
/* loaded from: classes5.dex */
public class ArticlesResponseView extends LinearLayout implements c0<c> {

    /* renamed from: a  reason: collision with root package name */
    private AvatarView f56318a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f56319b;

    /* renamed from: c  reason: collision with root package name */
    private View f56320c;

    /* renamed from: d  reason: collision with root package name */
    private View f56321d;

    /* renamed from: e  reason: collision with root package name */
    private View f56322e;

    /* renamed from: f  reason: collision with root package name */
    private TextView f56323f;

    /* renamed from: g  reason: collision with root package name */
    private View f56324g;

    /* renamed from: h  reason: collision with root package name */
    private View f56325h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f56326a;

        a(b bVar) {
            this.f56326a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f56326a.a().a(ArticlesResponseView.this.getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f56328a;

        /* renamed from: b  reason: collision with root package name */
        private final String f56329b;

        /* renamed from: c  reason: collision with root package name */
        private final x f56330c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(String str, String str2, x xVar) {
            this.f56328a = str;
            this.f56329b = str2;
            this.f56330c = xVar;
        }

        x a() {
            return this.f56330c;
        }

        String b() {
            return this.f56329b;
        }

        String c() {
            return this.f56328a;
        }
    }

    /* loaded from: classes5.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final String f56331a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f56332b;

        /* renamed from: c  reason: collision with root package name */
        private final s f56333c;

        /* renamed from: d  reason: collision with root package name */
        private final List<b> f56334d;

        /* renamed from: e  reason: collision with root package name */
        private final zendesk.classic.messaging.ui.a f56335e;

        /* renamed from: f  reason: collision with root package name */
        private final d f56336f;

        public c(String str, boolean z10, s sVar, List<b> list, zendesk.classic.messaging.ui.a aVar, d dVar) {
            this.f56331a = str;
            this.f56332b = z10;
            this.f56333c = sVar;
            this.f56334d = list;
            this.f56335e = aVar;
            this.f56336f = dVar;
        }

        List<b> a() {
            return this.f56334d;
        }

        zendesk.classic.messaging.ui.a b() {
            return this.f56335e;
        }

        public d c() {
            return this.f56336f;
        }

        b d() {
            if (this.f56334d.size() >= 1) {
                return this.f56334d.get(0);
            }
            return null;
        }

        int e() {
            if (this.f56334d.size() == 1) {
                return R$string.zui_cell_text_suggested_article_header;
            }
            return R$string.zui_cell_text_suggested_articles_header;
        }

        String f() {
            return this.f56331a;
        }

        s g() {
            return this.f56333c;
        }

        b h() {
            if (this.f56334d.size() >= 2) {
                return this.f56334d.get(1);
            }
            return null;
        }

        b i() {
            if (this.f56334d.size() >= 3) {
                return this.f56334d.get(2);
            }
            return null;
        }

        boolean j() {
            return this.f56332b;
        }
    }

    public ArticlesResponseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    private void a(b bVar, View view) {
        int i10;
        if (bVar != null) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        view.setVisibility(i10);
        if (bVar == null) {
            return;
        }
        a aVar = new a(bVar);
        ((TextView) view.findViewById(R$id.zui_article_title)).setText(bVar.c());
        ((TextView) view.findViewById(R$id.zui_article_snippet)).setText(bVar.b());
        view.setOnClickListener(aVar);
    }

    private void b() {
        setOrientation(0);
        View.inflate(getContext(), R$layout.zui_view_articles_response_content, this);
    }

    private void setSuggestionBackgrounds(List<b> list) {
        ArrayList<View> arrayList = new ArrayList(Arrays.asList(this.f56320c, this.f56321d, this.f56322e));
        for (View view : arrayList) {
            if (arrayList.indexOf(view) == list.size() - 1) {
                view.setBackgroundResource(R$drawable.zui_background_cell_options_footer);
            } else {
                view.setBackgroundResource(R$drawable.zui_background_cell_options_content);
            }
        }
    }

    @Override // zendesk.classic.messaging.ui.c0
    /* renamed from: c */
    public void update(c cVar) {
        int i10;
        this.f56323f.setText(cVar.f());
        View view = this.f56325h;
        if (cVar.j()) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        view.setVisibility(i10);
        cVar.c().a(cVar.b(), this.f56318a);
        cVar.g().c(this, this.f56324g, this.f56318a);
        this.f56319b.setText(cVar.e());
        a(cVar.d(), this.f56320c);
        a(cVar.h(), this.f56321d);
        a(cVar.i(), this.f56322e);
        setSuggestionBackgrounds(cVar.a());
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f56318a = (AvatarView) findViewById(R$id.zui_agent_message_avatar);
        this.f56319b = (TextView) findViewById(R$id.zui_header_article_suggestions);
        this.f56320c = findViewById(R$id.zui_first_article_suggestion);
        this.f56321d = findViewById(R$id.zui_second_article_suggestion);
        this.f56322e = findViewById(R$id.zui_third_article_suggestion);
        this.f56323f = (TextView) findViewById(R$id.zui_cell_label_text_field);
        this.f56325h = findViewById(R$id.zui_cell_label_supplementary_label);
        this.f56324g = findViewById(R$id.zui_cell_status_view);
    }
}
