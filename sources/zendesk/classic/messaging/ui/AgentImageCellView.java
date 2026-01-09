package zendesk.classic.messaging.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.squareup.picasso.Picasso;
import zendesk.classic.messaging.R$dimen;
import zendesk.classic.messaging.R$drawable;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
/* loaded from: classes5.dex */
public class AgentImageCellView extends LinearLayout implements c0<b> {

    /* renamed from: a  reason: collision with root package name */
    private final Drawable f56292a;

    /* renamed from: b  reason: collision with root package name */
    private AvatarView f56293b;

    /* renamed from: c  reason: collision with root package name */
    private ImageView f56294c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f56295d;

    /* renamed from: e  reason: collision with root package name */
    private View f56296e;

    /* renamed from: f  reason: collision with root package name */
    private View f56297f;

    /* renamed from: g  reason: collision with root package name */
    private int f56298g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f56299a;

        a(b bVar) {
            this.f56299a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f56299a.a();
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Picasso f56301a;

        /* renamed from: b  reason: collision with root package name */
        private final s f56302b;

        /* renamed from: c  reason: collision with root package name */
        private final String f56303c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f56304d;

        /* renamed from: e  reason: collision with root package name */
        private final zendesk.classic.messaging.ui.a f56305e;

        /* renamed from: f  reason: collision with root package name */
        private final d f56306f;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(Picasso picasso, s sVar, hp.b bVar, String str, boolean z10, zendesk.classic.messaging.ui.a aVar, d dVar) {
            this.f56301a = picasso;
            this.f56302b = sVar;
            this.f56303c = str;
            this.f56304d = z10;
            this.f56305e = aVar;
            this.f56306f = dVar;
        }

        public hp.b a() {
            return null;
        }

        zendesk.classic.messaging.ui.a b() {
            return this.f56305e;
        }

        d c() {
            return this.f56306f;
        }

        String d() {
            return this.f56303c;
        }

        Picasso e() {
            return this.f56301a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (g() != bVar.g()) {
                return false;
            }
            if (e() == null ? bVar.e() != null : !e().equals(bVar.e())) {
                return false;
            }
            if (f() == null ? bVar.f() != null : !f().equals(bVar.f())) {
                return false;
            }
            if (d() == null ? bVar.d() != null : !d().equals(bVar.d())) {
                return false;
            }
            a();
            bVar.a();
            if (b() != null) {
                return b().equals(bVar.b());
            }
            if (bVar.b() == null) {
                return true;
            }
            return false;
        }

        s f() {
            return this.f56302b;
        }

        boolean g() {
            return this.f56304d;
        }

        public int hashCode() {
            int i10;
            int i11;
            int i12;
            int i13 = 0;
            if (e() != null) {
                i10 = e().hashCode();
            } else {
                i10 = 0;
            }
            int i14 = i10 * 31;
            if (f() != null) {
                i11 = f().hashCode();
            } else {
                i11 = 0;
            }
            int i15 = (i14 + i11) * 31;
            if (d() != null) {
                i12 = d().hashCode();
            } else {
                i12 = 0;
            }
            a();
            int i16 = (((((i15 + i12) * 31) + (g() ? 1 : 0)) * 31) + 0) * 31;
            if (b() != null) {
                i13 = b().hashCode();
            }
            return i16 + i13;
        }
    }

    public AgentImageCellView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f56292a = androidx.core.content.b.getDrawable(getContext(), R$drawable.zui_background_agent_cell);
        a();
    }

    private void a() {
        setOrientation(0);
        View.inflate(getContext(), R$layout.zui_view_agent_image_cell_content, this);
        this.f56298g = getResources().getDimensionPixelSize(R$dimen.zui_cell_bubble_corner_radius);
    }

    private void b(b bVar) {
        bVar.e();
        bVar.a();
        throw null;
    }

    @Override // zendesk.classic.messaging.ui.c0
    /* renamed from: c */
    public void update(b bVar) {
        int i10;
        b(bVar);
        this.f56295d.setText(bVar.d());
        View view = this.f56297f;
        if (bVar.g()) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        view.setVisibility(i10);
        this.f56294c.setOnClickListener(new a(bVar));
        bVar.c().a(bVar.b(), this.f56293b);
        bVar.f().c(this, this.f56296e, this.f56293b);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f56293b = (AvatarView) findViewById(R$id.zui_agent_message_avatar);
        this.f56294c = (ImageView) findViewById(R$id.zui_image_cell_image);
        this.f56296e = findViewById(R$id.zui_cell_status_view);
        this.f56295d = (TextView) findViewById(R$id.zui_cell_label_text_field);
        this.f56297f = findViewById(R$id.zui_cell_label_supplementary_label);
    }
}
