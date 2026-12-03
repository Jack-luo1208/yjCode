package defpackage;

import expo.modules.webview.DomWebView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y80 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ DomWebView i;
    public final /* synthetic */ String j;
    public final /* synthetic */ kl2 k;

    public y80(int i, DomWebView domWebView, String str, kl2 kl2Var) {
        this.h = i;
        this.i = domWebView;
        this.j = str;
        this.k = kl2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kl2 kl2Var = this.k;
        String B0 = gy2.B0("\n// browserScripts/NativeEvalWrapper/index.ts\n(function() {\n  const result = \"%%SOURCE%%\";\n  if (result instanceof Promise) {\n    result.then((resolved) => {\n      const resolvedString = JSON.stringify(resolved);\n      const script = 'window.ExpoDomWebView.resolveDeferred(\"%%DEFERRED_ID%%\", ' + resolvedString + \")\";\n      globalThis.expo.modules.ExpoDomWebViewModule.evalJsForWebViewAsync(\"%%WEBVIEW_ID%%\", script);\n    }).catch((error) => {\n      const errorString = JSON.stringify(error);\n      const script = 'window.ExpoDomWebView.rejectDeferred(\"%%DEFERRED_ID%%\", ' + errorString + \")\";\n      globalThis.expo.modules.ExpoDomWebViewModule.evalJsForWebViewAsync(\"%%WEBVIEW_ID%%\", script);\n    });\n    return JSON.stringify({ isPromise: true, value: null });\n  } else {\n    return JSON.stringify({ isPromise: false, value: result });\n  }\n})();\n\n", "\"%%DEFERRED_ID%%\"", String.valueOf(this.h));
        DomWebView domWebView = this.i;
        String B02 = gy2.B0(gy2.B0(B0, "\"%%WEBVIEW_ID%%\"", String.valueOf(domWebView.getWebViewId())), "\"%%SOURCE%%\"", this.j);
        try {
            dj1 dj1Var = domWebView.getAppContext().b;
            dj1Var.getClass();
            kl2Var.resumeWith(dj1Var.d().evaluateScript(B02).getString());
        } catch (Exception e) {
            kl2Var.resumeWith(new cj2(e));
        }
    }
}
