package com.hbb20;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.telephony.PhoneNumberUtils;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.eststelemetry.PublicApiId;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import io.michaelrocks.libphonenumber.android.NumberParseException;
import io.michaelrocks.libphonenumber.android.PhoneNumberUtil;
import io.michaelrocks.libphonenumber.android.Phonenumber$PhoneNumber;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
/* loaded from: classes2.dex */
public class CountryCodePicker extends RelativeLayout {
    static String H0 = "CCP";
    static int I0 = 91;
    private static int J0 = 0;
    private static String K0 = "http://schemas.android.com/apk/res/android";
    boolean A;
    private int A0;
    boolean B;
    private int B0;
    boolean C;
    private int C0;
    boolean D;
    private float D0;
    boolean E;
    private com.hbb20.b E0;
    boolean F;
    private View.OnClickListener F0;
    boolean G;
    View.OnClickListener G0;
    boolean H;
    boolean I;
    boolean J;
    boolean K;
    boolean L;
    boolean M;
    boolean N;
    boolean O;
    PhoneNumberType P;
    String Q;
    int R;
    int S;
    int T;
    Typeface U;
    int V;
    List<com.hbb20.a> W;

    /* renamed from: a  reason: collision with root package name */
    private com.hbb20.c f20567a;

    /* renamed from: a0  reason: collision with root package name */
    int f20568a0;

    /* renamed from: b  reason: collision with root package name */
    String f20569b;

    /* renamed from: b0  reason: collision with root package name */
    String f20570b0;

    /* renamed from: c  reason: collision with root package name */
    int f20571c;

    /* renamed from: c0  reason: collision with root package name */
    int f20572c0;

    /* renamed from: d  reason: collision with root package name */
    String f20573d;

    /* renamed from: d0  reason: collision with root package name */
    List<com.hbb20.a> f20574d0;

    /* renamed from: e  reason: collision with root package name */
    Context f20575e;

    /* renamed from: e0  reason: collision with root package name */
    String f20576e0;

    /* renamed from: f  reason: collision with root package name */
    View f20577f;

    /* renamed from: f0  reason: collision with root package name */
    String f20578f0;

    /* renamed from: g  reason: collision with root package name */
    LayoutInflater f20579g;

    /* renamed from: g0  reason: collision with root package name */
    Language f20580g0;

    /* renamed from: h  reason: collision with root package name */
    TextView f20581h;

    /* renamed from: h0  reason: collision with root package name */
    Language f20582h0;

    /* renamed from: i  reason: collision with root package name */
    EditText f20583i;

    /* renamed from: i0  reason: collision with root package name */
    boolean f20584i0;

    /* renamed from: j  reason: collision with root package name */
    RelativeLayout f20585j;

    /* renamed from: j0  reason: collision with root package name */
    boolean f20586j0;

    /* renamed from: k  reason: collision with root package name */
    ImageView f20587k;

    /* renamed from: k0  reason: collision with root package name */
    boolean f20588k0;

    /* renamed from: l  reason: collision with root package name */
    ImageView f20589l;

    /* renamed from: l0  reason: collision with root package name */
    boolean f20590l0;

    /* renamed from: m  reason: collision with root package name */
    LinearLayout f20591m;

    /* renamed from: m0  reason: collision with root package name */
    boolean f20592m0;

    /* renamed from: n  reason: collision with root package name */
    LinearLayout f20593n;

    /* renamed from: n0  reason: collision with root package name */
    boolean f20594n0;

    /* renamed from: o  reason: collision with root package name */
    com.hbb20.a f20595o;

    /* renamed from: o0  reason: collision with root package name */
    String f20596o0;

    /* renamed from: p  reason: collision with root package name */
    com.hbb20.a f20597p;

    /* renamed from: p0  reason: collision with root package name */
    TextWatcher f20598p0;

    /* renamed from: q  reason: collision with root package name */
    RelativeLayout f20599q;

    /* renamed from: q0  reason: collision with root package name */
    com.hbb20.g f20600q0;

    /* renamed from: r  reason: collision with root package name */
    CountryCodePicker f20601r;

    /* renamed from: r0  reason: collision with root package name */
    boolean f20602r0;

    /* renamed from: s  reason: collision with root package name */
    TextGravity f20603s;

    /* renamed from: s0  reason: collision with root package name */
    TextWatcher f20604s0;

    /* renamed from: t  reason: collision with root package name */
    String f20605t;

    /* renamed from: t0  reason: collision with root package name */
    boolean f20606t0;

    /* renamed from: u  reason: collision with root package name */
    int f20607u;

    /* renamed from: u0  reason: collision with root package name */
    String f20608u0;

    /* renamed from: v  reason: collision with root package name */
    AutoDetectionPref f20609v;

    /* renamed from: v0  reason: collision with root package name */
    int f20610v0;

    /* renamed from: w  reason: collision with root package name */
    PhoneNumberUtil f20611w;

    /* renamed from: w0  reason: collision with root package name */
    boolean f20612w0;

    /* renamed from: x  reason: collision with root package name */
    boolean f20613x;

    /* renamed from: x0  reason: collision with root package name */
    private int f20614x0;

    /* renamed from: y  reason: collision with root package name */
    boolean f20615y;

    /* renamed from: y0  reason: collision with root package name */
    private int f20616y0;

    /* renamed from: z  reason: collision with root package name */
    boolean f20617z;

    /* renamed from: z0  reason: collision with root package name */
    private int f20618z0;

    /* loaded from: classes2.dex */
    public enum AutoDetectionPref {
        SIM_ONLY("1"),
        NETWORK_ONLY("2"),
        LOCALE_ONLY(com.vungle.ads.internal.e.AD_VISIBILITY_VISIBLE_LATER),
        SIM_NETWORK("12"),
        NETWORK_SIM(PublicApiId.PCA_ACQUIRE_TOKEN_SILENT_WITH_PARAMETERS),
        SIM_LOCALE("13"),
        LOCALE_SIM(PublicApiId.MULTIPLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_PARAMETERS),
        NETWORK_LOCALE(PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_WITH_PARAMETERS),
        LOCALE_NETWORK("32"),
        SIM_NETWORK_LOCALE(PublicApiId.SINGLE_ACCOUNT_PCA_SIGN_IN),
        SIM_LOCALE_NETWORK(PublicApiId.SINGLE_ACCOUNT_PCA_SIGN_IN_WITH_PARAMETERS),
        NETWORK_SIM_LOCALE("213"),
        NETWORK_LOCALE_SIM("231"),
        LOCALE_SIM_NETWORK("312"),
        LOCALE_NETWORK_SIM("321");
        
        String representation;

        AutoDetectionPref(String str) {
            this.representation = str;
        }

        public static AutoDetectionPref getPrefForValue(String str) {
            AutoDetectionPref[] values;
            for (AutoDetectionPref autoDetectionPref : values()) {
                if (autoDetectionPref.representation.equals(str)) {
                    return autoDetectionPref;
                }
            }
            return SIM_NETWORK_LOCALE;
        }
    }

