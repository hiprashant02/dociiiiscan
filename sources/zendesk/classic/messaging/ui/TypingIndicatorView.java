package zendesk.classic.messaging.ui;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
/* loaded from: classes5.dex */
public class TypingIndicatorView extends LinearLayout implements c0<b> {

    /* renamed from: a  reason: collision with root package name */
    private AvatarView f56428a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f56429b;

    /* renamed from: c  reason: collision with root package name */
    private View f56430c;

    /* renamed from: d  reason: collision with root package name */
    private View f56431d;

    /* renamed from: e  reason: collision with root package name */
    private ImageView f56432e;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.vectordrawable.graphics.drawable.b f56433f;

    /* loaded from: classes5.dex */
    class a extends androidx.vectordrawable.graphics.drawable.b {

        /* renamed from: zendesk.classic.messaging.ui.TypingIndicatorView$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        class RunnableC0778a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Drawable f56435a;

            RunnableC0778a(Drawable drawable) {
                this.f56435a = drawable;
            }

            @Override // java.lang.Runnable
            public void run() {
                ((Animatable) this.f56435a).start();
            }
        }

        a() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void b(Drawable drawable) {
            TypingIndicatorView.this.post(new RunnableC0778a(drawable));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final s f56437a;

        /* renamed from: b  reason: collision with root package name */
        private final String f56438b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f56439c;

        /* renamed from: d  reason: collision with root package name */
        private final zendesk.classic.messaging.ui.a f56440d;

        /* renamed from: e  reason: collision with root package name */
        private final d f56441e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(s sVar, String str, boolean z10, zendesk.classic.messaging.ui.a aVar, d dVar) {
            this.f56437a = sVar;
            this.f56438b = str;
            this.f56439c = z10;
            this.f56440d = aVar;
            this.f56441e = dVar;
        }

        zendesk.classic.messaging.ui.a a() {
            return this.f56440d;
        }

        d b() {
            return this.f56441e;
        }

        String c() {
            return this.f56438b;
        }

        s d() {
            return this.f56437a;
        }

        boolean e() {
            return this.f56439c;
        }
    }

    public TypingIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f56433f = new a();
        a();
    }

    private void a() {
        setOrientation(0);
        View.inflate(getContext(), R$layout.zui_view_typing_indicator_content, this);
    }

    private void b() {
        Drawable drawable = this.f56432e.getDrawable();
        androidx.vectordrawable.graphics.drawable.c.b(drawable, this.f56433f);
        ((Animatable) drawable).start();
    }

    @Override // zendesk.classic.messaging.ui.c0
    /* renamed from: c */
    public void update(b bVar) {
        int i10;
        if (bVar.c() != null) {
            this.f56429b.setText(bVar.c());
        }
        View view = this.f56431d;
        if (bVar.e()) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        view.setVisibility(i10);
        bVar.b().a(bVar.a(), this.f56428a);
        bVar.d().c(this, this.f56430c, this.f56428a);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f56428a = (AvatarView) findViewById(R$id.zui_agent_message_avatar);
        this.f56430c = findViewById(R$id.zui_cell_status_view);
        this.f56429b = (TextView) findViewById(R$id.zui_cell_label_text_field);
        this.f56431d = findViewById(R$id.zui_cell_label_supplementary_label);
        this.f56432e = (ImageView) findViewById(R$id.zui_cell_typing_indicator_image);
        b();
    }
}
