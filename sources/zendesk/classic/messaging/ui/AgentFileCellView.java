package zendesk.classic.messaging.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import zendesk.classic.messaging.R$attr;
import zendesk.classic.messaging.R$color;
import zendesk.classic.messaging.R$drawable;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
import zendesk.commonui.UiUtils;
/* loaded from: classes5.dex */
public class AgentFileCellView extends LinearLayout implements c0<b> {

    /* renamed from: a  reason: collision with root package name */
    private AvatarView f56276a;

    /* renamed from: b  reason: collision with root package name */
    private LinearLayout f56277b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f56278c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f56279d;

    /* renamed from: e  reason: collision with root package name */
    private ImageView f56280e;

    /* renamed from: f  reason: collision with root package name */
    private TextView f56281f;

    /* renamed from: g  reason: collision with root package name */
    private View f56282g;

    /* renamed from: h  reason: collision with root package name */
    private View f56283h;

    /* renamed from: i  reason: collision with root package name */
    private Drawable f56284i;

    /* loaded from: classes5.dex */
    class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f56285a;

        a(b bVar) {
            this.f56285a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f56285a.a();
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final s f56287a;

        /* renamed from: b  reason: collision with root package name */
        private final String f56288b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f56289c;

        /* renamed from: d  reason: collision with root package name */
        private final zendesk.classic.messaging.ui.a f56290d;

        /* renamed from: e  reason: collision with root package name */
        private final d f56291e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(hp.b bVar, s sVar, String str, boolean z10, zendesk.classic.messaging.ui.a aVar, d dVar) {
            this.f56287a = sVar;
            this.f56288b = str;
            this.f56289c = z10;
            this.f56290d = aVar;
            this.f56291e = dVar;
        }

        public hp.b a() {
            return null;
        }

        String b() {
            return this.f56288b;
        }

        s c() {
            return this.f56287a;
        }

        boolean d() {
            return this.f56289c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (d() != bVar.d()) {
                return false;
            }
            a();
            bVar.a();
            if (c() == null ? bVar.c() != null : !c().equals(bVar.c())) {
                return false;
            }
            if (b() == null ? bVar.b() != null : !b().equals(bVar.b())) {
                return false;
            }
            zendesk.classic.messaging.ui.a aVar = this.f56290d;
            zendesk.classic.messaging.ui.a aVar2 = bVar.f56290d;
            if (aVar != null) {
                return aVar.equals(aVar2);
            }
            if (aVar2 == null) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i10;
            int i11;
            a();
            int i12 = 0;
            if (c() != null) {
                i10 = c().hashCode();
            } else {
                i10 = 0;
            }
            int i13 = (i10 + 0) * 31;
            if (b() != null) {
                i11 = b().hashCode();
            } else {
                i11 = 0;
            }
            int i14 = (((i13 + i11) * 31) + (d() ? 1 : 0)) * 31;
            zendesk.classic.messaging.ui.a aVar = this.f56290d;
            if (aVar != null) {
                i12 = aVar.hashCode();
            }
            return i14 + i12;
        }
    }

    public AgentFileCellView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a() {
        setOrientation(0);
        View.inflate(getContext(), R$layout.zui_view_agent_file_cell_content, this);
    }

    private void setBubbleClickListeners(b bVar) {
        this.f56277b.setOnClickListener(new a(bVar));
    }

    @Override // zendesk.classic.messaging.ui.c0
    /* renamed from: b */
    public void update(b bVar) {
        bVar.a();
        throw null;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f56276a = (AvatarView) findViewById(R$id.zui_agent_message_avatar);
        this.f56277b = (LinearLayout) findViewById(R$id.zui_cell_file_container);
        this.f56278c = (TextView) findViewById(R$id.zui_file_cell_name);
        this.f56279d = (TextView) findViewById(R$id.zui_cell_file_description);
        this.f56280e = (ImageView) findViewById(R$id.zui_cell_file_app_icon);
        this.f56282g = findViewById(R$id.zui_cell_status_view);
        this.f56281f = (TextView) findViewById(R$id.zui_cell_label_text_field);
        this.f56283h = findViewById(R$id.zui_cell_label_supplementary_label);
        this.f56284i = androidx.core.content.b.getDrawable(getContext(), R$drawable.zui_ic_insert_drive_file);
        UiUtils.b(UiUtils.c(R$attr.colorPrimary, getContext(), R$color.zui_color_primary), this.f56284i, this.f56280e);
    }
}
