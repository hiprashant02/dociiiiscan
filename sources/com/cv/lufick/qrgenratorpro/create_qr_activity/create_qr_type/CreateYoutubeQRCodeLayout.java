package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.cv.docscanner.R;
import com.cv.lufick.qrgenratorpro.create_qr_activity.CreateQRActivity;
import com.cv.lufick.qrgenratorpro.create_qr_activity.QRDetail;
import com.cv.lufick.qrgenratorpro.create_qr_activity.QRGeneratorLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.Validators;
/* loaded from: classes2.dex */
public class CreateYoutubeQRCodeLayout extends LinearLayout implements QRGeneratorLayout {
    CreateQRActivity createQRActivity;
    EditText qrTypeYoutubeUrl;
    CardView qrYoutube;
    String youtubeUrl;

    public CreateYoutubeQRCodeLayout(Context context) {
        super(context);
    }

    private void addListenerToViews(View view) {
        this.qrYoutube.setOnClickListener(new q0(this));
        this.qrTypeYoutubeUrl.addTextChangedListener(new AnonymousClass1());
        this.qrTypeYoutubeUrl.setOnFocusChangeListener(new r0(this, view));
    }

    private void initializeViews(View view) {
        this.qrTypeYoutubeUrl = (EditText) view.findViewById(R.id.qr_youtube_type_url);
        this.qrYoutube = (CardView) view.findViewById(R.id.qr_youtube);
        this.createQRActivity.inVisible();
    }

    public /* synthetic */ void lambda$addListenerToViews$0(View view) {
        this.qrYoutube.requestFocus();
        ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).toggleSoftInput(2, 0);
    }

    public /* synthetic */ void lambda$addListenerToViews$1(View view, View view2, boolean z10) {
        if (!z10) {
            ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // com.cv.lufick.qrgenratorpro.create_qr_activity.QRGeneratorLayout
    public QRDetail createQr() {
        if (validateYoutubeUrl().booleanValue()) {
            return new QRDetail("url:http://" + this.youtubeUrl, "YouTube", this.youtubeUrl);
        }
        return null;
    }

    Boolean validateYoutubeUrl() {
        boolean z10;
        String trim = this.qrTypeYoutubeUrl.getText().toString().trim();
        this.youtubeUrl = trim;
        if (!trim.isEmpty()) {
            if (Validators.isBasicallyValidURI(this.youtubeUrl) && (this.youtubeUrl.contains("youtu.be") || this.youtubeUrl.contains("youtube.com"))) {
                z10 = true;
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
        return Boolean.FALSE;
    }

    public CreateYoutubeQRCodeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CreateYoutubeQRCodeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public CreateYoutubeQRCodeLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.createQRActivity = (CreateQRActivity) context;
        View inflate = View.inflate(context, R.layout.create_youtube_qr_layout, this);
        initializeViews(inflate);
        addListenerToViews(inflate);
    }

    /* renamed from: com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateYoutubeQRCodeLayout$1 */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 implements TextWatcher {
        AnonymousClass1() {
            CreateYoutubeQRCodeLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CreateYoutubeQRCodeLayout.this.createQRActivity.inVisible();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (CreateYoutubeQRCodeLayout.this.validateYoutubeUrl().booleanValue()) {
                CreateYoutubeQRCodeLayout.this.createQRActivity.visible();
            } else {
                CreateYoutubeQRCodeLayout.this.createQRActivity.inVisible();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }
}
