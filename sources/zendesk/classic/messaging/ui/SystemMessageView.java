package zendesk.classic.messaging.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
/* loaded from: classes5.dex */
public class SystemMessageView extends LinearLayout implements c0<a> {

    /* renamed from: a  reason: collision with root package name */
    private TextView f56425a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f56426a;

        /* renamed from: b  reason: collision with root package name */
        private final s f56427b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(s sVar, String str) {
            this.f56427b = sVar;
            this.f56426a = str;
        }

        public String b() {
            return this.f56426a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            String str = this.f56426a;
            if (str == null ? aVar.f56426a != null : !str.equals(aVar.f56426a)) {
                return false;
            }
            s sVar = this.f56427b;
            s sVar2 = aVar.f56427b;
            if (sVar != null) {
                return sVar.equals(sVar2);
            }
            if (sVar2 == null) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i10;
            String str = this.f56426a;
            int i11 = 0;
            if (str != null) {
                i10 = str.hashCode();
            } else {
                i10 = 0;
            }
            int i12 = i10 * 31;
            s sVar = this.f56427b;
            if (sVar != null) {
                i11 = sVar.hashCode();
            }
            return i12 + i11;
        }
    }

    public SystemMessageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a() {
        setOrientation(1);
        View.inflate(getContext(), R$layout.zui_view_system_message, this);
        this.f56425a = (TextView) findViewById(R$id.zui_system_message_text);
    }

    @Override // zendesk.classic.messaging.ui.c0
    /* renamed from: b */
    public void update(a aVar) {
        aVar.f56427b.a(this);
        this.f56425a.setText(aVar.b());
    }
}
