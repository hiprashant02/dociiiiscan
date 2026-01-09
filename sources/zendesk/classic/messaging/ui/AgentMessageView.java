package zendesk.classic.messaging.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import zendesk.classic.messaging.R$color;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
import zendesk.commonui.UiUtils;
/* loaded from: classes5.dex */
public class AgentMessageView extends LinearLayout implements c0<a> {

    /* renamed from: a  reason: collision with root package name */
    private AvatarView f56307a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f56308b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f56309c;

    /* renamed from: d  reason: collision with root package name */
    private View f56310d;

    /* renamed from: e  reason: collision with root package name */
    private View f56311e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final s f56312a;

        /* renamed from: b  reason: collision with root package name */
        private final String f56313b;

        /* renamed from: c  reason: collision with root package name */
        private final String f56314c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f56315d;

        /* renamed from: e  reason: collision with root package name */
        private final zendesk.classic.messaging.ui.a f56316e;

        /* renamed from: f  reason: collision with root package name */
        private final d f56317f;

        public a(s sVar, String str, String str2, boolean z10, zendesk.classic.messaging.ui.a aVar, d dVar) {
            this.f56312a = sVar;
            this.f56313b = str;
            this.f56314c = str2;
            this.f56315d = z10;
            this.f56316e = aVar;
            this.f56317f = dVar;
        }

        zendesk.classic.messaging.ui.a a() {
            return this.f56316e;
        }

        public d b() {
            return this.f56317f;
        }

        String c() {
            return this.f56314c;
        }

        String d() {
            return this.f56313b;
        }

        s e() {
            return this.f56312a;
        }

        boolean f() {
            return this.f56315d;
        }
    }

    public AgentMessageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a() {
        setOrientation(0);
        View.inflate(getContext(), R$layout.zui_view_text_response_content, this);
        setClickable(false);
    }

    @Override // zendesk.classic.messaging.ui.c0
    /* renamed from: b */
    public void update(a aVar) {
        int i10;
        this.f56308b.setText(aVar.d());
        this.f56308b.requestLayout();
        this.f56309c.setText(aVar.c());
        View view = this.f56311e;
        if (aVar.f()) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        view.setVisibility(i10);
        aVar.b().a(aVar.a(), this.f56307a);
        aVar.e().c(this, this.f56310d, this.f56307a);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f56307a = (AvatarView) findViewById(R$id.zui_agent_message_avatar);
        this.f56308b = (TextView) findViewById(R$id.zui_agent_message_cell_text_field);
        this.f56310d = findViewById(R$id.zui_cell_status_view);
        this.f56309c = (TextView) findViewById(R$id.zui_cell_label_text_field);
        this.f56311e = findViewById(R$id.zui_cell_label_supplementary_label);
        this.f56309c.setTextColor(UiUtils.a(R$color.zui_text_color_dark_secondary, getContext()));
        this.f56308b.setTextColor(UiUtils.a(R$color.zui_text_color_dark_primary, getContext()));
    }
}
