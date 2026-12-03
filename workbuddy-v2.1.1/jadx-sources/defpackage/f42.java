package defpackage;

import android.webkit.JavascriptInterface;
import expo.modules.webview.DomWebView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f42 {
    public final DomWebView a;
    public String b = "{}";

    public f42(DomWebView domWebView) {
        this.a = domWebView;
    }

    @JavascriptInterface
    public final String injectedObjectJson() {
        return this.b;
    }

    @JavascriptInterface
    public final void postMessage(String str) {
        str.getClass();
        this.a.dispatchMessageEvent(str);
    }
}
