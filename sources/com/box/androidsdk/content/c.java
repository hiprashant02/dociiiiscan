package com.box.androidsdk.content;

import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.l;
import com.box.androidsdk.content.requests.n;
import com.box.androidsdk.content.requests.o;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
/* compiled from: BoxApiFolder.java */
/* loaded from: classes.dex */
public class c extends a {
    public c(BoxSession boxSession) {
        super(boxSession);
    }

    public l c(String str, String str2) {
        return new l(str, str2, g(), this.f9288a);
    }

    protected String d(String str) {
        return String.format(CommandParameters.APPLICATION_IDENTIFIER_FORMAT, g(), str);
    }

    protected String e(String str) {
        return d(str) + "/items";
    }

    public o f(String str) {
        o oVar = new o(str, d(str), e(str), this.f9288a);
        oVar.d(o.f9425h);
        return oVar;
    }

    protected String g() {
        return String.format("%s/folders", b());
    }

    public n h(String str) {
        return new n(str, e(str), this.f9288a);
    }
}
