package zendesk.classic.messaging.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import zendesk.classic.messaging.MessagingItem;
import zendesk.classic.messaging.R$color;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
import zendesk.commonui.UiUtils;
/* loaded from: classes5.dex */
public class EndUserMessageView extends LinearLayout implements c0<j> {

    /* renamed from: a  reason: collision with root package name */
    private TextView f56363a;

    /* renamed from: b  reason: collision with root package name */
    private MessageStatusView f56364b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f56365c;

    /* renamed from: d  reason: collision with root package name */
    private int f56366d;

    /* renamed from: e  reason: collision with root package name */
    private int f56367e;

    public EndUserMessageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a() {
        setOrientation(1);
        setGravity(8388693);
        View.inflate(getContext(), R$layout.zui_view_end_user_message_cell_content, this);
    }

    @Override // zendesk.classic.messaging.ui.c0
    /* renamed from: b */
    public void update(j jVar) {
        int i10;
        boolean z10;
        e0.i(jVar, this);
        e0.l(jVar, this);
        e0.k(jVar, this.f56365c, getContext());
        e0.h(jVar, this.f56363a);
        MessagingItem.Query.Status d10 = jVar.d();
        TextView textView = this.f56363a;
        if (e0.f(jVar)) {
            i10 = this.f56367e;
        } else {
            i10 = this.f56366d;
        }
        textView.setTextColor(i10);
        this.f56363a.setText(jVar.e());
        TextView textView2 = this.f56363a;
        if (d10 == MessagingItem.Query.Status.DELIVERED) {
            z10 = true;
        } else {
            z10 = false;
        }
        textView2.setTextIsSelectable(z10);
        this.f56363a.requestLayout();
        this.f56364b.setStatus(d10);
        jVar.c().b(this, this.f56364b);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f56363a = (TextView) findViewById(R$id.zui_end_user_message_cell_text_field);
        this.f56364b = (MessageStatusView) findViewById(R$id.zui_cell_status_view);
        this.f56365c = (TextView) findViewById(R$id.zui_cell_label_message);
        Context context = getContext();
        this.f56367e = UiUtils.a(R$color.zui_text_color_dark_primary, context);
        this.f56366d = UiUtils.a(R$color.zui_text_color_light_primary, context);
    }
}
