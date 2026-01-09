package com.inmobi.media;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import com.inmobi.media.Ua;
import com.inmobi.media.Ya;
/* loaded from: classes4.dex */
public final class Ua extends WebChromeClient {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ya f21998a;

    public Ua(Ya ya2) {
        this.f21998a = ya2;
    }

    public static final boolean a(View view, MotionEvent motionEvent) {
        return true;
    }

    public static final void b(JsResult result, DialogInterface dialogInterface, int i10) {
        kotlin.jvm.internal.r.g(result, "$result");
        result.confirm();
    }

    public static final void c(JsResult result, DialogInterface dialogInterface, int i10) {
        kotlin.jvm.internal.r.g(result, "$result");
        result.cancel();
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        Bitmap defaultVideoPoster = super.getDefaultVideoPoster();
        if (defaultVideoPoster == null) {
            return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }
        return defaultVideoPoster;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage cm2) {
        kotlin.jvm.internal.r.g(cm2, "cm");
        String str = cm2.message() + " -- From line " + cm2.lineNumber() + " of " + cm2.sourceId();
        InterfaceC0879f5 interfaceC0879f5 = this.f21998a.f22137i;
        if (interfaceC0879f5 != null) {
            String str2 = Ya.P0;
            ((C0894g5) interfaceC0879f5).c(str2, AbstractC0955k6.a(str2, "access$getTAG$cp(...)", "Console message:", str));
            return true;
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(final String origin, final GeolocationPermissions.Callback callback) {
        kotlin.jvm.internal.r.g(origin, "origin");
        kotlin.jvm.internal.r.g(callback, "callback");
        if (this.f21998a.f22141k.get() != null) {
            new AlertDialog.Builder((Context) this.f21998a.f22141k.get()).setTitle("Location Permission").setMessage("Allow location access").setPositiveButton(17039370, new DialogInterface.OnClickListener() { // from class: af.m3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    Ua.a(callback, origin, dialogInterface, i10);
                }
            }).setNegativeButton(17039360, new DialogInterface.OnClickListener() { // from class: af.n3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    Ua.b(callback, origin, dialogInterface, i10);
                }
            }).create().show();
        }
        super.onGeolocationPermissionsShowPrompt(origin, callback);
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        a();
        super.onHideCustomView();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView view, String url, String message, final JsResult result) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(message, "message");
        kotlin.jvm.internal.r.g(result, "result");
        InterfaceC0879f5 interfaceC0879f5 = this.f21998a.f22137i;
        if (interfaceC0879f5 != null) {
            String str = Ya.P0;
            kotlin.jvm.internal.r.f(str, "access$getTAG$cp(...)");
            ((C0894g5) interfaceC0879f5).a(str, "jsAlert called with: " + message + url);
        }
        if (Ya.a(this.f21998a, result)) {
            Activity fullScreenActivity = this.f21998a.getFullScreenActivity();
            if (fullScreenActivity != null) {
                new AlertDialog.Builder(fullScreenActivity).setMessage(message).setTitle(url).setPositiveButton(17039370, new DialogInterface.OnClickListener() { // from class: af.o3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        Ua.a(result, dialogInterface, i10);
                    }
                }).setCancelable(false).create().show();
                return true;
            }
            result.cancel();
            return true;
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView view, String url, String message, final JsResult result) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(message, "message");
        kotlin.jvm.internal.r.g(result, "result");
        InterfaceC0879f5 interfaceC0879f5 = this.f21998a.f22137i;
        if (interfaceC0879f5 != null) {
            String str = Ya.P0;
            kotlin.jvm.internal.r.f(str, "access$getTAG$cp(...)");
            ((C0894g5) interfaceC0879f5).a(str, "jsConfirm called with: " + message + url);
        }
        if (Ya.a(this.f21998a, result)) {
            if (this.f21998a.getFullScreenActivity() != null) {
                new AlertDialog.Builder(this.f21998a.getFullScreenActivity()).setMessage(message).setPositiveButton(17039370, new DialogInterface.OnClickListener() { // from class: af.p3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        Ua.b(result, dialogInterface, i10);
                    }
                }).setNegativeButton(17039360, new DialogInterface.OnClickListener() { // from class: af.q3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        Ua.c(result, dialogInterface, i10);
                    }
                }).create().show();
                return true;
            }
            result.cancel();
            return true;
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView view, String url, String message, String defaultValue, JsPromptResult result) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(message, "message");
        kotlin.jvm.internal.r.g(defaultValue, "defaultValue");
        kotlin.jvm.internal.r.g(result, "result");
        InterfaceC0879f5 interfaceC0879f5 = this.f21998a.f22137i;
        if (interfaceC0879f5 != null) {
            String str = Ya.P0;
            kotlin.jvm.internal.r.f(str, "access$getTAG$cp(...)");
            ((C0894g5) interfaceC0879f5).a(str, "jsPrompt called with: " + message + url);
        }
        if (!Ya.a(this.f21998a, result)) {
            return true;
        }
        if (this.f21998a.getFullScreenActivity() == null) {
            result.cancel();
            return true;
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21998a.f22137i;
        if (interfaceC0879f5 != null) {
            String str = Ya.P0;
            ((C0894g5) interfaceC0879f5).c(str, AbstractC1144x8.a(str, "access$getTAG$cp(...)", "webview progress changed - ", i10));
        }
        super.onProgressChanged(webView, i10);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
        FrameLayout frameLayout;
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(callback, "callback");
        if (this.f21998a.f22141k.get() != null) {
            Ya ya2 = this.f21998a;
            ya2.I = view;
            ya2.J = callback;
            if (view != null) {
                view.setOnTouchListener(new View.OnTouchListener() { // from class: af.k3
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        return Ua.a(view2, motionEvent);
                    }
                });
            }
            Activity activity = (Activity) this.f21998a.f22141k.get();
            if (activity != null) {
                frameLayout = (FrameLayout) activity.findViewById(16908290);
            } else {
                frameLayout = null;
            }
            View view2 = this.f21998a.I;
            if (view2 != null) {
                view2.setBackgroundColor(-16777216);
            }
            if (frameLayout != null) {
                frameLayout.addView(this.f21998a.I, new AbsoluteLayout.LayoutParams(-1, -1, 0, 0));
            }
            View view3 = this.f21998a.I;
            if (view3 != null) {
                view3.requestFocus();
            }
            final Ya ya3 = this.f21998a;
            View view4 = ya3.I;
            View.OnKeyListener onKeyListener = new View.OnKeyListener() { // from class: af.l3
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view5, int i10, KeyEvent keyEvent) {
                    return Ua.a(Ya.this, this, view5, i10, keyEvent);
                }
            };
            if (view4 != null) {
                view4.setOnKeyListener(onKeyListener);
            }
            if (view4 != null) {
                view4.setFocusable(true);
            }
            if (view4 != null) {
                view4.setFocusableInTouchMode(true);
            }
            if (view4 != null) {
                view4.requestFocus();
            }
        }
    }

    public static final void a(JsResult result, DialogInterface dialogInterface, int i10) {
        kotlin.jvm.internal.r.g(result, "$result");
        result.confirm();
    }

    public static final void b(GeolocationPermissions.Callback callback, String origin, DialogInterface dialogInterface, int i10) {
        kotlin.jvm.internal.r.g(callback, "$callback");
        kotlin.jvm.internal.r.g(origin, "$origin");
        callback.invoke(origin, false, false);
    }

    public static final boolean a(Ya this$0, Ua this$1, View view, int i10, KeyEvent keyEvent) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(this$1, "this$1");
        if (4 == keyEvent.getKeyCode() && keyEvent.getAction() == 0) {
            InterfaceC0879f5 interfaceC0879f5 = this$0.f22137i;
            if (interfaceC0879f5 != null) {
                String str = Ya.P0;
                kotlin.jvm.internal.r.f(str, "access$getTAG$cp(...)");
                ((C0894g5) interfaceC0879f5).a(str, "Back pressed when HTML5 video is playing.");
            }
            this$1.a();
            return true;
        }
        return false;
    }

    public final void a() {
        Ya ya2 = this.f21998a;
        if (ya2.I == null) {
            return;
        }
        WebChromeClient.CustomViewCallback customViewCallback = ya2.J;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
        Ya ya3 = this.f21998a;
        ya3.J = null;
        View view = ya3.I;
        if ((view != null ? view.getParent() : null) != null) {
            View view2 = this.f21998a.I;
            ViewParent parent = view2 != null ? view2.getParent() : null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.f21998a.I);
            }
            this.f21998a.I = null;
        }
    }

    public static final void a(GeolocationPermissions.Callback callback, String origin, DialogInterface dialogInterface, int i10) {
        kotlin.jvm.internal.r.g(callback, "$callback");
        kotlin.jvm.internal.r.g(origin, "$origin");
        callback.invoke(origin, true, false);
    }
}
