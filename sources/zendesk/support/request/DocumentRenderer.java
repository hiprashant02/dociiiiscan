package zendesk.support.request;

import android.content.Context;
import android.content.res.Resources;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.QuoteSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.util.Xml;
import android.view.View;
import bj.g;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.zendesk.logger.Logger;
import com.zendesk.sdk.R$color;
import com.zendesk.sdk.R$string;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kp.a;
import kp.b;
import okhttp3.HttpUrl;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import zendesk.core.ActionHandler;
import zendesk.core.ActionHandlerRegistry;
import zendesk.support.UiUtils;
/* loaded from: classes5.dex */
class DocumentRenderer {
    private final ActionHandlerRegistry actionHandlerRegistry;
    private final b configHelper;
    private final a configuration;
    private final Style.Factory styleFactory;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.DocumentRenderer$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type;

        static {
            int[] iArr = new int[Node.Type.values().length];
            $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type = iArr;
            try {
                iArr[Node.Type.B.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.H1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.H2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.H3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.H4.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.H5.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.H6.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.I.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.Code.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.A.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.P.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.Div.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.Br.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.Img.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.Li.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.Quote.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class Node {
        private final Map<String, String> attributes;
        private final List<Node> children;
        private final Node parent;
        private final String text;
        private final Type type;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes5.dex */
        public enum Type {
            B("b"),
            I("i"),
            Code("code"),
            H1("h1"),
            H2("h2"),
            H3("h3"),
            H4("h4"),
            H5("h5"),
            H6("h6"),
            Strong("strong"),
            U("u"),
            Em("em"),
            Br("br"),
            Hr("hr"),
            Div("div"),
            P("p"),
            Li("li"),
            A(dh.a.f41463a),
            Ol("ol"),
            Ul("ul"),
            Img("img"),
            Quote("blockquote"),
            Text("$text"),
            Document("$document"),
            Unknown("$unknown");
            
            private final String tag;

            Type(String str) {
                this.tag = str;
            }

            static Type forTag(String str) {
                Type[] values;
                for (Type type : values()) {
                    if (type.getTag().equalsIgnoreCase(str)) {
                        return type;
                    }
                }
                return Unknown;
            }

            public String getTag() {
                return this.tag;
            }
        }

        private Node(Type type, String str, List<Node> list, Node node, Map<String, String> map) {
            this.type = type;
            this.text = str;
            this.children = list;
            this.parent = node;
            this.attributes = map;
        }

        static Node withContent(Node node, String str, Map<String, String> map) {
            return new Node(Type.Text, str, new ArrayList(), node, map);
        }

        static Node withTag(String str, Node node, Map<String, String> map) {
            return new Node(Type.forTag(str), null, new ArrayList(), node, map);
        }

        void addChild(Node node) {
            this.children.add(node);
        }

        Map<String, String> getAttributes() {
            return this.attributes;
        }

        List<Node> getChildren() {
            return this.children;
        }

        public Node getParent() {
            return this.parent;
        }

        public CharSequence getText() {
            return this.text;
        }

        public Type getType() {
            return this.type;
        }
    }

    /* loaded from: classes5.dex */
    static class RichRenderingDocument {
        private final String fallbackText;
        private final Node tree;

        RichRenderingDocument(Node node, String str) {
            this.tree = node;
            this.fallbackText = str;
        }

        String getFallbackText() {
            return this.fallbackText;
        }

        Node getNodeTree() {
            return this.tree;
        }

        boolean isValid() {
            Node node = this.tree;
            if (node != null && !node.getChildren().isEmpty()) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public interface Style {

        /* loaded from: classes5.dex */
        public static class Bold implements Style {
            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                return SpannableHelper.applySpans(SpannableHelper.foldStrings(list), new StyleSpan(1));
            }
        }

        /* loaded from: classes5.dex */
        public static class Br implements Style {
            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                return SpannableHelper.foldStrings(Arrays.asList(SpannableHelper.foldStrings(list), g.f7718b));
            }
        }

        /* loaded from: classes5.dex */
        public static class CodeSpan implements Style {
            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                return SpannableHelper.applySpans(SpannableHelper.foldStrings(list), new TypefaceSpan("monospace"));
            }
        }

        /* loaded from: classes5.dex */
        public static class Factory {
            private final Context context;

            Factory(Context context) {
                this.context = context;
            }

            Style getStyleForType(Node.Type type) {
                switch (AnonymousClass1.$SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[type.ordinal()]) {
                    case 1:
                        return new Bold();
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return new Header();
                    case 8:
                        return new Italic();
                    case 9:
                        return new CodeSpan();
                    case 10:
                        return new Link();
                    case 11:
                    case 12:
                    case 13:
                        return new Br();
                    case 14:
                        return new Image(this.context.getResources());
                    case 15:
                        return new Li();
                    case 16:
                        return new QuotationSpan(UiUtils.themeAttributeToColor(16842906, this.context, R$color.zs_fallback_text_color));
                    default:
                        return new Unknown();
                }
            }

            Spannable getStyledText(CharSequence charSequence) {
                if (charSequence != null) {
                    return new SpannableString(charSequence.toString().replaceAll("&nbsp;", TokenAuthenticationScheme.SCHEME_DELIMITER));
                }
                return new SpannableString("");
            }
        }

        /* loaded from: classes5.dex */
        public static class Header extends Bold {
            @Override // zendesk.support.request.DocumentRenderer.Style.Bold, zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                return SpannableHelper.foldStrings(Arrays.asList(super.applyStyle(list, map), g.f7718b));
            }
        }

        /* loaded from: classes5.dex */
        public static class Image implements Style {
            private final Resources resources;

            Image(Resources resources) {
                this.resources = resources;
            }

            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                String str = map.get("src");
                String str2 = "Image";
                if (str != null && !str.isEmpty()) {
                    String queryParameter = HttpUrl.parse(str).queryParameter("name");
                    String string = this.resources.getString(R$string.request_message_inline_image_title_format);
                    Object[] objArr = new Object[1];
                    if (queryParameter != null) {
                        str2 = queryParameter;
                    }
                    objArr[0] = str2;
                    return SpannableHelper.applySpans(new SpannableString(String.format(string, objArr)), new URLSpan(str));
                }
                return SpannableHelper.applySpans(new SpannableString("Image"), new Object[0]);
            }
        }

        /* loaded from: classes5.dex */
        public static class Italic implements Style {
            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                return SpannableHelper.applySpans(SpannableHelper.foldStrings(list), new StyleSpan(2));
            }
        }

