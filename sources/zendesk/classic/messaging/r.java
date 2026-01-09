package zendesk.classic.messaging;

import android.app.Dialog;
import android.text.Editable;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import zendesk.classic.messaging.DialogContent;
import zendesk.classic.messaging.d;
/* compiled from: MessagingDialog.java */
/* loaded from: classes5.dex */
class r implements androidx.lifecycle.u<DialogContent> {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.appcompat.app.d f56233a;

    /* renamed from: b  reason: collision with root package name */
    private final x f56234b;

    /* renamed from: c  reason: collision with root package name */
    private final ip.a f56235c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessagingDialog.java */
    /* loaded from: classes5.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f56236a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ DialogContent f56237b;

        a(Dialog dialog, DialogContent dialogContent) {
            this.f56236a = dialog;
            this.f56237b = dialogContent;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f56236a.dismiss();
            r.this.f56234b.a(new d.f.a(r.this.f56235c.a(), this.f56237b.a(), false).a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessagingDialog.java */
    /* loaded from: classes5.dex */
    public class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DialogContent f56239a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Dialog f56240b;

        b(DialogContent dialogContent, Dialog dialog) {
            this.f56239a = dialogContent;
            this.f56240b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            r.this.f56234b.a(new d.f.a(r.this.f56235c.a(), this.f56239a.a(), true).a());
            this.f56240b.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessagingDialog.java */
    /* loaded from: classes5.dex */
    public class c implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextInputEditText f56242a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ DialogContent f56243b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Dialog f56244c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TextInputLayout f56245d;

        c(TextInputEditText textInputEditText, DialogContent dialogContent, Dialog dialog, TextInputLayout textInputLayout) {
            this.f56242a = textInputEditText;
            this.f56243b = dialogContent;
            this.f56244c = dialog;
            this.f56245d = textInputLayout;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Editable text = this.f56242a.getText();
            if (text != null && Patterns.EMAIL_ADDRESS.matcher(text.toString()).matches()) {
                r.this.f56234b.a(new d.f.a(r.this.f56235c.a(), this.f56243b.a(), true).b(this.f56242a.getText().toString()).c(this.f56243b.d()).a());
                this.f56244c.dismiss();
                return;
            }
            this.f56245d.setError(r.this.f56233a.getString(R$string.zui_dialog_email_error));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessagingDialog.java */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f56247a;

        static {
            int[] iArr = new int[DialogContent.Config.values().length];
            f56247a = iArr;
            try {
                iArr[DialogContent.Config.TRANSCRIPT_PROMPT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56247a[DialogContent.Config.TRANSCRIPT_EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public r(androidx.appcompat.app.d dVar, x xVar, ip.a aVar) {
        this.f56233a = dVar;
        this.f56234b = xVar;
        this.f56235c = aVar;
    }

    @Override // androidx.lifecycle.u
    /* renamed from: e */
    public void a(DialogContent dialogContent) {
        if (dialogContent != null) {
            Dialog dialog = new Dialog(this.f56233a);
            dialog.setContentView(R$layout.zui_messaging_dialog);
            Button button = (Button) dialog.findViewById(R$id.zui_dialog_positive_button);
            Button button2 = (Button) dialog.findViewById(R$id.zui_dialog_negative_button);
            TextInputEditText textInputEditText = (TextInputEditText) dialog.findViewById(R$id.zui_dialog_input);
            TextInputLayout textInputLayout = (TextInputLayout) dialog.findViewById(R$id.zui_dialog_input_layout);
            button2.setOnClickListener(new a(dialog, dialogContent));
            dialog.setTitle(dialogContent.c());
            ((TextView) dialog.findViewById(R$id.zui_dialog_message)).setText(dialogContent.b());
            ((TextView) dialog.findViewById(R$id.zui_dialog_title)).setText(dialogContent.c());
            button2.setText(R$string.zui_button_label_no);
            button.setText(R$string.zui_button_label_yes);
            int i10 = d.f56247a[dialogContent.a().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    textInputLayout.setVisibility(0);
                    button2.setText(17039360);
                    button.setText(R$string.zui_label_send);
                    textInputLayout.setHint(this.f56233a.getString(R$string.zui_dialog_email_hint));
                    button.setOnClickListener(new c(textInputEditText, dialogContent, dialog, textInputLayout));
                }
            } else {
                button.setOnClickListener(new b(dialogContent, dialog));
            }
            dialog.show();
        }
    }
}
