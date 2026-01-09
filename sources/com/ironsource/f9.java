package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public class f9 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f24338a = "SSA_CORE.SDKController.runFunction";

    public static String a(g9 g9Var) {
        return String.format("%1$s('%2$s%3$s'%4$s)", f24338a, g9Var.b(), a(g9Var.c()), b(g9Var));
    }

    private static String b(g9 g9Var) {
        if (g9Var.d() != null && g9Var.a() != null) {
            return String.format(", '%1$s', '%2$s'", g9Var.d(), g9Var.a());
        }
        return "";
    }

    private static String a(JSONObject jSONObject) {
        return (jSONObject == null || jSONObject.length() == 0) ? "" : jSONObject.toString();
    }
}
