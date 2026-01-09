package e1;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.core.util.i;
/* compiled from: EmojiEditTextHelper.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final b f41751a;

    /* renamed from: b  reason: collision with root package name */
    private int f41752b = Integer.MAX_VALUE;

    /* renamed from: c  reason: collision with root package name */
    private int f41753c = 0;

    /* compiled from: EmojiEditTextHelper.java */
    /* renamed from: e1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0510a extends b {

        /* renamed from: a  reason: collision with root package name */
        private final EditText f41754a;

        /* renamed from: b  reason: collision with root package name */
        private final g f41755b;

        C0510a(EditText editText, boolean z10) {
            this.f41754a = editText;
            g gVar = new g(editText, z10);
            this.f41755b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(e1.b.getInstance());
        }

        @Override // e1.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new e(keyListener);
        }

        @Override // e1.a.b
        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            if (inputConnection instanceof c) {
                return inputConnection;
            }
            return new c(this.f41754a, inputConnection, editorInfo);
        }

        @Override // e1.a.b
        void c(boolean z10) {
            this.f41755b.c(z10);
        }
    }

    /* compiled from: EmojiEditTextHelper.java */
    /* loaded from: classes.dex */
    static class b {
        b() {
        }

        KeyListener a(KeyListener keyListener) {
            throw null;
        }

        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            throw null;
        }

        void c(boolean z10) {
            throw null;
        }
    }

    public a(EditText editText, boolean z10) {
        i.h(editText, "editText cannot be null");
        this.f41751a = new C0510a(editText, z10);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f41751a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f41751a.b(inputConnection, editorInfo);
    }

    public void c(boolean z10) {
        this.f41751a.c(z10);
    }
}
