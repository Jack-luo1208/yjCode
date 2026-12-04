package defpackage;

import expo.modules.webview.DomWebView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class u80 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ DomWebView i;
    public final /* synthetic */ String j;

    public /* synthetic */ u80(DomWebView domWebView, String str, int i) {
        this.h = i;
        this.i = domWebView;
        this.j = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        String str = this.j;
        DomWebView domWebView = this.i;
        switch (i) {
            case 0:
                DomWebView.injectJavaScript$lambda$2(domWebView, str);
                break;
            default:
                DomWebView.dispatchMessageEvent$lambda$3(domWebView, str);
                break;
        }
    }
}
