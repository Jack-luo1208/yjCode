package expo.modules.webview;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.a21;
import defpackage.ah2;
import defpackage.bg3;
import defpackage.bh2;
import defpackage.c90;
import defpackage.di1;
import defpackage.f42;
import defpackage.ie;
import defpackage.jv1;
import defpackage.kl2;
import defpackage.mg0;
import defpackage.pw;
import defpackage.s21;
import defpackage.st2;
import defpackage.u80;
import defpackage.v02;
import defpackage.v80;
import defpackage.v91;
import defpackage.w80;
import defpackage.wa2;
import defpackage.x4;
import defpackage.x80;
import defpackage.xa;
import defpackage.y80;
import defpackage.yc3;
import defpackage.z7;
import defpackage.z80;
import defpackage.zc3;
import defpackage.zk2;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t*\u0001-\b\u0001\u0018\u0000 _2\u00020\u00012\u00020\u0002:\u0001`B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u0016J\u0015\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u0016J\u0015\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J#\u0010(\u001a\u00020'2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0003¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J \u00102\u001a\u00020\u00132\u0006\u00101\u001a\u0002002\u0006\u0010\u0010\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b2\u00103R\u0017\u00104\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010,R\u001b\u00108\u001a\u000600j\u0002`78\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010?\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010>R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR*\u0010D\u001a\u00020'2\u0006\u0010C\u001a\u00020'8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010J\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010G\"\u0004\bL\u0010IR*\u0010M\u001a\u00020'2\u0006\u0010C\u001a\u00020'8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010E\u001a\u0004\bN\u0010G\"\u0004\bO\u0010IR\u0016\u0010P\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010ER!\u0010W\u001a\b\u0012\u0004\u0012\u00020R0Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR!\u0010[\u001a\b\u0012\u0004\u0012\u00020X0Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010VR$\u0010^\u001a\u00020'2\u0006\u0010C\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\\\u0010G\"\u0004\b]\u0010I¨\u0006a"}, d2 = {"Lexpo/modules/webview/DomWebView;", "Lmg0;", "Landroid/view/View$OnTouchListener;", "Landroid/content/Context;", "context", "Lxa;", "appContext", "<init>", "(Landroid/content/Context;Lxa;)V", "", "reload", "()V", "forceReload", "onViewDestroys$expo_dom_webview_release", "onViewDestroys", "Lexpo/modules/webview/DomWebViewSource;", "source", "setSource", "(Lexpo/modules/webview/DomWebViewSource;)V", "", "script", "setInjectedJS", "(Ljava/lang/String;)V", "setInjectedJSBeforeContentLoaded", "setInjectedJavaScriptObject", "injectJavaScript", "message", "dispatchMessageEvent", "data", "evalSync", "(Ljava/lang/String;)Ljava/lang/String;", "Lexpo/modules/webview/ScrollToParam;", "param", "scrollTo", "(Lexpo/modules/webview/ScrollToParam;)V", "Landroid/view/View;", "view", "Landroid/view/MotionEvent;", "event", "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "Landroid/webkit/WebView;", "createWebView", "()Landroid/webkit/WebView;", "w80", "createWebViewClient", "()Lw80;", "", "deferredId", "nativeJsiEvalSync", "(ILjava/lang/String;Lpw;)Ljava/lang/Object;", "webView", "Landroid/webkit/WebView;", "getWebView", "Lexpo/modules/webview/WebViewId;", "webViewId", "I", "getWebViewId", "()I", "Lexpo/modules/webview/DomWebViewSource;", "injectedJS", "Ljava/lang/String;", "injectedJSBeforeContentLoaded", "Lf42;", "rncWebViewBridge", "Lf42;", "value", "webviewDebuggingEnabled", "Z", "getWebviewDebuggingEnabled", "()Z", "setWebviewDebuggingEnabled", "(Z)V", "nestedScrollEnabled", "getNestedScrollEnabled", "setNestedScrollEnabled", "useExpoModulesBridge", "getUseExpoModulesBridge", "setUseExpoModulesBridge", "needsResetupScripts", "Lyc3;", "Lexpo/modules/webview/OnMessageEvent;", "onMessage$delegate", "Lzc3;", "getOnMessage", "()Lyc3;", "onMessage", "Lexpo/modules/webview/OnRenderProcessGoneEvent;", "onRenderProcessGone$delegate", "getOnRenderProcessGone", "onRenderProcessGone", "getMediaPlaybackRequiresUserAction", "setMediaPlaybackRequiresUserAction", "mediaPlaybackRequiresUserAction", "Companion", "v80", "expo-dom-webview_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DomWebView extends mg0 implements View.OnTouchListener {
    static final /* synthetic */ v91[] $$delegatedProperties;
    public static final v80 Companion;
    private static final di1 log;
    private String injectedJS;
    private String injectedJSBeforeContentLoaded;
    private boolean needsResetupScripts;
    private boolean nestedScrollEnabled;

    /* renamed from: onMessage$delegate, reason: from kotlin metadata */
    private final zc3 onMessage;

    /* renamed from: onRenderProcessGone$delegate, reason: from kotlin metadata */
    private final zc3 onRenderProcessGone;
    private final f42 rncWebViewBridge;
    private DomWebViewSource source;
    private boolean useExpoModulesBridge;
    private final WebView webView;
    private final int webViewId;
    private boolean webviewDebuggingEnabled;

    static {
        v02 v02Var = new v02(DomWebView.class, "onMessage", "getOnMessage()Lexpo/modules/kotlin/viewevent/ViewEventCallback;", 0);
        bh2 bh2Var = ah2.a;
        $$delegatedProperties = new v91[]{bh2Var.f(v02Var), st2.c(DomWebView.class, "onRenderProcessGone", "getOnRenderProcessGone()Lexpo/modules/kotlin/viewevent/ViewEventCallback;", 0, bh2Var)};
        Companion = new v80();
        log = new di1(zk2.w(new s21("DomWebView")));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DomWebView(Context context, xa xaVar) {
        super(context, xaVar);
        int i;
        context.getClass();
        xaVar.getClass();
        synchronized (c90.a) {
            i = c90.c;
            c90.b.put(Integer.valueOf(i), new bg3(new WeakReference(this)));
            c90.c++;
        }
        this.webViewId = i;
        this.rncWebViewBridge = new f42(this);
        this.nestedScrollEnabled = true;
        this.onMessage = new zc3(this);
        this.onRenderProcessGone = new zc3(this);
        WebView createWebView = createWebView();
        this.webView = createWebView;
        addView(createWebView, new ViewGroup.LayoutParams(-1, -1));
    }

    private final WebView createWebView() {
        WebView webView = new WebView(getContext());
        webView.setBackgroundColor(0);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setAllowFileAccess(true);
        webView.getSettings().setAllowFileAccessFromFileURLs(true);
        webView.setWebViewClient(createWebViewClient());
        webView.addJavascriptInterface(this.rncWebViewBridge, "ReactNativeWebView");
        webView.addJavascriptInterface(new z80(this), "ExpoDomWebViewBridge");
        webView.setOnTouchListener(this);
        return webView;
    }

    private final w80 createWebViewClient() {
        return new w80(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchMessageEvent$lambda$3(DomWebView domWebView, String str) {
        String title = domWebView.webView.getTitle();
        if (title == null) {
            title = "";
        }
        String url = domWebView.webView.getUrl();
        ((ie) domWebView.getOnMessage()).d(new OnMessageEvent(title, url != null ? url : "", str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void forceReload$lambda$1(DomWebView domWebView) {
        String uri;
        if (domWebView.webView.getUrl() != null) {
            domWebView.webView.reload();
            return;
        }
        DomWebViewSource domWebViewSource = domWebView.source;
        if (domWebViewSource == null || (uri = domWebViewSource.getUri()) == null) {
            return;
        }
        domWebView.webView.loadUrl(uri);
    }

    private final yc3 getOnMessage() {
        return this.onMessage.a(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final yc3 getOnRenderProcessGone() {
        return this.onRenderProcessGone.a(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void injectJavaScript$lambda$2(DomWebView domWebView, String str) {
        domWebView.webView.evaluateJavascript(str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object nativeJsiEvalSync(int i, String str, pw pwVar) {
        kl2 kl2Var = new kl2(a21.G(pwVar));
        xa appContext = getAppContext();
        y80 y80Var = new y80(i, this, str, kl2Var);
        appContext.getClass();
        ReactApplicationContext f = appContext.b.f();
        if (f != null) {
            f.runOnJSQueueThread(y80Var);
        }
        return kl2Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollTo$lambda$4(ScrollToParam scrollToParam, DomWebView domWebView) {
        if (!scrollToParam.getAnimated()) {
            domWebView.webView.scrollTo((int) scrollToParam.getX(), (int) scrollToParam.getY());
            return;
        }
        WebView webView = domWebView.webView;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(webView, "scrollX", webView.getScrollX(), (int) scrollToParam.getX());
        ofInt.setDuration(250L);
        WebView webView2 = domWebView.webView;
        ObjectAnimator ofInt2 = ObjectAnimator.ofInt(webView2, "scrollY", webView2.getScrollY(), (int) scrollToParam.getY());
        ofInt2.setDuration(250L);
        ofInt.start();
        ofInt2.start();
    }

    public final void dispatchMessageEvent(String message) {
        message.getClass();
        this.webView.post(new u80(this, message, 1));
    }

    public final String evalSync(String data) {
        data.getClass();
        if (!this.useExpoModulesBridge) {
            return "{\"isPromise\":false,\"value\":null}";
        }
        JSONObject jSONObject = new JSONObject(data);
        return (String) wa2.Z(new x80(this, jSONObject.getInt("deferredId"), jSONObject.getString("source"), null));
    }

    public final void forceReload() {
        this.webView.post(new x4(16, this));
    }

    public final boolean getMediaPlaybackRequiresUserAction() {
        return this.webView.getSettings().getMediaPlaybackRequiresUserGesture();
    }

    public final boolean getNestedScrollEnabled() {
        return this.nestedScrollEnabled;
    }

    public final boolean getUseExpoModulesBridge() {
        return this.useExpoModulesBridge;
    }

    public final WebView getWebView() {
        return this.webView;
    }

    public final int getWebViewId() {
        return this.webViewId;
    }

    public final boolean getWebviewDebuggingEnabled() {
        return this.webviewDebuggingEnabled;
    }

    public final void injectJavaScript(String script) {
        script.getClass();
        this.webView.post(new u80(this, script, 0));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent event) {
        if (!this.nestedScrollEnabled) {
            return false;
        }
        requestDisallowInterceptTouchEvent(true);
        return false;
    }

    public final void onViewDestroys$expo_dom_webview_release() {
        this.webView.removeJavascriptInterface("ReactNativeWebView");
        this.webView.removeJavascriptInterface("ExpoDomWebViewBridge");
        removeAllViews();
        this.webView.destroy();
        c90 c90Var = c90.a;
        int i = this.webViewId;
        synchronized (c90Var) {
            bg3 bg3Var = (bg3) c90.b.remove(Integer.valueOf(i));
            if (bg3Var != null) {
            }
        }
    }

    public final void reload() {
        DomWebViewSource domWebViewSource = this.source;
        String uri = domWebViewSource != null ? domWebViewSource.getUri() : null;
        if (uri != null && !uri.equals(this.webView.getUrl())) {
            this.needsResetupScripts = false;
            this.webView.loadUrl(uri);
        } else if (this.needsResetupScripts) {
            this.needsResetupScripts = false;
            this.webView.reload();
        }
    }

    public final void scrollTo(ScrollToParam param) {
        param.getClass();
        this.webView.post(new z7(param, 4, this));
    }

    public final void setInjectedJS(String script) {
        this.injectedJS = (script == null || script.length() == 0) ? null : jv1.g("(function() { ", script, "; })();true;");
        this.needsResetupScripts = true;
    }

    public final void setInjectedJSBeforeContentLoaded(String script) {
        this.injectedJSBeforeContentLoaded = (script == null || script.length() == 0) ? null : jv1.g("(function() { ", script, "; })();true;");
        this.needsResetupScripts = true;
    }

    public final void setInjectedJavaScriptObject(String source) {
        source.getClass();
        f42 f42Var = this.rncWebViewBridge;
        f42Var.getClass();
        f42Var.b = source;
    }

    public final void setMediaPlaybackRequiresUserAction(boolean z) {
        this.webView.getSettings().setMediaPlaybackRequiresUserGesture(z);
    }

    public final void setNestedScrollEnabled(boolean z) {
        this.nestedScrollEnabled = z;
    }

    public final void setSource(DomWebViewSource source) {
        source.getClass();
        this.source = source;
    }

    public final void setUseExpoModulesBridge(boolean z) {
        if (this.useExpoModulesBridge == z) {
            return;
        }
        this.useExpoModulesBridge = z;
        this.needsResetupScripts = true;
    }

    public final void setWebviewDebuggingEnabled(boolean z) {
        this.webviewDebuggingEnabled = z;
        WebView.setWebContentsDebuggingEnabled(z);
    }
}
