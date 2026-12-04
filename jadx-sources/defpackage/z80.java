package defpackage;

import android.webkit.JavascriptInterface;
import expo.modules.webview.DomWebView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z80 {
    public final DomWebView a;

    public z80(DomWebView domWebView) {
        this.a = domWebView;
    }

    @JavascriptInterface
    public final String eval(String str) {
        str.getClass();
        return this.a.evalSync(str);
    }
}
