package com.hbb20;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.view.t3;
import androidx.core.view.w4;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.futuremind.recyclerviewfastscroll.FastScroller;
import java.lang.reflect.Field;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CountryCodeDialog.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static final Field f20664a;

    /* renamed from: b  reason: collision with root package name */
    private static final Field f20665b;

    /* renamed from: c  reason: collision with root package name */
    private static final Field f20666c;

    /* renamed from: d  reason: collision with root package name */
    static Dialog f20667d;

    /* renamed from: e  reason: collision with root package name */
    static Context f20668e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CountryCodeDialog.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.f20667d.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CountryCodeDialog.java */
    /* loaded from: classes2.dex */
    public class b implements DialogInterface.OnDismissListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CountryCodePicker f20669a;

        b(CountryCodePicker countryCodePicker) {
            this.f20669a = countryCodePicker;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            e.d(e.f20668e);
            this.f20669a.getDialogEventsListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CountryCodeDialog.java */
    /* loaded from: classes2.dex */
    public class c implements DialogInterface.OnCancelListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CountryCodePicker f20670a;

        c(CountryCodePicker countryCodePicker) {
            this.f20670a = countryCodePicker;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            e.d(e.f20668e);
            this.f20670a.getDialogEventsListener();
        }
    }

    static {
        Field field;
        Field field2;
        Field field3;
        boolean z10 = true;
        try {
            field2 = TextView.class.getDeclaredField("mCursorDrawableRes");
            try {
                field2.setAccessible(true);
                field = TextView.class.getDeclaredField("mEditor");
                try {
                    field.setAccessible(true);
                    field3 = field.getType().getDeclaredField("mCursorDrawable");
                    try {
                        field3.setAccessible(true);
                        z10 = false;
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    field3 = null;
                }
            } catch (Exception unused3) {
                field = null;
                field3 = null;
            }
        } catch (Exception unused4) {
            field = null;
            field2 = null;
            field3 = null;
        }
        if (z10) {
            f20664a = null;
            f20665b = null;
            f20666c = null;
            return;
        }
        f20664a = field;
        f20665b = field3;
        f20666c = field2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b() {
        Dialog dialog = f20667d;
        if (dialog != null) {
            dialog.dismiss();
        }
        f20667d = null;
        f20668e = null;
    }

    private static Drawable c(Context context, int i10) {
        return context.getDrawable(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Context context) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
            View currentFocus = activity.getCurrentFocus();
            if (currentFocus == null) {
                currentFocus = new View(activity);
            }
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    public static void e(CountryCodePicker countryCodePicker, String str) {
        boolean z10;
        int i10;
        f20668e = countryCodePicker.getContext();
        f20667d = new Dialog(f20668e);
        countryCodePicker.C();
        countryCodePicker.E();
        List<com.hbb20.a> j10 = com.hbb20.a.j(f20668e, countryCodePicker);
        f20667d.requestWindowFeature(1);
        f20667d.getWindow().setContentView(R$layout.layout_picker_dialog);
        f20667d.getWindow().setBackgroundDrawable(androidx.core.content.b.getDrawable(f20668e, 17170445));
        RecyclerView recyclerView = (RecyclerView) f20667d.findViewById(R$id.recycler_countryDialog);
        TextView textView = (TextView) f20667d.findViewById(R$id.textView_title);
        RelativeLayout relativeLayout = (RelativeLayout) f20667d.findViewById(R$id.rl_query_holder);
        ImageView imageView = (ImageView) f20667d.findViewById(R$id.img_clear_query);
        EditText editText = (EditText) f20667d.findViewById(R$id.editText_search);
        TextView textView2 = (TextView) f20667d.findViewById(R$id.textView_noresult);
        CardView cardView = (CardView) f20667d.findViewById(R$id.cardViewRoot);
        ImageView imageView2 = (ImageView) f20667d.findViewById(R$id.img_dismiss);
        if (countryCodePicker.t() && countryCodePicker.r()) {
            new w4(f20667d.getWindow(), editText).f(t3.m.b());
            editText.requestFocus();
        } else {
            f20667d.getWindow().setSoftInputMode(2);
        }
        try {
            if (countryCodePicker.getDialogTypeFace() != null) {
                if (countryCodePicker.getDialogTypeFaceStyle() != -99) {
                    textView2.setTypeface(countryCodePicker.getDialogTypeFace(), countryCodePicker.getDialogTypeFaceStyle());
                    editText.setTypeface(countryCodePicker.getDialogTypeFace(), countryCodePicker.getDialogTypeFaceStyle());
                    textView.setTypeface(countryCodePicker.getDialogTypeFace(), countryCodePicker.getDialogTypeFaceStyle());
                } else {
                    textView2.setTypeface(countryCodePicker.getDialogTypeFace());
                    editText.setTypeface(countryCodePicker.getDialogTypeFace());
                    textView.setTypeface(countryCodePicker.getDialogTypeFace());
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (countryCodePicker.getDialogBackgroundColor() != 0) {
            cardView.setCardBackgroundColor(countryCodePicker.getDialogBackgroundColor());
        }
        if (countryCodePicker.getDialogBackgroundResId() != 0) {
            cardView.setBackgroundResource(countryCodePicker.getDialogBackgroundResId());
        }
        cardView.setRadius(countryCodePicker.getDialogCornerRadius());
        if (countryCodePicker.u()) {
            imageView2.setVisibility(0);
            imageView2.setOnClickListener(new a());
        } else {
            imageView2.setVisibility(8);
        }
        if (!countryCodePicker.getCcpDialogShowTitle()) {
            textView.setVisibility(8);
        }
        if (countryCodePicker.getDialogTextColor() != 0) {
            int dialogTextColor = countryCodePicker.getDialogTextColor();
            imageView.setColorFilter(dialogTextColor);
            imageView2.setColorFilter(dialogTextColor);
            textView.setTextColor(dialogTextColor);
            textView2.setTextColor(dialogTextColor);
            editText.setTextColor(dialogTextColor);
            editText.setHintTextColor(Color.argb(100, Color.red(dialogTextColor), Color.green(dialogTextColor), Color.blue(dialogTextColor)));
        }
        if (countryCodePicker.getDialogSearchEditTextTintColor() != 0) {
            editText.setBackgroundTintList(ColorStateList.valueOf(countryCodePicker.getDialogSearchEditTextTintColor()));
            f(editText, countryCodePicker.getDialogSearchEditTextTintColor());
        }
        textView.setText(countryCodePicker.getDialogTitle());
        editText.setHint(countryCodePicker.getSearchHintText());
        textView2.setText(countryCodePicker.getNoResultACK());
        if (!countryCodePicker.t()) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) recyclerView.getLayoutParams();
            layoutParams.height = -2;
            recyclerView.setLayoutParams(layoutParams);
        }
        d dVar = new d(f20668e, j10, countryCodePicker, relativeLayout, editText, textView2, f20667d, imageView);
        recyclerView.setLayoutManager(new LinearLayoutManager(f20668e));
        recyclerView.setAdapter(dVar);
        FastScroller fastScroller = (FastScroller) f20667d.findViewById(R$id.fastscroll);
        fastScroller.setRecyclerView(recyclerView);
        if (countryCodePicker.v()) {
            if (countryCodePicker.getFastScrollerBubbleColor() != 0) {
                fastScroller.setBubbleColor(countryCodePicker.getFastScrollerBubbleColor());
            }
            if (countryCodePicker.getFastScrollerHandleColor() != 0) {
                fastScroller.setHandleColor(countryCodePicker.getFastScrollerHandleColor());
            }
            if (countryCodePicker.getFastScrollerBubbleTextAppearance() != 0) {
                try {
                    fastScroller.setBubbleTextAppearance(countryCodePicker.getFastScrollerBubbleTextAppearance());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        } else {
            fastScroller.setVisibility(8);
        }
        f20667d.setOnDismissListener(new b(countryCodePicker));
        f20667d.setOnCancelListener(new c(countryCodePicker));
        if (str != null) {
            List<com.hbb20.a> list = countryCodePicker.W;
            if (list != null) {
                for (com.hbb20.a aVar : list) {
                    if (aVar.f20632a.equalsIgnoreCase(str)) {
                        z10 = true;
                        break;
                    }
                }
            }
            z10 = false;
            if (!z10) {
                List<com.hbb20.a> list2 = countryCodePicker.W;
                if (list2 != null && list2.size() > 0) {
                    i10 = countryCodePicker.W.size() + 1;
                } else {
                    i10 = 0;
                }
                int i11 = 0;
                while (true) {
                    if (i11 >= j10.size()) {
                        break;
                    } else if (j10.get(i11).f20632a.equalsIgnoreCase(str)) {
                        recyclerView.t1(i11 + i10);
                        break;
                    } else {
                        i11++;
                    }
                }
            }
        }
        f20667d.show();
        countryCodePicker.getDialogEventsListener();
    }

    static void f(EditText editText, int i10) {
        Field field = f20665b;
        if (field == null) {
            return;
        }
        try {
            Drawable c10 = c(editText.getContext(), f20666c.getInt(editText));
            c10.setColorFilter(i10, PorterDuff.Mode.SRC_IN);
            field.set(f20664a.get(editText), new Drawable[]{c10, c10});
        } catch (Exception unused) {
        }
    }
}
