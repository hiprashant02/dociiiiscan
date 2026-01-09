package zendesk.classic.messaging.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
import zendesk.classic.messaging.R$attr;
import zendesk.classic.messaging.R$color;
import zendesk.classic.messaging.R$dimen;
import zendesk.classic.messaging.R$drawable;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
import zendesk.commonui.UiUtils;
/* loaded from: classes5.dex */
public class InputBox extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private FrameLayout f56368a;

    /* renamed from: b  reason: collision with root package name */
    private EditText f56369b;

    /* renamed from: c  reason: collision with root package name */
    private AttachmentsIndicator f56370c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f56371d;

    /* renamed from: e  reason: collision with root package name */
    private f f56372e;

    /* renamed from: f  reason: collision with root package name */
    private TextWatcher f56373f;

    /* renamed from: g  reason: collision with root package name */
    private View.OnClickListener f56374g;

    /* renamed from: h  reason: collision with root package name */
    private final List<View.OnClickListener> f56375h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InputBox.this.f56369b.requestFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) InputBox.this.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.toggleSoftInput(2, 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (InputBox.this.f56374g != null) {
                InputBox.this.f56374g.onClick(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (InputBox.this.f56372e != null && InputBox.this.f56372e.a(InputBox.this.f56369b.getText().toString().trim())) {
                InputBox.this.f56370c.d();
                InputBox.this.f56369b.setText((CharSequence) null);
            }
            for (View.OnClickListener onClickListener : InputBox.this.f56375h) {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class d extends jp.c {
        d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            boolean z10;
            boolean b10 = bj.g.b(editable.toString());
            boolean z11 = true;
            if (InputBox.this.f56370c.getAttachmentsCount() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            InputBox inputBox = InputBox.this;
            if (!b10 && !z10) {
                z11 = false;
            }
            inputBox.n(z11);
            if (InputBox.this.f56373f != null) {
                InputBox.this.f56373f.afterTextChanged(editable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class e implements View.OnFocusChangeListener {
        e() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                InputBox.this.f56368a.setBackgroundResource(R$drawable.zui_background_composer_selected);
            } else {
                InputBox.this.f56368a.setBackgroundResource(R$drawable.zui_background_composer_inactive);
            }
        }
    }

    /* loaded from: classes5.dex */
    public interface f {
        boolean a(String str);
    }

    public InputBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f56375h = new ArrayList();
        o(context);
    }

    private void j() {
        this.f56368a = (FrameLayout) findViewById(R$id.zui_view_input_box);
        this.f56369b = (EditText) findViewById(R$id.input_box_input_text);
        this.f56370c = (AttachmentsIndicator) findViewById(R$id.input_box_attachments_indicator);
        this.f56371d = (ImageView) findViewById(R$id.input_box_send_btn);
    }

    private void k() {
        this.f56368a.setOnClickListener(new a());
        this.f56370c.setOnClickListener(new b());
        this.f56371d.setOnClickListener(new c());
        this.f56369b.addTextChangedListener(new d());
        this.f56369b.setOnFocusChangeListener(new e());
    }

    private void l(boolean z10) {
        if (z10) {
            this.f56370c.setEnabled(true);
            this.f56370c.setVisibility(0);
            m(true);
            return;
        }
        this.f56370c.setEnabled(false);
        this.f56370c.setVisibility(8);
        m(false);
    }

    private void m(boolean z10) {
        Resources resources = getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.zui_input_box_expanded_side_margin);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.zui_input_box_collapsed_side_margin);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f56369b.getLayoutParams();
        if (z10) {
            dimensionPixelSize = dimensionPixelSize2;
        }
        layoutParams.leftMargin = dimensionPixelSize;
        this.f56369b.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(boolean z10) {
        int a10;
        Context context = getContext();
        if (z10) {
            a10 = UiUtils.c(R$attr.colorPrimary, context, R$color.zui_color_primary);
        } else {
            a10 = UiUtils.a(R$color.zui_color_disabled, context);
        }
        this.f56371d.setEnabled(z10);
        UiUtils.b(a10, this.f56371d.getDrawable(), this.f56371d);
    }

    private void o(Context context) {
        View.inflate(context, R$layout.zui_view_input_box, this);
        if (isInEditMode()) {
            return;
        }
        j();
        k();
        l(false);
        n(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            this.f56369b.clearFocus();
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && !super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public boolean i(View.OnClickListener onClickListener) {
        return this.f56375h.add(onClickListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        return this.f56369b.requestFocus();
    }

    public void setAttachmentsCount(int i10) {
        boolean z10;
        this.f56370c.setAttachmentsCount(i10);
        boolean b10 = bj.g.b(this.f56369b.getText().toString());
        boolean z11 = true;
        if (this.f56370c.getAttachmentsCount() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!b10 && !z10) {
            z11 = false;
        }
        n(z11);
    }

    public void setAttachmentsIndicatorClickListener(View.OnClickListener onClickListener) {
        boolean z10;
        this.f56374g = onClickListener;
        if (onClickListener != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        l(z10);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        float f10;
        super.setEnabled(z10);
        this.f56369b.setEnabled(z10);
        if (!z10) {
            this.f56369b.clearFocus();
        }
        this.f56368a.setEnabled(z10);
        ImageView imageView = this.f56371d;
        float f11 = 1.0f;
        if (z10) {
            f10 = 1.0f;
        } else {
            f10 = 0.2f;
        }
        imageView.setAlpha(f10);
        AttachmentsIndicator attachmentsIndicator = this.f56370c;
        if (!z10) {
            f11 = 0.2f;
        }
        attachmentsIndicator.setAlpha(f11);
    }

    public void setHint(String str) {
        this.f56369b.setHint(str);
    }

    public void setInputTextConsumer(f fVar) {
        this.f56372e = fVar;
    }

    public void setInputTextWatcher(TextWatcher textWatcher) {
        this.f56373f = textWatcher;
    }

    public void setInputType(Integer num) {
        this.f56369b.setInputType(num.intValue());
    }
}
