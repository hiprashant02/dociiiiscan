package uj;

import java.util.MissingResourceException;
import java.util.ResourceBundle;
/* compiled from: Messages.java */
/* loaded from: classes5.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static ResourceBundle f53748a;

    public static String a(String str) {
        ResourceBundle resourceBundle = f53748a;
        if (resourceBundle == null) {
            return str;
        }
        try {
            return resourceBundle.getString(str);
        } catch (MissingResourceException unused) {
            return "Missing message: " + str;
        }
    }
}