        /* loaded from: classes5.dex */
        public static class Li implements Style {
            public static final String INDEX_ATTRIBUTE = "_index";
            public static final String PARENT_ATTRIBUTE = "_parent";
            public static final String UNICODE_BULLET = "•";

            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                String str;
                String str2 = "";
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                if (map == null || !map.containsKey(PARENT_ATTRIBUTE)) {
                    str = "";
                } else {
                    str = map.get(PARENT_ATTRIBUTE);
                }
                if (map != null && map.containsKey(INDEX_ATTRIBUTE)) {
                    str2 = map.get(INDEX_ATTRIBUTE);
                }
                for (CharSequence charSequence : list) {
                    if (g.b(str)) {
                        if (str.equalsIgnoreCase("ol")) {
                            spannableStringBuilder.append((CharSequence) str2);
                            if (g.b(str2)) {
                                spannableStringBuilder.append((CharSequence) ". ");
                            }
                        } else if (str.equalsIgnoreCase("ul")) {
                            spannableStringBuilder.append((CharSequence) UNICODE_BULLET).append((CharSequence) TokenAuthenticationScheme.SCHEME_DELIMITER);
                        }
                    }
                    spannableStringBuilder.append(charSequence);
                    spannableStringBuilder.append((CharSequence) g.f7718b);
                }
                return new SpannableString(spannableStringBuilder);
            }
        }

        /* loaded from: classes5.dex */
        public static class Link implements Style {
            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                SpannableString foldStrings = SpannableHelper.foldStrings(list);
                String str = map.get("href");
                if (g.b(str)) {
                    return SpannableHelper.applySpans(foldStrings, new URLSpan(str));
                }
                return foldStrings;
            }
        }

        /* loaded from: classes5.dex */
        public static class QuotationSpan implements Style {
            private int quoteColor;

            QuotationSpan(int i10) {
                this.quoteColor = i10;
            }

            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(TokenAuthenticationScheme.SCHEME_DELIMITER);
                arrayList.addAll(list);
                return SpannableHelper.applySpans(SpannableHelper.foldStrings(arrayList), new QuoteSpan(this.quoteColor), new ForegroundColorSpan(this.quoteColor));
            }
        }

        /* loaded from: classes5.dex */
        public static class SpannableHelper {
            private SpannableHelper() {
            }

            static SpannableString applySpans(CharSequence charSequence, Object... objArr) {
                SpannableString spannableString = new SpannableString(charSequence);
                if (objArr != null) {
                    for (Object obj : objArr) {
                        if (obj != null) {
                            spannableString.setSpan(obj, 0, spannableString.length(), 33);
                        }
                    }
                }
                return spannableString;
            }

            static SpannableString foldStrings(List<CharSequence> list) {
                return new SpannableString(TextUtils.concat((CharSequence[]) list.toArray(new CharSequence[list.size()])));
            }

            static SpannableString trimSpannable(Spannable spannable) {
                String obj = spannable.toString();
                int i10 = 0;
                while (obj.length() > 0 && obj.startsWith("\n")) {
                    obj = obj.substring(1);
                    i10++;
                }
                int i11 = 0;
                while (obj.length() > 0 && obj.endsWith("\n")) {
                    obj = obj.substring(0, obj.length() - 1);
                    i11++;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannable);
                if (spannableStringBuilder.length() > 0 && spannable.length() - i11 > 0 && spannable.length() - i11 != spannable.length()) {
                    spannableStringBuilder = spannableStringBuilder.delete(spannable.length() - i11, spannable.length());
                }
                if (i10 > 0 && i10 < spannable.length()) {
                    spannableStringBuilder = spannableStringBuilder.delete(0, i10);
                }
                return new SpannableString(spannableStringBuilder);
            }
        }

        /* loaded from: classes5.dex */
        public static class Unknown implements Style {
            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                return SpannableHelper.foldStrings(list);
            }
        }

        Spannable applyStyle(List<CharSequence> list, Map<String, String> map);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class ZendeskUrlSpan extends URLSpan {
        private final b configHelper;
        private final a configuration;
        private final ActionHandlerRegistry registry;

        ZendeskUrlSpan(String str, ActionHandlerRegistry actionHandlerRegistry, b bVar, a aVar) {
            super(str);
            this.registry = actionHandlerRegistry;
            this.configHelper = bVar;
            this.configuration = aVar;
        }

        @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
        public void onClick(View view) {
            String url = getURL();
            if (g.d(url)) {
                super.onClick(view);
                return;
            }
            ActionHandler handlerByAction = this.registry.handlerByAction(url);
            if (handlerByAction == null) {
                super.onClick(view);
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("help_center_view_article", url);
            this.configHelper.d(hashMap, this.configuration);
            handlerByAction.handle(hashMap, view.getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DocumentRenderer(Context context, ActionHandlerRegistry actionHandlerRegistry, b bVar, a aVar) {
        this.styleFactory = new Style.Factory(context);
        this.actionHandlerRegistry = actionHandlerRegistry;
        this.configHelper = bVar;
        this.configuration = aVar;
    }

    private Spannable installClickableLinks(Spannable spannable) {
        return replaceUrlSpans(linkifyAll(spannable));
    }

    private static Spannable linkifyAll(Spannable spannable) {
        URLSpan[] uRLSpanArr;
        SpannableString spannableString = new SpannableString(spannable);
        if (Linkify.addLinks(spannableString, 15)) {
            for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
                spannable.setSpan(uRLSpan, spannableString.getSpanStart(uRLSpan), spannableString.getSpanEnd(uRLSpan), 33);
            }
        }
        return spannable;
    }

    private Spannable replaceUrlSpans(Spannable spannable) {
        URLSpan[] uRLSpanArr;
        SpannableString spannableString = new SpannableString(spannable);
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            String url = uRLSpan.getURL();
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new ZendeskUrlSpan(url, this.actionHandlerRegistry, this.configHelper, this.configuration), spanStart, spanEnd, 33);
        }
        return spannableString;
    }

    Spannable reduce(Node node) {
        Node.Type type = node.getType();
        List<Node> children = node.getChildren();
        if (type == Node.Type.Text) {
            return this.styleFactory.getStyledText(node.getText());
        }
        if (type == Node.Type.Ol || type == Node.Type.Ul) {
            int i10 = 0;
            for (Node node2 : node.children) {
                node2.attributes.put(Style.Li.PARENT_ATTRIBUTE, type.name());
                i10++;
                node2.attributes.put(Style.Li.INDEX_ATTRIBUTE, String.valueOf(i10));
            }
        }
        ArrayList arrayList = new ArrayList(children.size());
        for (Node node3 : children) {
            arrayList.add(reduce(node3));
        }
        return this.styleFactory.getStyleForType(type).applyStyle(arrayList, node.getAttributes());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence render(RichRenderingDocument richRenderingDocument) {
        if (richRenderingDocument.isValid()) {
            return render(richRenderingDocument.getNodeTree());
        }
        return installClickableLinks(new SpannableString(richRenderingDocument.getFallbackText()));
    }

    private CharSequence render(Node node) {
        return Style.SpannableHelper.trimSpannable(installClickableLinks(reduce(node)));
    }

    DocumentRenderer(Style.Factory factory, ActionHandlerRegistry actionHandlerRegistry, b bVar, a aVar) {
        this.styleFactory = factory;
        this.actionHandlerRegistry = actionHandlerRegistry;
        this.configHelper = bVar;
        this.configuration = aVar;
    }

    /* loaded from: classes5.dex */
    static class HtmlParser {
        private static final Set<String> UNCLOSED_TAGS = new HashSet(Arrays.asList("br", "hr", "img"));
        private final XmlPullParser xpp;

        /* JADX INFO: Access modifiers changed from: package-private */
        public HtmlParser() {
            try {
                try {
                    XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
                    newInstance.setValidating(false);
                    newInstance.setFeature(Xml.FEATURE_RELAXED, true);
                    this.xpp = newInstance.newPullParser();
                } catch (XmlPullParserException e10) {
                    Logger.k("RequestActivity", "Unable to parse rich text. Error: '%s' | '%s'", e10.getLocalizedMessage());
                    this.xpp = null;
                }
            } catch (Throwable th2) {
                this.xpp = null;
                throw th2;
            }
        }

        private Node endTag(Node node) {
            return node.getParent();
        }

        private Map<String, String> getAttributes() {
            int attributeCount = this.xpp.getAttributeCount();
            HashMap hashMap = new HashMap(Math.max(0, attributeCount));
            if (attributeCount > 0) {
                for (int i10 = 0; i10 < attributeCount; i10++) {
                    hashMap.put(this.xpp.getAttributeName(i10), this.xpp.getAttributeValue(i10));
                }
            }
            return hashMap;
        }

        private Node startDocument() {
            return Node.withTag(Node.Type.Document.getTag(), null, getAttributes());
        }

        private Node startTag(Node node) {
            String name = this.xpp.getName();
            Node withTag = Node.withTag(name, node, getAttributes());
            node.addChild(withTag);
            if (!UNCLOSED_TAGS.contains(name)) {
                return withTag;
            }
            return node;
        }

        private void text(Node node) {
            String text = this.xpp.getText();
            if (g.b(text)) {
                node.addChild(Node.withContent(node, text, getAttributes()));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public RichRenderingDocument parse(String str, String str2) {
            try {
                this.xpp.setInput(new StringReader(str));
                int eventType = this.xpp.getEventType();
                Node node = null;
                Node node2 = null;
                while (eventType != 1) {
                    if (eventType == 0) {
                        node = startDocument();
                        node2 = node;
                    } else if (eventType == 2) {
                        node2 = startTag(node2);
                    } else if (eventType == 3) {
                        node2 = endTag(node2);
                    } else if (eventType == 4) {
                        text(node2);
                    }
                    eventType = this.xpp.next();
                }
                if (node == node2) {
                    return new RichRenderingDocument(node, str2);
                }
            } catch (Exception e10) {
                Logger.k("RequestActivity", "Unable to parse rich text. Error: '%s' | '%s'", e10.getLocalizedMessage(), str);
            }
            return new RichRenderingDocument(null, str2);
        }

        HtmlParser(XmlPullParser xmlPullParser) {
            this.xpp = xmlPullParser;
        }
    }
}
