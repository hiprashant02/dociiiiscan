package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.cv.docscanner.R;
import com.cv.lufick.qrgenratorpro.create_qr_activity.CreateQRActivity;
import com.cv.lufick.qrgenratorpro.create_qr_activity.QRDetail;
import com.cv.lufick.qrgenratorpro.create_qr_activity.QRGeneratorLayout;
/* loaded from: classes2.dex */
public class CreateGeoLocationQRCodeLayout extends LinearLayout implements QRGeneratorLayout {
    CreateQRActivity createQRActivity;
    String latitude;
    String longitude;
    EditText qrTypeGeoLatitude;
    EditText qrTypeGeoLongitude;
    EditText qrTypeGeoQuery;
    String query;

    public CreateGeoLocationQRCodeLayout(Context context) {
        super(context);
    }

    private void addListenerToView(View view) {
        this.qrTypeGeoLatitude.addTextChangedListener(new AnonymousClass1());
        this.qrTypeGeoLongitude.addTextChangedListener(new AnonymousClass2());
        this.qrTypeGeoQuery.addTextChangedListener(new AnonymousClass3());
        this.qrTypeGeoLatitude.setOnFocusChangeListener(new m(this, view));
        this.qrTypeGeoLongitude.setOnFocusChangeListener(new n(this, view));
        this.qrTypeGeoQuery.setOnFocusChangeListener(new o(this, view));
    }

    private String getLocation() {
        String trim = this.qrTypeGeoQuery.getText().toString().trim();
        this.query = trim;
        if (!trim.isEmpty()) {
            return "geo:" + this.latitude + ',' + this.longitude + "?q=" + this.query;
        }
        return "geo:" + this.latitude + ',' + this.longitude;
    }

    private void initializeView(View view) {
        this.qrTypeGeoLatitude = (EditText) view.findViewById(R.id.qr_type_geo_latitude);
        this.qrTypeGeoLongitude = (EditText) view.findViewById(R.id.qr_type_geo_longitude);
        this.qrTypeGeoQuery = (EditText) view.findViewById(R.id.qr_type_geo_query);
        this.createQRActivity.inVisible();
    }

    public /* synthetic */ void lambda$addListenerToView$0(View view, View view2, boolean z10) {
        if (!z10) {
            ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public /* synthetic */ void lambda$addListenerToView$1(View view, View view2, boolean z10) {
        if (!z10) {
            ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public /* synthetic */ void lambda$addListenerToView$2(View view, View view2, boolean z10) {
        if (!z10) {
            ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    private Boolean validateLatitude() {
        boolean z10;
        String trim = this.qrTypeGeoLatitude.getText().toString().trim();
        this.latitude = trim;
        if (!trim.isEmpty()) {
            if (this.latitude.matches("[+-]?[0-9]+(?:.[0-9]+)?")) {
                double parseDouble = Double.parseDouble(this.latitude);
                if (parseDouble >= -90.0d && parseDouble <= 90.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            }
            return Boolean.FALSE;
        }
        return Boolean.FALSE;
    }

    public Boolean validateLocation() {
        boolean z10;
        if (validateLatitude().booleanValue() && validateLongitude().booleanValue()) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    private Boolean validateLongitude() {
        boolean z10;
        String trim = this.qrTypeGeoLongitude.getText().toString().trim();
        this.longitude = trim;
        if (!trim.isEmpty()) {
            if (this.longitude.matches("[+-]?[0-9]+(?:.[0-9]+)?")) {
                double parseDouble = Double.parseDouble(this.longitude);
                if (parseDouble >= -180.0d && parseDouble <= 180.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            }
            return Boolean.FALSE;
        }
        return Boolean.FALSE;
    }

    @Override // com.cv.lufick.qrgenratorpro.create_qr_activity.QRGeneratorLayout
    public QRDetail createQr() {
        if (validateLocation().booleanValue()) {
            String location = getLocation();
            return new QRDetail(location, "Location", "Coordinates: " + this.latitude + " , " + this.longitude);
        }
        return null;
    }

    public CreateGeoLocationQRCodeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CreateGeoLocationQRCodeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public CreateGeoLocationQRCodeLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.createQRActivity = (CreateQRActivity) context;
        View inflate = View.inflate(context, R.layout.create_geo_location_qr_layout, this);
        initializeView(inflate);
        addListenerToView(inflate);
    }

    /* renamed from: com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateGeoLocationQRCodeLayout$1 */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 implements TextWatcher {
        AnonymousClass1() {
            CreateGeoLocationQRCodeLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CreateGeoLocationQRCodeLayout.this.createQRActivity.inVisible();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (CreateGeoLocationQRCodeLayout.this.validateLocation().booleanValue()) {
                CreateGeoLocationQRCodeLayout.this.createQRActivity.visible();
            } else {
                CreateGeoLocationQRCodeLayout.this.createQRActivity.inVisible();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }

    /* renamed from: com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateGeoLocationQRCodeLayout$2 */
    /* loaded from: classes2.dex */
    public class AnonymousClass2 implements TextWatcher {
        AnonymousClass2() {
            CreateGeoLocationQRCodeLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CreateGeoLocationQRCodeLayout.this.createQRActivity.inVisible();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (CreateGeoLocationQRCodeLayout.this.validateLocation().booleanValue()) {
                CreateGeoLocationQRCodeLayout.this.createQRActivity.visible();
            } else {
                CreateGeoLocationQRCodeLayout.this.createQRActivity.inVisible();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }

    /* renamed from: com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateGeoLocationQRCodeLayout$3 */
    /* loaded from: classes2.dex */
    public class AnonymousClass3 implements TextWatcher {
        AnonymousClass3() {
            CreateGeoLocationQRCodeLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CreateGeoLocationQRCodeLayout.this.createQRActivity.inVisible();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (CreateGeoLocationQRCodeLayout.this.validateLocation().booleanValue()) {
                CreateGeoLocationQRCodeLayout.this.createQRActivity.visible();
            } else {
                CreateGeoLocationQRCodeLayout.this.createQRActivity.inVisible();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }
}
