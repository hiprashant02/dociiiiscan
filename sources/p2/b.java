package p2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.k;
import com.afollestad.materialdialogs.R$attr;
import java.lang.reflect.Field;
/* compiled from: MDTintHelper.java */
/* loaded from: classes.dex */
public class b {
    private static ColorStateList a(Context context, int i10) {
        int i11 = R$attr.colorControlNormal;
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{-16842919, -16842908}, new int[0]}, new int[]{r2.a.l(context, i11), r2.a.l(context, i11), i10});
    }

    private static void b(EditText editText, int i10) {
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i11 = declaredField.getInt(editText);
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(editText);
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            Drawable[] drawableArr = {androidx.core.content.b.getDrawable(editText.getContext(), i11), androidx.core.content.b.getDrawable(editText.getContext(), i11)};
            drawableArr[0].setColorFilter(i10, PorterDuff.Mode.SRC_IN);
            drawableArr[1].setColorFilter(i10, PorterDuff.Mode.SRC_IN);
            declaredField3.set(obj, drawableArr);
        } catch (NoSuchFieldException e10) {
            Log.d("MDTintHelper", "Device issue with cursor tinting: " + e10.getMessage());
            e10.printStackTrace();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public static void c(CheckBox checkBox, int i10) {
        int d10 = r2.a.d(checkBox.getContext());
        d(checkBox, new ColorStateList(new int[][]{new int[]{16842910, -16842912}, new int[]{16842910, 16842912}, new int[]{-16842910, -16842912}, new int[]{-16842910, 16842912}}, new int[]{r2.a.l(checkBox.getContext(), R$attr.colorControlNormal), i10, d10, d10}));
    }

    public static void d(CheckBox checkBox, ColorStateList colorStateList) {
        checkBox.setButtonTintList(colorStateList);
    }

    public static void e(EditText editText, int i10) {
        ColorStateList a10 = a(editText.getContext(), i10);
        if (editText instanceof k) {
            ((k) editText).setSupportBackgroundTintList(a10);
        } else {
            editText.setBackgroundTintList(a10);
        }
        b(editText, i10);
    }

    public static void f(RadioButton radioButton, int i10) {
        int d10 = r2.a.d(radioButton.getContext());
        g(radioButton, new ColorStateList(new int[][]{new int[]{16842910, -16842912}, new int[]{16842910, 16842912}, new int[]{-16842910, -16842912}, new int[]{-16842910, 16842912}}, new int[]{r2.a.l(radioButton.getContext(), R$attr.colorControlNormal), i10, d10, d10}));
    }

    public static void g(RadioButton radioButton, ColorStateList colorStateList) {
        radioButton.setButtonTintList(colorStateList);
    }

    public static void h(SeekBar seekBar, int i10) {
        ColorStateList valueOf = ColorStateList.valueOf(i10);
        seekBar.setThumbTintList(valueOf);
        seekBar.setProgressTintList(valueOf);
    }
}