    /* loaded from: classes2.dex */
    public enum PhoneNumberType {
        MOBILE,
        FIXED_LINE,
        FIXED_LINE_OR_MOBILE,
        TOLL_FREE,
        PREMIUM_RATE,
        SHARED_COST,
        VOIP,
        PERSONAL_NUMBER,
        PAGER,
        UAN,
        VOICEMAIL,
        UNKNOWN
    }

    /* loaded from: classes2.dex */
    public enum TextGravity {
        LEFT(-1),
        CENTER(0),
        RIGHT(1);
        
        int enumIndex;

        TextGravity(int i10) {
            this.enumIndex = i10;
        }
    }

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CountryCodePicker.this.F0 == null) {
                if (CountryCodePicker.this.p()) {
                    CountryCodePicker countryCodePicker = CountryCodePicker.this;
                    if (countryCodePicker.L) {
                        countryCodePicker.y(countryCodePicker.getSelectedCountryNameCode());
                        return;
                    } else {
                        countryCodePicker.x();
                        return;
                    }
                }
                return;
            }
            CountryCodePicker.this.F0.onClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20623a;

        static {
            int[] iArr = new int[PhoneNumberType.values().length];
            f20623a = iArr;
            try {
                iArr[PhoneNumberType.MOBILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20623a[PhoneNumberType.FIXED_LINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20623a[PhoneNumberType.FIXED_LINE_OR_MOBILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20623a[PhoneNumberType.TOLL_FREE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20623a[PhoneNumberType.PREMIUM_RATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20623a[PhoneNumberType.SHARED_COST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20623a[PhoneNumberType.VOIP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20623a[PhoneNumberType.PERSONAL_NUMBER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20623a[PhoneNumberType.PAGER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20623a[PhoneNumberType.UAN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20623a[PhoneNumberType.VOICEMAIL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f20623a[PhoneNumberType.UNKNOWN.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface e {
    }

    /* loaded from: classes2.dex */
    public interface f {
    }

    /* loaded from: classes2.dex */
    public interface g {
    }

    /* loaded from: classes2.dex */
    public interface h {
    }

    /* loaded from: classes2.dex */
    public interface i {
        void a(boolean z10);
    }

    public CountryCodePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20567a = new com.hbb20.f();
        this.f20569b = "CCP_PREF_FILE";
        this.f20605t = "";
        this.f20609v = AutoDetectionPref.SIM_NETWORK_LOCALE;
        this.f20613x = true;
        this.f20615y = true;
        this.f20617z = true;
        this.A = true;
        this.B = false;
        this.C = true;
        this.D = true;
        this.E = true;
        this.F = true;
        this.G = true;
        this.H = false;
        this.I = false;
        this.J = true;
        this.K = true;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = true;
        this.P = PhoneNumberType.MOBILE;
        this.Q = "ccp_last_selection";
        this.R = -99;
        this.S = -99;
        this.f20568a0 = J0;
        this.f20572c0 = 0;
        Language language = Language.ENGLISH;
        this.f20580g0 = language;
        this.f20582h0 = language;
        this.f20584i0 = true;
        this.f20586j0 = true;
        this.f20588k0 = false;
        this.f20590l0 = false;
        this.f20592m0 = true;
        this.f20594n0 = false;
        this.f20596o0 = "notSet";
        this.f20608u0 = null;
        this.f20610v0 = 0;
        this.f20612w0 = false;
        this.f20614x0 = 0;
        this.C0 = 0;
        this.G0 = new a();
        this.f20575e = context;
        l(attributeSet);
    }

    private void B() {
        if (this.G) {
            this.f20587k.setVisibility(0);
        } else {
            this.f20587k.setVisibility(8);
        }
    }

    private void D() {
        if (this.A) {
            if (this.M) {
                this.f20593n.setVisibility(8);
                return;
            } else {
                this.f20593n.setVisibility(0);
                return;
            }
        }
        this.f20593n.setVisibility(8);
    }

    private void I() {
        this.E0 = com.hbb20.b.e(getSelectedCountryCodeAsInt());
    }

    private void J() {
        EditText editText = this.f20583i;
        if (editText != null && this.f20595o != null) {
            String Y = PhoneNumberUtil.Y(getEditText_registeredCarrierNumber().getText().toString());
            com.hbb20.g gVar = this.f20600q0;
            if (gVar != null) {
                this.f20583i.removeTextChangedListener(gVar);
            }
            TextWatcher textWatcher = this.f20604s0;
            if (textWatcher != null) {
                this.f20583i.removeTextChangedListener(textWatcher);
            }
            if (this.f20592m0) {
                com.hbb20.g gVar2 = new com.hbb20.g(this.f20575e, getSelectedCountryNameCode(), getSelectedCountryCodeAsInt(), this.O);
                this.f20600q0 = gVar2;
                this.f20583i.addTextChangedListener(gVar2);
            }
            if (this.J) {
                TextWatcher countryDetectorTextWatcher = getCountryDetectorTextWatcher();
                this.f20604s0 = countryDetectorTextWatcher;
                this.f20583i.addTextChangedListener(countryDetectorTextWatcher);
            }
            this.f20583i.setText("");
            this.f20583i.setText(Y);
            EditText editText2 = this.f20583i;
            editText2.setSelection(editText2.getText().length());
        } else if (editText == null) {
            String str = H0;
            Log.v(str, "updateFormattingTextWatcher: EditText not registered " + this.Q);
        } else {
            String str2 = H0;
            Log.v(str2, "updateFormattingTextWatcher: selected country is null " + this.Q);
        }
    }

    private void K() {
        Phonenumber$PhoneNumber u10;
        if (this.f20583i != null && this.f20594n0) {
            String str = "";
            if (getPhoneUtil().u(getSelectedCountryNameCode(), getSelectedHintNumberType()) != null) {
                str = PhoneNumberUtils.formatNumber(getSelectedCountryCodeWithPlus() + (u10.f() + ""), getSelectedCountryNameCode());
                if (str != null) {
                    str = str.substring(getSelectedCountryCodeWithPlus().length()).trim();
                }
            }
            if (str == null) {
                str = this.f20605t;
            }
            this.f20583i.setHint(str);
        }
    }

    private void L() {
        if (isInEditMode()) {
            Language language = this.f20580g0;
            if (language != null) {
                this.f20582h0 = language;
            } else {
                this.f20582h0 = Language.ENGLISH;
            }
        } else if (o()) {
            Language cCPLanguageFromLocale = getCCPLanguageFromLocale();
            if (cCPLanguageFromLocale == null) {
                if (getCustomDefaultLanguage() != null) {
                    this.f20582h0 = getCustomDefaultLanguage();
                    return;
                } else {
                    this.f20582h0 = Language.ENGLISH;
                    return;
                }
            }
            this.f20582h0 = cCPLanguageFromLocale;
        } else if (getCustomDefaultLanguage() != null) {
            this.f20582h0 = this.f20580g0;
        } else {
            this.f20582h0 = Language.ENGLISH;
        }
    }

    private void M() {
        try {
            this.f20583i.removeTextChangedListener(this.f20598p0);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f20602r0 = w();
        c cVar = new c();
        this.f20598p0 = cVar;
        this.f20583i.addTextChangedListener(cVar);
    }

    static /* synthetic */ i d(CountryCodePicker countryCodePicker) {
        countryCodePicker.getClass();
        return null;
    }

    private void e(AttributeSet attributeSet) {
        boolean z10;
        int color;
        int color2;
        TypedArray obtainStyledAttributes = this.f20575e.getTheme().obtainStyledAttributes(attributeSet, R$styleable.CountryCodePicker, 0, 0);
        try {
            try {
                this.f20613x = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccp_showNameCode, true);
                this.f20592m0 = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccp_autoFormatNumber, true);
                boolean z11 = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccp_showPhoneCode, true);
                this.f20615y = z11;
                this.f20617z = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccpDialog_showPhoneCode, z11);
                this.K = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccpDialog_showNameCode, true);
                this.D = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccpDialog_showTitle, true);
                this.M = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccp_useFlagEmoji, false);
                this.N = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccp_useDummyEmojiForPreview, false);
                this.E = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccpDialog_showFlag, true);
                this.L = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccpDialog_initialScrollToSelection, false);
                this.B = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccp_showFullName, false);
                this.C = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccpDialog_showFastScroller, true);
                this.f20572c0 = obtainStyledAttributes.getColor(R$styleable.CountryCodePicker_ccpDialog_fastScroller_bubbleColor, 0);
                this.f20614x0 = obtainStyledAttributes.getColor(R$styleable.CountryCodePicker_ccpDialog_fastScroller_handleColor, 0);
                this.C0 = obtainStyledAttributes.getResourceId(R$styleable.CountryCodePicker_ccpDialog_fastScroller_bubbleTextAppearance, 0);
                this.f20588k0 = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccp_autoDetectLanguage, false);
                this.J = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccp_areaCodeDetectedCountry, true);
                this.I = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccp_rememberLastSelection, false);
                this.f20594n0 = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccp_hintExampleNumber, false);
                this.O = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccp_internationalFormattingOnly, true);
                int dimension = (int) obtainStyledAttributes.getDimension(R$styleable.CountryCodePicker_ccp_padding, this.f20575e.getResources().getDimension(R$dimen.ccp_padding));
                this.f20607u = dimension;
                this.f20599q.setPadding(dimension, dimension, dimension, dimension);
                this.P = PhoneNumberType.values()[obtainStyledAttributes.getInt(R$styleable.CountryCodePicker_ccp_hintExampleNumberType, 0)];
                String string = obtainStyledAttributes.getString(R$styleable.CountryCodePicker_ccp_selectionMemoryTag);
                this.Q = string;
                if (string == null) {
                    this.Q = "CCP_last_selection";
                }
                this.f20609v = AutoDetectionPref.getPrefForValue(String.valueOf(obtainStyledAttributes.getInt(R$styleable.CountryCodePicker_ccp_countryAutoDetectionPref, 123)));
                this.f20590l0 = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccp_autoDetectCountry, false);
                this.G = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccp_showArrow, true);
                B();
                this.H = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccpDialog_showCloseIcon, false);
                G(obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccp_showFlag, true));
                setDialogKeyboardAutoPopup(obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccpDialog_keyboardAutoPopup, true));
                this.f20580g0 = k(obtainStyledAttributes.getInt(R$styleable.CountryCodePicker_ccp_defaultLanguage, Language.ENGLISH.ordinal()));
                L();
                this.f20576e0 = obtainStyledAttributes.getString(R$styleable.CountryCodePicker_ccp_customMasterCountries);
                this.f20578f0 = obtainStyledAttributes.getString(R$styleable.CountryCodePicker_ccp_excludedCountries);
                if (!isInEditMode()) {
                    C();
                }
                this.f20570b0 = obtainStyledAttributes.getString(R$styleable.CountryCodePicker_ccp_countryPreference);
                if (!isInEditMode()) {
                    E();
                }
                int i10 = R$styleable.CountryCodePicker_ccp_textGravity;
                if (obtainStyledAttributes.hasValue(i10)) {
                    this.f20568a0 = obtainStyledAttributes.getInt(i10, J0);
                }
                f(this.f20568a0);
                String string2 = obtainStyledAttributes.getString(R$styleable.CountryCodePicker_ccp_defaultNameCode);
                this.f20573d = string2;
                if (string2 != null && string2.length() != 0) {
                    if (!isInEditMode()) {
                        if (com.hbb20.a.h(getContext(), getLanguageToApply(), this.f20573d) != null) {
                            setDefaultCountry(com.hbb20.a.h(getContext(), getLanguageToApply(), this.f20573d));
                            setSelectedCountry(this.f20597p);
                            z10 = true;
                        }
                        z10 = false;
                    } else {
                        if (com.hbb20.a.g(this.f20573d) != null) {
                            setDefaultCountry(com.hbb20.a.g(this.f20573d));
                            setSelectedCountry(this.f20597p);
                            z10 = true;
                        }
                        z10 = false;
                    }
                    if (!z10) {
                        setDefaultCountry(com.hbb20.a.g("IN"));
                        setSelectedCountry(this.f20597p);
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
                int integer = obtainStyledAttributes.getInteger(R$styleable.CountryCodePicker_ccp_defaultPhoneCode, -1);
                if (!z10 && integer != -1) {
                    if (!isInEditMode()) {
                        if (integer != -1 && com.hbb20.a.c(getContext(), getLanguageToApply(), this.W, integer) == null) {
                            integer = I0;
                        }
                        setDefaultCountryUsingPhoneCode(integer);
                        setSelectedCountry(this.f20597p);
                    } else {
                        com.hbb20.a e10 = com.hbb20.a.e(integer + "");
                        if (e10 == null) {
                            e10 = com.hbb20.a.e(I0 + "");
                        }
                        setDefaultCountry(e10);
                        setSelectedCountry(e10);
                    }
                }
                if (getDefaultCountry() == null) {
                    setDefaultCountry(com.hbb20.a.g("IN"));
                    if (getSelectedCountry() == null) {
                        setSelectedCountry(this.f20597p);
                    }
                }
                if (n() && !isInEditMode()) {
                    setAutoDetectedCountry(true);
                }
                if (this.I && !isInEditMode()) {
                    z();
                }
                setArrowColor(obtainStyledAttributes.getColor(R$styleable.CountryCodePicker_ccp_arrowColor, -99));
                if (isInEditMode()) {
                    color = obtainStyledAttributes.getColor(R$styleable.CountryCodePicker_ccp_contentColor, -99);
                } else {
                    color = obtainStyledAttributes.getColor(R$styleable.CountryCodePicker_ccp_contentColor, this.f20575e.getResources().getColor(R$color.defaultContentColor));
                }
                if (color != -99) {
                    setContentColor(color);
                }
                if (isInEditMode()) {
                    color2 = obtainStyledAttributes.getColor(R$styleable.CountryCodePicker_ccp_flagBorderColor, 0);
                } else {
                    color2 = obtainStyledAttributes.getColor(R$styleable.CountryCodePicker_ccp_flagBorderColor, this.f20575e.getResources().getColor(R$color.defaultBorderFlagColor));
                }
                if (color2 != 0) {
                    setFlagBorderColor(color2);
                }
                setDialogBackgroundColor(obtainStyledAttributes.getColor(R$styleable.CountryCodePicker_ccpDialog_backgroundColor, 0));
                setDialogBackground(obtainStyledAttributes.getResourceId(R$styleable.CountryCodePicker_ccpDialog_background, 0));
                setDialogTextColor(obtainStyledAttributes.getColor(R$styleable.CountryCodePicker_ccpDialog_textColor, 0));
                setDialogSearchEditTextTintColor(obtainStyledAttributes.getColor(R$styleable.CountryCodePicker_ccpDialog_searchEditTextTint, 0));
                setDialogCornerRaius(obtainStyledAttributes.getDimension(R$styleable.CountryCodePicker_ccpDialog_cornerRadius, 0.0f));
                int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.CountryCodePicker_ccp_textSize, 0);
                if (dimensionPixelSize > 0) {
                    this.f20581h.setTextSize(0, dimensionPixelSize);
                    setFlagSize(dimensionPixelSize);
                    setArrowSize(dimensionPixelSize);
                }
                int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.CountryCodePicker_ccp_arrowSize, 0);
                if (dimensionPixelSize2 > 0) {
                    setArrowSize(dimensionPixelSize2);
                }
                this.F = obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccpDialog_allowSearch, true);
                setCcpClickable(obtainStyledAttributes.getBoolean(R$styleable.CountryCodePicker_ccp_clickable, true));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private void f(int i10) {
        if (i10 == TextGravity.LEFT.enumIndex) {
            this.f20581h.setGravity(3);
        } else if (i10 == TextGravity.CENTER.enumIndex) {
            this.f20581h.setGravity(17);
        } else {
            this.f20581h.setGravity(5);
        }
    }

    private String g(String str, com.hbb20.a aVar) {
        int indexOf;
        if (aVar != null && str != null && !str.isEmpty() && (indexOf = str.indexOf(aVar.u())) != -1) {
            return str.substring(indexOf + aVar.u().length());
        }
        return str;
    }

    private Language getCCPLanguageFromLocale() {
        Language[] values;
        Locale locale = this.f20575e.getResources().getConfiguration().locale;
        for (Language language : Language.values()) {
            if (language.getCode().equalsIgnoreCase(locale.getLanguage()) && (language.getCountry() == null || language.getCountry().equalsIgnoreCase(locale.getCountry()) || language.getScript() == null || language.getScript().equalsIgnoreCase(locale.getScript()))) {
                return language;
            }
        }
        return null;
    }

    private View.OnClickListener getCountryCodeHolderClickListener() {
        return this.G0;
    }

    private TextWatcher getCountryDetectorTextWatcher() {
        if (this.f20583i != null && this.f20604s0 == null) {
            this.f20604s0 = new b();
        }
        return this.f20604s0;
    }

    private com.hbb20.a getDefaultCountry() {
        return this.f20597p;
    }

    private Phonenumber$PhoneNumber getEnteredPhoneNumber() {
        String str;
        EditText editText = this.f20583i;
        if (editText != null) {
            str = PhoneNumberUtil.Y(editText.getText().toString());
        } else {
            str = "";
        }
        return getPhoneUtil().a0(str, getSelectedCountryNameCode());
    }

    private View getHolderView() {
        return this.f20577f;
    }

    private PhoneNumberUtil getPhoneUtil() {
        if (this.f20611w == null) {
            this.f20611w = PhoneNumberUtil.f(this.f20575e);
        }
        return this.f20611w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.hbb20.a getSelectedCountry() {
        if (this.f20595o == null) {
            setSelectedCountry(getDefaultCountry());
        }
        return this.f20595o;
    }

    private PhoneNumberUtil.PhoneNumberType getSelectedHintNumberType() {
        switch (d.f20623a[this.P.ordinal()]) {
            case 1:
                return PhoneNumberUtil.PhoneNumberType.MOBILE;
            case 2:
                return PhoneNumberUtil.PhoneNumberType.FIXED_LINE;
            case 3:
                return PhoneNumberUtil.PhoneNumberType.FIXED_LINE_OR_MOBILE;
            case 4:
                return PhoneNumberUtil.PhoneNumberType.TOLL_FREE;
            case 5:
                return PhoneNumberUtil.PhoneNumberType.PREMIUM_RATE;
            case 6:
                return PhoneNumberUtil.PhoneNumberType.SHARED_COST;
            case 7:
                return PhoneNumberUtil.PhoneNumberType.VOIP;
            case 8:
                return PhoneNumberUtil.PhoneNumberType.PERSONAL_NUMBER;
            case 9:
                return PhoneNumberUtil.PhoneNumberType.PAGER;
            case 10:
                return PhoneNumberUtil.PhoneNumberType.UAN;
            case 11:
                return PhoneNumberUtil.PhoneNumberType.VOICEMAIL;
            case 12:
                return PhoneNumberUtil.PhoneNumberType.UNKNOWN;
            default:
                return PhoneNumberUtil.PhoneNumberType.MOBILE;
        }
    }

    private LayoutInflater getmInflater() {
        return this.f20579g;
    }

    private Language k(int i10) {
        if (i10 < Language.values().length) {
            return Language.values()[i10];
        }
        return Language.ENGLISH;
    }

    private void l(AttributeSet attributeSet) {
        String str;
        this.f20579g = LayoutInflater.from(this.f20575e);
        if (attributeSet != null) {
            this.f20596o0 = attributeSet.getAttributeValue(K0, "layout_width");
        }
        removeAllViewsInLayout();
        if (attributeSet != null && (str = this.f20596o0) != null && (str.equals("-1") || this.f20596o0.equals("-1") || this.f20596o0.equals("fill_parent") || this.f20596o0.equals("match_parent"))) {
            this.f20577f = this.f20579g.inflate(R$layout.layout_full_width_code_picker, (ViewGroup) this, true);
        } else {
            this.f20577f = this.f20579g.inflate(R$layout.layout_code_picker, (ViewGroup) this, true);
        }
        this.f20581h = (TextView) this.f20577f.findViewById(R$id.textView_selectedCountry);
        this.f20585j = (RelativeLayout) this.f20577f.findViewById(R$id.countryCodeHolder);
        this.f20587k = (ImageView) this.f20577f.findViewById(R$id.imageView_arrow);
        this.f20589l = (ImageView) this.f20577f.findViewById(R$id.image_flag);
        this.f20593n = (LinearLayout) this.f20577f.findViewById(R$id.linear_flag_holder);
        this.f20591m = (LinearLayout) this.f20577f.findViewById(R$id.linear_flag_border);
        this.f20599q = (RelativeLayout) this.f20577f.findViewById(R$id.rlClickConsumer);
        this.f20601r = this;
        if (attributeSet != null) {
            e(attributeSet);
        }
        this.f20599q.setOnClickListener(this.G0);
    }

    private boolean m(com.hbb20.a aVar, List<com.hbb20.a> list) {
        if (aVar != null && list != null) {
            for (com.hbb20.a aVar2 : list) {
                if (aVar2.s().equalsIgnoreCase(aVar.s())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private boolean s(String str) {
        for (com.hbb20.a aVar : com.hbb20.a.j(this.f20575e, this)) {
            if (aVar.f20632a.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    private void setCustomDefaultLanguage(Language language) {
        com.hbb20.a h10;
        this.f20580g0 = language;
        L();
        if (this.f20595o != null && (h10 = com.hbb20.a.h(this.f20575e, getLanguageToApply(), this.f20595o.s())) != null) {
            setSelectedCountry(h10);
        }
    }

    private void setDefaultCountry(com.hbb20.a aVar) {
        this.f20597p = aVar;
    }

    private void setHolder(RelativeLayout relativeLayout) {
        this.f20585j = relativeLayout;
    }

    private void setHolderView(View view) {
        this.f20577f = view;
    }

    private void z() {
        String string = this.f20575e.getSharedPreferences(this.f20569b, 0).getString(this.Q, null);
        if (string != null) {
            setCountryForNameCode(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void A(com.hbb20.a aVar) {
        CountryCodePicker countryCodePicker = this.f20601r;
        if (countryCodePicker.I) {
            countryCodePicker.H(aVar.s());
        }
        setSelectedCountry(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C() {
        String str = this.f20576e0;
        if (str != null && str.length() != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : this.f20576e0.split(SchemaConstants.SEPARATOR_COMMA)) {
                com.hbb20.a h10 = com.hbb20.a.h(getContext(), getLanguageToApply(), str2);
                if (h10 != null && !m(h10, arrayList)) {
                    arrayList.add(h10);
                }
            }
            if (arrayList.size() == 0) {
                this.f20574d0 = null;
            } else {
                this.f20574d0 = arrayList;
            }
        } else {
            String str3 = this.f20578f0;
            if (str3 != null && str3.length() != 0) {
                this.f20578f0 = this.f20578f0.toLowerCase();
                List<com.hbb20.a> q10 = com.hbb20.a.q(this.f20575e, getLanguageToApply());
                ArrayList arrayList2 = new ArrayList();
                for (com.hbb20.a aVar : q10) {
                    if (!this.f20578f0.contains(aVar.s().toLowerCase())) {
                        arrayList2.add(aVar);
                    }
                }
                if (arrayList2.size() > 0) {
                    this.f20574d0 = arrayList2;
                } else {
                    this.f20574d0 = null;
                }
            } else {
                this.f20574d0 = null;
            }
        }
        List<com.hbb20.a> list = this.f20574d0;
        if (list != null) {
            for (com.hbb20.a aVar2 : list) {
                aVar2.y();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E() {
        String str = this.f20570b0;
        if (str != null && str.length() != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : this.f20570b0.split(SchemaConstants.SEPARATOR_COMMA)) {
                com.hbb20.a f10 = com.hbb20.a.f(getContext(), this.f20574d0, getLanguageToApply(), str2);
                if (f10 != null && !m(f10, arrayList)) {
                    arrayList.add(f10);
                }
            }
            if (arrayList.size() == 0) {
                this.W = null;
            } else {
                this.W = arrayList;
            }
        } else {
            this.W = null;
        }
        List<com.hbb20.a> list = this.W;
        if (list != null) {
            for (com.hbb20.a aVar : list) {
                aVar.y();
            }
        }
    }

    public void F() {
        com.hbb20.a h10 = com.hbb20.a.h(getContext(), getLanguageToApply(), getDefaultCountryNameCode());
        this.f20597p = h10;
        setSelectedCountry(h10);
    }

    public void G(boolean z10) {
        this.A = z10;
        D();
        if (!isInEditMode()) {
            setSelectedCountry(this.f20595o);
        }
    }

    void H(String str) {
        SharedPreferences.Editor edit = this.f20575e.getSharedPreferences(this.f20569b, 0).edit();
        edit.putString(this.Q, str);
        edit.apply();
    }

    public boolean getCcpDialogShowFlag() {
        return this.E;
    }

    public boolean getCcpDialogShowNameCode() {
        return this.K;
    }

    public boolean getCcpDialogShowTitle() {
        return this.D;
    }

    public int getContentColor() {
        return this.R;
    }

    TextGravity getCurrentTextGravity() {
        return this.f20603s;
    }

    Language getCustomDefaultLanguage() {
        return this.f20580g0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<com.hbb20.a> getCustomMasterCountriesList() {
        return this.f20574d0;
    }

    String getCustomMasterCountriesParam() {
        return this.f20576e0;
    }

    public String getDefaultCountryCode() {
        return this.f20597p.f20633b;
    }

    public int getDefaultCountryCodeAsInt() {
        try {
            return Integer.parseInt(getDefaultCountryCode());
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    public String getDefaultCountryCodeWithPlus() {
        return "+" + getDefaultCountryCode();
    }

    public String getDefaultCountryName() {
        com.hbb20.a defaultCountry = getDefaultCountry();
        if (defaultCountry == null) {
            return "";
        }
        return defaultCountry.f20634c;
    }

    public String getDefaultCountryNameCode() {
        com.hbb20.a defaultCountry = getDefaultCountry();
        if (defaultCountry == null) {
            return "";
        }
        return defaultCountry.f20632a.toUpperCase();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getDialogBackgroundColor() {
        return this.f20618z0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getDialogBackgroundResId() {
        return this.f20616y0;
    }

    public float getDialogCornerRadius() {
        return this.D0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public f getDialogEventsListener() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getDialogSearchEditTextTintColor() {
        return this.B0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getDialogTextColor() {
        return this.A0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getDialogTitle() {
        return com.hbb20.a.k(this.f20575e, getLanguageToApply());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Typeface getDialogTypeFace() {
        return this.U;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getDialogTypeFaceStyle() {
        return this.V;
    }

    EditText getEditText_registeredCarrierNumber() {
        return this.f20583i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getFastScrollerBubbleColor() {
        return this.f20572c0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getFastScrollerBubbleTextAppearance() {
        return this.C0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getFastScrollerHandleColor() {
        return this.f20614x0;
    }

    public String getFormattedFullNumber() {
        try {
            Phonenumber$PhoneNumber enteredPhoneNumber = getEnteredPhoneNumber();
            return "+" + getPhoneUtil().l(enteredPhoneNumber, PhoneNumberUtil.PhoneNumberFormat.INTERNATIONAL).substring(1);
        } catch (NumberParseException unused) {
            Log.e(H0, "getFullNumber: Could not parse number");
            return getFullNumberWithPlus();
        }
    }

    public String getFullNumber() {
        try {
            return getPhoneUtil().l(getEnteredPhoneNumber(), PhoneNumberUtil.PhoneNumberFormat.E164).substring(1);
        } catch (NumberParseException unused) {
            Log.e(H0, "getFullNumber: Could not parse number");
            return getSelectedCountryCode() + PhoneNumberUtil.Y(this.f20583i.getText().toString());
        }
    }

    public String getFullNumberWithPlus() {
        return "+" + getFullNumber();
    }

    public RelativeLayout getHolder() {
        return this.f20585j;
    }

    public ImageView getImageViewFlag() {
        return this.f20589l;
    }

    public Language getLanguageToApply() {
        if (this.f20582h0 == null) {
            L();
        }
        return this.f20582h0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getNoResultACK() {
        return com.hbb20.a.t(this.f20575e, getLanguageToApply());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getSearchHintText() {
        return com.hbb20.a.v(this.f20575e, getLanguageToApply());
    }

    public String getSelectedCountryCode() {
        return getSelectedCountry().f20633b;
    }

    public int getSelectedCountryCodeAsInt() {
        try {
            return Integer.parseInt(getSelectedCountryCode());
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    public String getSelectedCountryCodeWithPlus() {
        return "+" + getSelectedCountryCode();
    }

    public String getSelectedCountryEnglishName() {
        return getSelectedCountry().l();
    }

    public int getSelectedCountryFlagResourceId() {
        return getSelectedCountry().f20636e;
    }

    public String getSelectedCountryName() {
        return getSelectedCountry().f20634c;
    }

    public String getSelectedCountryNameCode() {
        return getSelectedCountry().f20632a.toUpperCase();
    }

    public TextView getTextView_selectedCountry() {
        return this.f20581h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
        F();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean h(boolean r5) {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r1 = r4.f20575e     // Catch: java.lang.Exception -> L37
            android.content.res.Resources r1 = r1.getResources()     // Catch: java.lang.Exception -> L37
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch: java.lang.Exception -> L37
            java.util.Locale r1 = r1.locale     // Catch: java.lang.Exception -> L37
            java.lang.String r1 = r1.getCountry()     // Catch: java.lang.Exception -> L37
            if (r1 == 0) goto L31
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Exception -> L37
            if (r2 != 0) goto L31
            boolean r2 = r4.s(r1)     // Catch: java.lang.Exception -> L37
            if (r2 != 0) goto L20
            goto L31
        L20:
            android.content.Context r2 = r4.getContext()     // Catch: java.lang.Exception -> L37
            com.hbb20.CountryCodePicker$Language r3 = r4.getLanguageToApply()     // Catch: java.lang.Exception -> L37
            com.hbb20.a r1 = com.hbb20.a.h(r2, r3, r1)     // Catch: java.lang.Exception -> L37
            r4.setSelectedCountry(r1)     // Catch: java.lang.Exception -> L37
            r5 = 1
            return r5
        L31:
            if (r5 == 0) goto L36
            r4.F()     // Catch: java.lang.Exception -> L37
        L36:
            return r0
        L37:
            r1 = move-exception
            r1.printStackTrace()
            if (r5 == 0) goto L40
            r4.F()
        L40:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hbb20.CountryCodePicker.h(boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
        F();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean i(boolean r5) {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r1 = r4.f20575e     // Catch: java.lang.Exception -> L35
            java.lang.String r2 = "phone"
            java.lang.Object r1 = r1.getSystemService(r2)     // Catch: java.lang.Exception -> L35
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1     // Catch: java.lang.Exception -> L35
            java.lang.String r1 = r1.getNetworkCountryIso()     // Catch: java.lang.Exception -> L35
            if (r1 == 0) goto L2f
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Exception -> L35
            if (r2 != 0) goto L2f
            boolean r2 = r4.s(r1)     // Catch: java.lang.Exception -> L35
            if (r2 != 0) goto L1e
            goto L2f
        L1e:
            android.content.Context r2 = r4.getContext()     // Catch: java.lang.Exception -> L35
            com.hbb20.CountryCodePicker$Language r3 = r4.getLanguageToApply()     // Catch: java.lang.Exception -> L35
            com.hbb20.a r1 = com.hbb20.a.h(r2, r3, r1)     // Catch: java.lang.Exception -> L35
            r4.setSelectedCountry(r1)     // Catch: java.lang.Exception -> L35
            r5 = 1
            return r5
        L2f:
            if (r5 == 0) goto L34
            r4.F()     // Catch: java.lang.Exception -> L35
        L34:
            return r0
        L35:
            r1 = move-exception
            r1.printStackTrace()
            if (r5 == 0) goto L3e
            r4.F()
        L3e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hbb20.CountryCodePicker.i(boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
        F();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean j(boolean r5) {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r1 = r4.f20575e     // Catch: java.lang.Exception -> L35
            java.lang.String r2 = "phone"
            java.lang.Object r1 = r1.getSystemService(r2)     // Catch: java.lang.Exception -> L35
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1     // Catch: java.lang.Exception -> L35
            java.lang.String r1 = r1.getSimCountryIso()     // Catch: java.lang.Exception -> L35
            if (r1 == 0) goto L2f
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Exception -> L35
            if (r2 != 0) goto L2f
            boolean r2 = r4.s(r1)     // Catch: java.lang.Exception -> L35
            if (r2 != 0) goto L1e
            goto L2f
        L1e:
            android.content.Context r2 = r4.getContext()     // Catch: java.lang.Exception -> L35
            com.hbb20.CountryCodePicker$Language r3 = r4.getLanguageToApply()     // Catch: java.lang.Exception -> L35
            com.hbb20.a r1 = com.hbb20.a.h(r2, r3, r1)     // Catch: java.lang.Exception -> L35
            r4.setSelectedCountry(r1)     // Catch: java.lang.Exception -> L35
            r5 = 1
            return r5
        L2f:
            if (r5 == 0) goto L34
            r4.F()     // Catch: java.lang.Exception -> L35
        L34:
            return r0
        L35:
            r1 = move-exception
            r1.printStackTrace()
            if (r5 == 0) goto L3e
            r4.F()
        L3e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hbb20.CountryCodePicker.j(boolean):boolean");
    }

    boolean n() {
        return this.f20590l0;
    }

    boolean o() {
        return this.f20588k0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        com.hbb20.e.b();
        super.onDetachedFromWindow();
    }

    boolean p() {
        return this.f20586j0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean q() {
        return this.f20617z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r() {
        return this.f20584i0;
    }

    public void setArrowColor(int i10) {
        this.S = i10;
        if (i10 == -99) {
            int i11 = this.R;
            if (i11 != -99) {
                this.f20587k.setColorFilter(i11, PorterDuff.Mode.SRC_IN);
                return;
            }
            return;
        }
        this.f20587k.setColorFilter(i10, PorterDuff.Mode.SRC_IN);
    }

    public void setArrowSize(int i10) {
        if (i10 > 0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f20587k.getLayoutParams();
            layoutParams.width = i10;
            layoutParams.height = i10;
            this.f20587k.setLayoutParams(layoutParams);
        }
    }

    public void setAutoDetectedCountry(boolean z10) {
        boolean z11 = false;
        for (int i10 = 0; i10 < this.f20609v.representation.length(); i10++) {
            try {
                switch (this.f20609v.representation.charAt(i10)) {
                    case '1':
                        z11 = j(false);
                        break;
                    case '2':
                        z11 = i(false);
                        break;
                    case '3':
                        z11 = h(false);
                        break;
                }
                if (z11) {
                    if (z11 && z10) {
                        F();
                        return;
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                Log.w(H0, "setAutoDetectCountry: Exception" + e10.getMessage());
                if (z10) {
                    F();
                    return;
                }
                return;
            }
        }
        if (z11) {
        }
    }

    public void setCcpClickable(boolean z10) {
        this.f20586j0 = z10;
        if (!z10) {
            this.f20599q.setOnClickListener(null);
            this.f20599q.setClickable(false);
            this.f20599q.setEnabled(false);
            return;
        }
        this.f20599q.setOnClickListener(this.G0);
        this.f20599q.setClickable(true);
        this.f20599q.setEnabled(true);
    }

    public void setCcpDialogShowFlag(boolean z10) {
        this.E = z10;
    }

    public void setCcpDialogShowNameCode(boolean z10) {
        this.K = z10;
    }

    public void setCcpDialogShowPhoneCode(boolean z10) {
        this.f20617z = z10;
    }

    public void setCcpDialogShowTitle(boolean z10) {
        this.D = z10;
    }

    public void setContentColor(int i10) {
        this.R = i10;
        this.f20581h.setTextColor(i10);
        if (this.S == -99) {
            this.f20587k.setColorFilter(this.R, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setCountryAutoDetectionPref(AutoDetectionPref autoDetectionPref) {
        this.f20609v = autoDetectionPref;
    }

    public void setCountryForNameCode(String str) {
        com.hbb20.a h10 = com.hbb20.a.h(getContext(), getLanguageToApply(), str);
        if (h10 == null) {
            if (this.f20597p == null) {
                this.f20597p = com.hbb20.a.c(getContext(), getLanguageToApply(), this.W, this.f20571c);
            }
            setSelectedCountry(this.f20597p);
            return;
        }
        setSelectedCountry(h10);
    }

    public void setCountryForPhoneCode(int i10) {
        com.hbb20.a c10 = com.hbb20.a.c(getContext(), getLanguageToApply(), this.W, i10);
        if (c10 == null) {
            if (this.f20597p == null) {
                this.f20597p = com.hbb20.a.c(getContext(), getLanguageToApply(), this.W, this.f20571c);
            }
            setSelectedCountry(this.f20597p);
            return;
        }
        setSelectedCountry(c10);
    }

    public void setCountryPreference(String str) {
        this.f20570b0 = str;
    }

    public void setCurrentTextGravity(TextGravity textGravity) {
        this.f20603s = textGravity;
        f(textGravity.enumIndex);
    }

    public void setCustomMasterCountries(String str) {
        this.f20576e0 = str;
    }

    void setCustomMasterCountriesList(List<com.hbb20.a> list) {
        this.f20574d0 = list;
    }

    public void setDefaultCountryUsingNameCode(String str) {
        com.hbb20.a h10 = com.hbb20.a.h(getContext(), getLanguageToApply(), str);
        if (h10 != null) {
            this.f20573d = h10.s();
            setDefaultCountry(h10);
        }
    }

    @Deprecated
    public void setDefaultCountryUsingPhoneCode(int i10) {
        com.hbb20.a c10 = com.hbb20.a.c(getContext(), getLanguageToApply(), this.W, i10);
        if (c10 != null) {
            this.f20571c = i10;
            setDefaultCountry(c10);
        }
    }

    public void setDetectCountryWithAreaCode(boolean z10) {
        this.J = z10;
        J();
    }

    public void setDialogBackground(int i10) {
        this.f20616y0 = i10;
    }

    public void setDialogBackgroundColor(int i10) {
        this.f20618z0 = i10;
    }

    public void setDialogCornerRaius(float f10) {
        this.D0 = f10;
    }

    public void setDialogKeyboardAutoPopup(boolean z10) {
        this.f20584i0 = z10;
    }

    public void setDialogSearchEditTextTintColor(int i10) {
        this.B0 = i10;
    }

    public void setDialogTextColor(int i10) {
        this.A0 = i10;
    }

    public void setDialogTypeFace(Typeface typeface) {
        try {
            this.U = typeface;
            this.V = -99;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    void setEditText_registeredCarrierNumber(EditText editText) {
        this.f20583i = editText;
        if (editText.getHint() != null) {
            this.f20605t = this.f20583i.getHint().toString();
        }
        M();
        J();
        K();
    }

    public void setExcludedCountries(String str) {
        this.f20578f0 = str;
        C();
    }

    public void setFastScrollerBubbleColor(int i10) {
        this.f20572c0 = i10;
    }

    public void setFastScrollerBubbleTextAppearance(int i10) {
        this.C0 = i10;
    }

    public void setFastScrollerHandleColor(int i10) {
        this.f20614x0 = i10;
    }

    public void setFlagBorderColor(int i10) {
        this.T = i10;
        this.f20591m.setBackgroundColor(i10);
    }

    public void setFlagSize(int i10) {
        this.f20589l.getLayoutParams().height = i10;
        this.f20589l.requestLayout();
    }

    public void setFullNumber(String str) {
        com.hbb20.a i10 = com.hbb20.a.i(getContext(), getLanguageToApply(), this.W, str);
        if (i10 == null) {
            i10 = getDefaultCountry();
        }
        setSelectedCountry(i10);
        String g10 = g(str, i10);
        if (getEditText_registeredCarrierNumber() != null) {
            getEditText_registeredCarrierNumber().setText(g10);
            J();
            return;
        }
        Log.w(H0, "EditText for carrier number is not registered. Register it using registerCarrierNumberEditText() before getFullNumber() or setFullNumber().");
    }

    public void setHintExampleNumberEnabled(boolean z10) {
        this.f20594n0 = z10;
        K();
    }

    public void setHintExampleNumberType(PhoneNumberType phoneNumberType) {
        this.P = phoneNumberType;
        K();
    }

    public void setImageViewFlag(ImageView imageView) {
        this.f20589l = imageView;
    }

    public void setInternationalFormattingOnly(boolean z10) {
        this.O = z10;
        if (this.f20583i != null) {
            J();
        }
    }

    void setLanguageToApply(Language language) {
        this.f20582h0 = language;
    }

    public void setNumberAutoFormattingEnabled(boolean z10) {
        this.f20592m0 = z10;
        if (this.f20583i != null) {
            J();
        }
    }

    public void setPhoneNumberValidityChangeListener(i iVar) {
        if (this.f20583i != null && iVar != null) {
            boolean w10 = w();
            this.f20602r0 = w10;
            iVar.a(w10);
        }
    }

    public void setSearchAllowed(boolean z10) {
        this.F = z10;
    }

    void setSelectedCountry(com.hbb20.a aVar) {
        com.hbb20.c cVar = this.f20567a;
        if (cVar != null && cVar.a(aVar) != null) {
            this.f20581h.setContentDescription(this.f20567a.a(aVar));
        }
        this.f20606t0 = false;
        String str = "";
        this.f20608u0 = "";
        if (aVar == null && (aVar = com.hbb20.a.c(getContext(), getLanguageToApply(), this.W, this.f20571c)) == null) {
            return;
        }
        this.f20595o = aVar;
        if (this.A && this.M) {
            if (isInEditMode()) {
                if (this.N) {
                    str = "🏁\u200b ";
                } else {
                    str = "" + com.hbb20.a.m(aVar) + "\u200b ";
                }
            } else {
                str = "" + com.hbb20.a.m(aVar) + "  ";
            }
        }
        if (this.B) {
            str = str + aVar.r();
        }
        if (this.f20613x) {
            if (this.B) {
                str = str + " (" + aVar.s().toUpperCase() + ")";
            } else {
                str = str + TokenAuthenticationScheme.SCHEME_DELIMITER + aVar.s().toUpperCase();
            }
        }
        if (this.f20615y) {
            if (str.length() > 0) {
                str = str + "  ";
            }
            str = str + "+" + aVar.u();
        }
        this.f20581h.setText(str);
        if (!this.A && str.length() == 0) {
            this.f20581h.setText(str + "+" + aVar.u());
        }
        this.f20589l.setImageResource(aVar.n());
        J();
        K();
        EditText editText = this.f20583i;
        this.f20606t0 = true;
        if (this.f20612w0) {
            try {
                editText.setSelection(this.f20610v0);
                this.f20612w0 = false;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        I();
    }

    public void setShowFastScroller(boolean z10) {
        this.C = z10;
    }

    public void setShowPhoneCode(boolean z10) {
        this.f20615y = z10;
        setSelectedCountry(this.f20595o);
    }

    public void setTalkBackTextProvider(com.hbb20.c cVar) {
        this.f20567a = cVar;
        setSelectedCountry(this.f20595o);
    }

    public void setTextSize(int i10) {
        if (i10 > 0) {
            this.f20581h.setTextSize(0, i10);
            setArrowSize(i10);
            setFlagSize(i10);
        }
    }

    public void setTextView_selectedCountry(TextView textView) {
        this.f20581h = textView;
    }

    public void setTypeFace(Typeface typeface) {
        try {
            this.f20581h.setTypeface(typeface);
            setDialogTypeFace(typeface);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public boolean t() {
        return this.F;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean u() {
        return this.H;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean v() {
        return this.C;
    }

    public boolean w() {
        if (getEditText_registeredCarrierNumber() != null && getEditText_registeredCarrierNumber().getText().length() != 0) {
            PhoneNumberUtil phoneUtil = getPhoneUtil();
            return getPhoneUtil().M(phoneUtil.a0("+" + this.f20595o.u() + getEditText_registeredCarrierNumber().getText().toString(), this.f20595o.s()));
        }
        if (getEditText_registeredCarrierNumber() == null) {
            Toast.makeText(this.f20575e, "No editText for Carrier number found.", 0).show();
        }
        return false;
    }

    public void x() {
        y(null);
    }

    public void y(String str) {
        com.hbb20.e.e(this.f20601r, str);
    }

    /* loaded from: classes2.dex */
    public enum Language {
        AFRIKAANS("af"),
        ARABIC("ar"),
        BENGALI("bn"),
        CHINESE_SIMPLIFIED("zh", "CN", "Hans"),
        CHINESE_TRADITIONAL("zh", "TW", "Hant"),
        CZECH("cs"),
        DANISH("da"),
        DUTCH("nl"),
        ENGLISH("en"),
        FARSI("fa"),
        FRENCH("fr"),
        GERMAN("de"),
        GREEK("el"),
        GUJARATI("gu"),
        HEBREW("iw"),
        HINDI("hi"),
        INDONESIA("in"),
        ITALIAN("it"),
        JAPANESE("ja"),
        KAZAKH("kk"),
        KOREAN("ko"),
        MARATHI("mr"),
        POLISH("pl"),
        PORTUGUESE("pt"),
        PUNJABI("pa"),
        RUSSIAN("ru"),
        SLOVAK("sk"),
        SLOVENIAN("si"),
        SPANISH("es"),
        SWEDISH("sv"),
        TAGALOG("tl"),
        THAI("th"),
        TURKISH("tr"),
        UKRAINIAN("uk"),
        URDU("ur"),
        UZBEK("uz"),
        VIETNAMESE("vi");
        
        private String code;
        private String country;
        private String script;

        Language(String str, String str2, String str3) {
            this.code = str;
            this.country = str2;
            this.script = str3;
        }

        public static Language forCountryNameCode(String str) {
            Language[] values;
            Language language = ENGLISH;
            for (Language language2 : values()) {
                if (language2.code.equals(str)) {
                    language = language2;
                }
            }
            return language;
        }

        public String getCode() {
            return this.code;
        }

        public String getCountry() {
            return this.country;
        }

        public String getScript() {
            return this.script;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public void setCountry(String str) {
            this.country = str;
        }

        public void setScript(String str) {
            this.script = str;
        }

        Language(String str) {
            this.code = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        String f20620a = null;

        b() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            com.hbb20.a selectedCountry = CountryCodePicker.this.getSelectedCountry();
            if (selectedCountry != null) {
                String str = this.f20620a;
                if (str == null || !str.equals(charSequence.toString())) {
                    CountryCodePicker countryCodePicker = CountryCodePicker.this;
                    if (countryCodePicker.f20606t0) {
                        if (countryCodePicker.E0 != null) {
                            String obj = CountryCodePicker.this.getEditText_registeredCarrierNumber().getText().toString();
                            if (obj.length() >= CountryCodePicker.this.E0.f20639b) {
                                String Y = PhoneNumberUtil.Y(obj);
                                if (Y.length() >= CountryCodePicker.this.E0.f20639b) {
                                    String substring = Y.substring(0, CountryCodePicker.this.E0.f20639b);
                                    if (!substring.equals(CountryCodePicker.this.f20608u0)) {
                                        com.hbb20.b bVar = CountryCodePicker.this.E0;
                                        CountryCodePicker countryCodePicker2 = CountryCodePicker.this;
                                        com.hbb20.a d10 = bVar.d(countryCodePicker2.f20575e, countryCodePicker2.getLanguageToApply(), substring);
                                        if (!d10.equals(selectedCountry)) {
                                            CountryCodePicker countryCodePicker3 = CountryCodePicker.this;
                                            countryCodePicker3.f20612w0 = true;
                                            countryCodePicker3.f20610v0 = Selection.getSelectionEnd(charSequence);
                                            CountryCodePicker.this.setSelectedCountry(d10);
                                        }
                                        CountryCodePicker.this.f20608u0 = substring;
                                    }
                                }
                            }
                        }
                        this.f20620a = charSequence.toString();
                    }
                }
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public void setAutoDetectionFailureListener(g gVar) {
    }

    public void setCustomDialogTextProvider(e eVar) {
    }

    public void setDialogEventsListener(f fVar) {
    }

    public void setOnCountryChangeListener(h hVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            CountryCodePicker.d(CountryCodePicker.this);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
