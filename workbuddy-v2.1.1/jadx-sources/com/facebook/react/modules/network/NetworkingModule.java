package com.facebook.react.modules.network;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.facebook.fbreact.specs.NativeNetworkingAndroidSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableArray;
import defpackage.a21;
import defpackage.aq1;
import defpackage.as1;
import defpackage.az;
import defpackage.bq1;
import defpackage.c72;
import defpackage.d02;
import defpackage.e02;
import defpackage.f00;
import defpackage.fl1;
import defpackage.j80;
import defpackage.jp0;
import defpackage.ka1;
import defpackage.km;
import defpackage.my;
import defpackage.no0;
import defpackage.oc0;
import defpackage.sd2;
import defpackage.st2;
import defpackage.t92;
import defpackage.tr1;
import defpackage.uo1;
import defpackage.ur1;
import defpackage.us;
import defpackage.ut1;
import defpackage.vd2;
import defpackage.vr1;
import defpackage.vt1;
import defpackage.wg0;
import defpackage.wr1;
import defpackage.ws;
import defpackage.wu0;
import defpackage.ww;
import defpackage.xu0;
import defpackage.xw;
import defpackage.yh2;
import defpackage.yi2;
import defpackage.zh2;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\t\b\u0007\u0018\u0000 \u008d\u00012\u00020\u0001:\u0005\u0016\u001b\u001f\u008e\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fB#\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u000fB!\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\u0010B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001fH\u0000¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b#\u0010\u0019J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001bH\u0000¢\u0006\u0004\b%\u0010\u001dJ\u0017\u0010(\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001fH\u0000¢\u0006\u0004\b'\u0010!J[\u00106\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020+2\u0006\u00105\u001a\u000202H\u0016¢\u0006\u0004\b6\u00107J]\u0010;\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u0010:\u001a\u0002082\u0006\u00105\u001a\u000202H\u0007¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00122\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00122\u0006\u0010@\u001a\u00020?H\u0017¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020\u00122\b\u0010C\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\u00122\u0006\u0010F\u001a\u00020+H\u0016¢\u0006\u0004\bG\u0010>J\u0011\u0010J\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\bH\u0010IJ9\u0010T\u001a\u0004\u0018\u00010\u00042\b\u0010L\u001a\u0004\u0018\u00010K2\b\u0010M\u001a\u0004\u0018\u00010\u00042\b\u0010O\u001a\u0004\u0018\u00010N2\b\u0010Q\u001a\u0004\u0018\u00010PH\u0001¢\u0006\u0004\bR\u0010SJ\u0019\u0010U\u001a\u00020\u00042\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\bU\u0010VJe\u0010X\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u0010:\u001a\u0002082\u0006\u00105\u001a\u0002022\u0006\u0010W\u001a\u00020\u0004H\u0002¢\u0006\u0004\bX\u0010YJ#\u0010\\\u001a\u0004\u0018\u00010Z2\b\u0010[\u001a\u0004\u0018\u00010Z2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b\\\u0010]J'\u0010`\u001a\u00020\u00122\u0006\u00109\u001a\u0002082\u0006\u0010W\u001a\u00020\u00042\u0006\u0010_\u001a\u00020^H\u0002¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010d\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bd\u0010cJ\u000f\u0010e\u001a\u00020\u0012H\u0002¢\u0006\u0004\be\u0010\u0014J\u0017\u0010f\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bf\u0010cJ1\u0010j\u001a\u0004\u0018\u00010i2\u0006\u0010g\u001a\u00020-2\u0006\u0010h\u001a\u00020\u00042\u0006\u00109\u001a\u0002082\u0006\u0010W\u001a\u00020\u0004H\u0002¢\u0006\u0004\bj\u0010kJ%\u0010o\u001a\u0004\u0018\u00010n2\b\u0010l\u001a\u0004\u0018\u00010-2\b\u0010m\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\bo\u0010pJ\u0019\u0010r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020qH\u0002¢\u0006\u0004\br\u0010sJ\u0019\u0010u\u001a\u00020\u00042\b\u0010t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bu\u0010vJ\u0017\u0010y\u001a\u0002022\u0006\u0010x\u001a\u00020wH\u0002¢\u0006\u0004\by\u0010zR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010{R\u0014\u0010}\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u007fR\u001c\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001e\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u0002080\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001e\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0088\u0001R\u001e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0088\u0001R\u0019\u0010\u008b\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006\u008f\u0001"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule;", "Lcom/facebook/fbreact/specs/NativeNetworkingAndroidSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "defaultUserAgent", "Lvt1;", "client", "", "", "networkInterceptorCreators", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lvt1;Ljava/util/List;)V", "context", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lvt1;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/util/List;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;)V", "", "initialize", "()V", "invalidate", "Lwr1;", "handler", "addUriHandler$ReactAndroid", "(Lwr1;)V", "addUriHandler", "Lur1;", "addRequestBodyHandler$ReactAndroid", "(Lur1;)V", "addRequestBodyHandler", "Lvr1;", "addResponseHandler$ReactAndroid", "(Lvr1;)V", "addResponseHandler", "removeUriHandler$ReactAndroid", "removeUriHandler", "removeRequestBodyHandler$ReactAndroid", "removeRequestBodyHandler", "removeResponseHandler$ReactAndroid", "removeResponseHandler", "method", "url", "", "requestIdAsDouble", "Lcom/facebook/react/bridge/ReadableArray;", "headers", "Lcom/facebook/react/bridge/ReadableMap;", "data", "responseType", "", "useIncrementalUpdates", "timeoutAsDouble", "withCredentials", "sendRequest", "(Ljava/lang/String;Ljava/lang/String;DLcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZDZ)V", "", "requestId", "timeout", "sendRequestInternal", "(Ljava/lang/String;Ljava/lang/String;ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZIZ)V", "abortRequest", "(D)V", "Lcom/facebook/react/bridge/Callback;", "callback", "clearCookies", "(Lcom/facebook/react/bridge/Callback;)V", "eventName", "addListener", "(Ljava/lang/String;)V", "count", "removeListeners", "getDefaultUserAgentForTest$ReactAndroid", "()Ljava/lang/String;", "getDefaultUserAgentForTest", "Landroid/content/pm/PackageManager;", "pm", "packageName", "Landroid/content/pm/PackageInfo;", "packageInfo", "Landroid/content/pm/ApplicationInfo;", "appInfo", "createDefaultUserAgentInternal$ReactAndroid", "(Landroid/content/pm/PackageManager;Ljava/lang/String;Landroid/content/pm/PackageInfo;Landroid/content/pm/ApplicationInfo;)Ljava/lang/String;", "createDefaultUserAgentInternal", "extractOrGenerateDevToolsRequestId", "(Lcom/facebook/react/bridge/ReadableMap;)Ljava/lang/String;", NetworkingModule.REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID, "sendRequestInternalReal", "(Ljava/lang/String;Ljava/lang/String;ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZIZLjava/lang/String;)V", "Lzh2;", "requestBody", "wrapRequestBodyWithProgressEmitter", "(Lzh2;I)Lzh2;", "Lyi2;", "responseBody", "readWithProgress", "(ILjava/lang/String;Lyi2;)V", "addRequest", "(I)V", "removeRequest", "cancelAllRequests", "cancelRequest", "body", "contentType", "Luo1;", "constructMultipartBody", "(Lcom/facebook/react/bridge/ReadableArray;Ljava/lang/String;ILjava/lang/String;)Luo1;", "headersArray", "requestData", "Lxu0;", "extractHeaders", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;)Lxu0;", "Landroid/content/Context;", "createDefaultUserAgent", "(Landroid/content/Context;)Ljava/lang/String;", "value", "sanitizeToUserAgentToken", "(Ljava/lang/String;)Ljava/lang/String;", "", "c", "isUserAgentTokenChar", "(C)Z", "Lvt1;", "Lno0;", "cookieHandler", "Lno0;", "Ljava/lang/String;", "Lxw;", "cookieJarContainer", "Lxw;", "", "requestIds", "Ljava/util/Set;", "", "requestBodyHandlers", "Ljava/util/List;", "uriHandlers", "responseHandlers", "shuttingDown", "Z", "Companion", "tr1", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = "Networking")
/* loaded from: classes.dex */
public final class NetworkingModule extends NativeNetworkingAndroidSpec {
    private static final int CHUNK_TIMEOUT_NS = 100000000;
    private static final String CONTENT_ENCODING_HEADER_NAME = "content-encoding";
    private static final String CONTENT_TYPE_HEADER_NAME = "content-type";
    public static final tr1 Companion = new tr1();
    private static final int MAX_CHUNK_SIZE_BETWEEN_FLUSHES = 8192;
    public static final String NAME = "Networking";
    private static final String REQUEST_BODY_KEY_BASE64 = "base64";
    private static final String REQUEST_BODY_KEY_FORMDATA = "formData";
    private static final String REQUEST_BODY_KEY_STRING = "string";
    private static final String REQUEST_BODY_KEY_URI = "uri";
    private static final String REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID = "devToolsRequestId";
    private static final String TAG = "Networking";
    private static final String USER_AGENT_HEADER_NAME = "user-agent";
    private static az customClientBuilder;
    private final vt1 client;
    private final no0 cookieHandler;
    private xw cookieJarContainer;
    private final String defaultUserAgent;
    private final List<ur1> requestBodyHandlers;
    private final Set<Integer> requestIds;
    private final List<vr1> responseHandlers;
    private boolean shuttingDown;
    private final List<wr1> uriHandlers;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NetworkingModule(com.facebook.react.bridge.ReactApplicationContext r3) {
        /*
            r2 = this;
            r3.getClass()
            android.content.Context r0 = r3.getApplicationContext()
            r0.getClass()
            vt1 r0 = defpackage.wa2.k(r0)
            r1 = 0
            r2.<init>(r3, r1, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.modules.network.NetworkingModule.<init>(com.facebook.react.bridge.ReactApplicationContext):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NetworkingModule(com.facebook.react.bridge.ReactApplicationContext r3, java.lang.String r4) {
        /*
            r2 = this;
            r3.getClass()
            android.content.Context r0 = r3.getApplicationContext()
            r0.getClass()
            vt1 r0 = defpackage.wa2.k(r0)
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.modules.network.NetworkingModule.<init>(com.facebook.react.bridge.ReactApplicationContext, java.lang.String):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext reactApplicationContext, String str, vt1 vt1Var) {
        this(reactApplicationContext, str, vt1Var, null);
        reactApplicationContext.getClass();
        vt1Var.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext reactApplicationContext, String str, vt1 vt1Var, List<Object> list) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        vt1Var.getClass();
        this.cookieHandler = new no0();
        this.requestIds = new HashSet();
        this.requestBodyHandlers = new ArrayList();
        this.uriHandlers = new ArrayList();
        this.responseHandlers = new ArrayList();
        if (list != null) {
            ut1 a = vt1Var.a();
            Iterator<Object> it = list.iterator();
            if (it.hasNext()) {
                throw st2.d(it);
            }
            vt1Var = new vt1(a);
        }
        this.client = vt1Var;
        ww wwVar = vt1Var.q;
        this.cookieJarContainer = wwVar instanceof xw ? (xw) wwVar : null;
        if (str == null) {
            Context applicationContext = reactApplicationContext.getApplicationContext();
            str = createDefaultUserAgent(applicationContext != null ? applicationContext : reactApplicationContext);
        }
        this.defaultUserAgent = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NetworkingModule(com.facebook.react.bridge.ReactApplicationContext r3, java.util.List<java.lang.Object> r4) {
        /*
            r2 = this;
            r3.getClass()
            android.content.Context r0 = r3.getApplicationContext()
            r0.getClass()
            vt1 r0 = defpackage.wa2.k(r0)
            r1 = 0
            r2.<init>(r3, r1, r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.modules.network.NetworkingModule.<init>(com.facebook.react.bridge.ReactApplicationContext, java.util.List):void");
    }

    public static final /* synthetic */ az access$getCustomClientBuilder$cp() {
        return null;
    }

    public static final /* synthetic */ void access$setCustomClientBuilder$cp(az azVar) {
    }

    private final synchronized void addRequest(int requestId) {
        this.requestIds.add(Integer.valueOf(requestId));
    }

    private final synchronized void cancelAllRequests() {
        try {
            Iterator<Integer> it = this.requestIds.iterator();
            while (it.hasNext()) {
                cancelRequest(it.next().intValue());
            }
            this.requestIds.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void cancelRequest(int requestId) {
        List<km> unmodifiableList;
        List<km> unmodifiableList2;
        vt1 vt1Var = this.client;
        Integer valueOf = Integer.valueOf(requestId);
        vt1Var.getClass();
        j80 j80Var = vt1Var.h;
        synchronized (j80Var) {
            try {
                ArrayDeque arrayDeque = (ArrayDeque) j80Var.d;
                ArrayList arrayList = new ArrayList(ws.T(arrayDeque));
                Iterator it = arrayDeque.iterator();
                while (it.hasNext()) {
                    arrayList.add(((sd2) it.next()).j);
                }
                unmodifiableList = Collections.unmodifiableList(arrayList);
                unmodifiableList.getClass();
            } finally {
            }
        }
        for (km kmVar : unmodifiableList) {
            if (valueOf.equals(Object.class.cast(((Map) ((vd2) kmVar).w.n).get(Object.class)))) {
                ((vd2) kmVar).d();
                return;
            }
        }
        synchronized (j80Var) {
            try {
                ArrayDeque arrayDeque2 = (ArrayDeque) j80Var.f;
                ArrayDeque arrayDeque3 = (ArrayDeque) j80Var.e;
                ArrayList arrayList2 = new ArrayList(ws.T(arrayDeque3));
                Iterator it2 = arrayDeque3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((sd2) it2.next()).j);
                }
                unmodifiableList2 = Collections.unmodifiableList(us.u0(arrayDeque2, arrayList2));
                unmodifiableList2.getClass();
            } finally {
            }
        }
        for (km kmVar2 : unmodifiableList2) {
            if (valueOf.equals(Object.class.cast(((Map) ((vd2) kmVar2).w.n).get(Object.class)))) {
                ((vd2) kmVar2).d();
                return;
            }
        }
    }

    private final uo1 constructMultipartBody(ReadableArray body, String contentType, int requestId, String devToolsRequestId) {
        fl1 fl1Var;
        fl1 fl1Var2;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        uo1 uo1Var = new uo1();
        Pattern pattern = fl1.d;
        contentType.getClass();
        try {
            fl1Var = aq1.z(contentType);
        } catch (IllegalArgumentException unused) {
            fl1Var = null;
        }
        if (fl1Var == null) {
            aq1.X(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Invalid media type.", null);
            return null;
        }
        fl1Var.getClass();
        if (fl1Var.b.equals("multipart")) {
            uo1Var.b = fl1Var;
        } else {
            ka1.j("multipart != ", fl1Var);
        }
        int size = body.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = body.getMap(i);
            if (map == null) {
                aq1.X(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Unrecognized FormData part.", null);
                return null;
            }
            xu0 extractHeaders = extractHeaders(map.getArray("headers"), null);
            if (extractHeaders == null) {
                aq1.X(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Missing or invalid header format for FormData part.", null);
                return null;
            }
            String c = extractHeaders.c(CONTENT_TYPE_HEADER_NAME);
            if (c != null) {
                Pattern pattern2 = fl1.d;
                try {
                    fl1Var2 = aq1.z(c);
                } catch (IllegalArgumentException unused2) {
                    fl1Var2 = null;
                }
                wu0 k = extractHeaders.k();
                k.h(CONTENT_TYPE_HEADER_NAME);
                extractHeaders = k.f();
            } else {
                fl1Var2 = null;
            }
            if (map.hasKey(REQUEST_BODY_KEY_STRING) && map.getString(REQUEST_BODY_KEY_STRING) != null) {
                String string = map.getString(REQUEST_BODY_KEY_STRING);
                if (string == null) {
                    string = "";
                }
                zh2.Companion.getClass();
                uo1Var.a(extractHeaders, yh2.a(string, fl1Var2));
            } else if (!map.hasKey(REQUEST_BODY_KEY_URI) || map.getString(REQUEST_BODY_KEY_URI) == null) {
                aq1.X(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Unrecognized FormData part.", null);
            } else {
                if (fl1Var2 == null) {
                    aq1.X(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Binary FormData part needs a content-type header.", null);
                    return null;
                }
                String string2 = map.getString(REQUEST_BODY_KEY_URI);
                if (string2 == null) {
                    aq1.X(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Body must have a valid file uri", null);
                    return null;
                }
                ReactApplicationContext reactApplicationContext = getReactApplicationContext();
                reactApplicationContext.getClass();
                InputStream x = bq1.x(reactApplicationContext, string2);
                if (x == null) {
                    aq1.X(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Could not retrieve file for uri ".concat(string2), null);
                    return null;
                }
                uo1Var.a(extractHeaders, new my(fl1Var2, 3, x));
            }
        }
        return uo1Var;
    }

    private final String createDefaultUserAgent(Context context) {
        String packageName;
        PackageInfo packageInfo;
        PackageManager packageManager = context.getPackageManager();
        ApplicationInfo applicationInfo = null;
        if (packageManager == null || (packageName = context.getPackageName()) == null) {
            return null;
        }
        try {
            packageInfo = packageManager.getPackageInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        try {
            applicationInfo = packageManager.getApplicationInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        return createDefaultUserAgentInternal$ReactAndroid(packageManager, packageName, packageInfo, applicationInfo);
    }

    private final xu0 extractHeaders(ReadableArray headersArray, ReadableMap requestData) {
        String str;
        if (headersArray == null) {
            return null;
        }
        wu0 wu0Var = new wu0();
        int size = headersArray.size();
        for (int i = 0; i < size; i++) {
            ReadableArray array = headersArray.getArray(i);
            if (array == null || array.size() != 2) {
                return null;
            }
            String string = array.getString(0);
            if (string != null) {
                StringBuilder sb = new StringBuilder(string.length());
                int length = string.length();
                boolean z = false;
                for (int i2 = 0; i2 < length; i2++) {
                    char charAt = string.charAt(i2);
                    if (a21.o(charAt, 32) <= 0 || a21.o(charAt, 127) >= 0) {
                        z = true;
                    } else {
                        sb.append(charAt);
                    }
                }
                if (z) {
                    string = sb.toString();
                }
            }
            String string2 = array.getString(1);
            if (string == null || string2 == null) {
                return null;
            }
            f00.l(string);
            wu0Var.d(string, string2);
        }
        if (wu0Var.g(USER_AGENT_HEADER_NAME) == null && (str = this.defaultUserAgent) != null) {
            wu0Var.b(USER_AGENT_HEADER_NAME, str);
        }
        if (requestData == null || !requestData.hasKey(REQUEST_BODY_KEY_STRING)) {
            wu0Var.h(CONTENT_ENCODING_HEADER_NAME);
        }
        return wu0Var.f();
    }

    private final String extractOrGenerateDevToolsRequestId(ReadableMap data) {
        String string = (data != null && data.hasKey(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) && data.getType(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) == ReadableType.String) ? data.getString(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) : null;
        if (string != null) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        uuid.getClass();
        return uuid;
    }

    private final boolean isUserAgentTokenChar(char c) {
        if ('a' <= c && c < '{') {
            return true;
        }
        if ('A' > c || c >= '[') {
            return ('0' <= c && c < ':') || c == '!' || c == '#' || c == '$' || c == '%' || c == '&' || c == '\'' || c == '*' || c == '+' || c == '-' || c == '.' || c == '^' || c == '_' || c == '`' || c == '|' || c == '~';
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readWithProgress(int requestId, String devToolsRequestId, yi2 responseBody) {
        long j;
        Charset a;
        long j2 = -1;
        try {
            responseBody.getClass();
            e02 e02Var = (e02) responseBody;
            j = e02Var.k;
            try {
                j2 = e02Var.h.m();
            } catch (ClassCastException unused) {
            }
        } catch (ClassCastException unused2) {
            j = -1;
        }
        if (responseBody.n() == null) {
            a = StandardCharsets.UTF_8;
        } else {
            fl1 n = responseBody.n();
            a = n != null ? n.a(StandardCharsets.UTF_8) : null;
            if (a == null) {
                ka1.i("Null character set for Content-Type: ", responseBody.n());
                return;
            }
        }
        a.getClass();
        jp0 jp0Var = new jp0(a);
        InputStream b = responseBody.b();
        try {
            byte[] bArr = new byte[MAX_CHUNK_SIZE_BETWEEN_FLUSHES];
            ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
            while (true) {
                int read = b.read(bArr);
                if (read == -1) {
                    return;
                }
                String x0 = jp0Var.x0(read, bArr);
                devToolsRequestId.getClass();
                InspectorNetworkReporter.reportDataReceived(devToolsRequestId, x0);
                InspectorNetworkReporter.maybeStoreResponseBodyIncremental(devToolsRequestId, x0);
                if (reactApplicationContextIfActiveOrWarn != null) {
                    WritableArray createArray = Arguments.createArray();
                    ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(createArray);
                    readableArrayBuilder.add(requestId);
                    readableArrayBuilder.add(x0);
                    readableArrayBuilder.add((int) j);
                    readableArrayBuilder.add((int) j2);
                    reactApplicationContextIfActiveOrWarn.emitDeviceEvent("didReceiveNetworkIncrementalData", createArray);
                }
            }
        } finally {
            b.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void removeRequest(int requestId) {
        this.requestIds.remove(Integer.valueOf(requestId));
    }

    private final String sanitizeToUserAgentToken(String value) {
        if (value == null || value.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char charAt = value.charAt(i);
            if (isUserAgentTokenChar(charAt)) {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        r0 = ((defpackage.di) r8).a(r6);
        r9 = (com.facebook.react.bridge.WritableMap) r0.h;
        r0 = (byte[]) r0.i;
        r1 = r9.toString().getBytes(defpackage.zo.a);
        r1.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
    
        r7 = r1.length;
        r2 = r21;
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        defpackage.aq1.Z(r1, r2, r28, r20, com.swmansion.worklets.networking.WorkletsWebSocket.HTTP_OK, defpackage.ad0.h, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        r14 = r1;
        r4 = r2;
        r8 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0081, code lost:
    
        defpackage.aq1.R(r14, r4, r8, r9, r0);
        defpackage.aq1.Y(r14, r4, r8, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0087, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008e, code lost:
    
        r14 = r1;
        r8 = r28;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x021b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void sendRequestInternalReal(java.lang.String r19, java.lang.String r20, int r21, com.facebook.react.bridge.ReadableArray r22, com.facebook.react.bridge.ReadableMap r23, java.lang.String r24, boolean r25, int r26, boolean r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 909
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.modules.network.NetworkingModule.sendRequestInternalReal(java.lang.String, java.lang.String, int, com.facebook.react.bridge.ReadableArray, com.facebook.react.bridge.ReadableMap, java.lang.String, boolean, int, boolean, java.lang.String):void");
    }

    public static final void setCustomClientBuilder(az azVar) {
        Companion.getClass();
        access$setCustomClientBuilder$cp(azVar);
    }

    private final zh2 wrapRequestBodyWithProgressEmitter(zh2 requestBody, int requestId) {
        if (requestBody == null) {
            return null;
        }
        return new d02(requestBody, new as1(getReactApplicationContextIfActiveOrWarn(), requestId));
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void abortRequest(double requestIdAsDouble) {
        int i = (int) requestIdAsDouble;
        cancelRequest(i);
        removeRequest(i);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void addListener(String eventName) {
    }

    public final void addRequestBodyHandler$ReactAndroid(ur1 handler) {
        handler.getClass();
        this.requestBodyHandlers.add(handler);
    }

    public final void addResponseHandler$ReactAndroid(vr1 handler) {
        handler.getClass();
        this.responseHandlers.add(handler);
    }

    public final void addUriHandler$ReactAndroid(wr1 handler) {
        handler.getClass();
        this.uriHandlers.add(handler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    @ReactMethod
    public void clearCookies(final Callback callback) {
        callback.getClass();
        no0 no0Var = this.cookieHandler;
        no0Var.getClass();
        CookieManager a = no0Var.a();
        if (a != null) {
            a.removeAllCookies(new ValueCallback() { // from class: mo0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    Callback.this.invoke((Boolean) obj);
                }
            });
        }
    }

    public final String createDefaultUserAgentInternal$ReactAndroid(PackageManager pm, String packageName, PackageInfo packageInfo, ApplicationInfo appInfo) {
        String str;
        String sanitizeToUserAgentToken;
        CharSequence applicationLabel;
        String str2 = null;
        if (pm == null || packageName == null) {
            return null;
        }
        String sanitizeToUserAgentToken2 = sanitizeToUserAgentToken((appInfo == null || (applicationLabel = pm.getApplicationLabel(appInfo)) == null) ? null : applicationLabel.toString());
        if (sanitizeToUserAgentToken2.length() == 0) {
            sanitizeToUserAgentToken2 = sanitizeToUserAgentToken(packageName);
        }
        if (sanitizeToUserAgentToken2.length() == 0) {
            return null;
        }
        if (packageInfo != null && (str = packageInfo.versionName) != null && (sanitizeToUserAgentToken = sanitizeToUserAgentToken(str)) != null && sanitizeToUserAgentToken.length() > 0) {
            str2 = sanitizeToUserAgentToken;
        }
        return str2 != null ? st2.k(sanitizeToUserAgentToken2, "/", str2) : sanitizeToUserAgentToken2;
    }

    /* renamed from: getDefaultUserAgentForTest$ReactAndroid, reason: from getter */
    public final String getDefaultUserAgent() {
        return this.defaultUserAgent;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        xw xwVar = this.cookieJarContainer;
        if (xwVar != null) {
            ((c72) xwVar).h = new oc0(this.cookieHandler);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        this.shuttingDown = true;
        cancelAllRequests();
        this.cookieHandler.getClass();
        xw xwVar = this.cookieJarContainer;
        if (xwVar != null) {
            ((c72) xwVar).h = null;
        }
        this.requestBodyHandlers.clear();
        this.responseHandlers.clear();
        this.uriHandlers.clear();
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void removeListeners(double count) {
    }

    public final void removeRequestBodyHandler$ReactAndroid(ur1 handler) {
        handler.getClass();
        this.requestBodyHandlers.remove(handler);
    }

    public final void removeResponseHandler$ReactAndroid(vr1 handler) {
        handler.getClass();
        this.responseHandlers.remove(handler);
    }

    public final void removeUriHandler$ReactAndroid(wr1 handler) {
        handler.getClass();
        this.uriHandlers.remove(handler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void sendRequest(String method, String url, double requestIdAsDouble, ReadableArray headers, ReadableMap data, String responseType, boolean useIncrementalUpdates, double timeoutAsDouble, boolean withCredentials) {
        method.getClass();
        url.getClass();
        responseType.getClass();
        int i = (int) requestIdAsDouble;
        int i2 = (int) timeoutAsDouble;
        String extractOrGenerateDevToolsRequestId = extractOrGenerateDevToolsRequestId(data);
        try {
            sendRequestInternalReal(method, url, i, headers, data, responseType, useIncrementalUpdates, i2, withCredentials, extractOrGenerateDevToolsRequestId);
        } catch (Throwable th) {
            wg0.h("Networking", "Failed to send url request: ".concat(url), th);
            aq1.X(getReactApplicationContextIfActiveOrWarn(), i, extractOrGenerateDevToolsRequestId, th.getMessage(), th);
        }
    }

    public final void sendRequestInternal(String method, String url, int requestId, ReadableArray headers, ReadableMap data, String responseType, boolean useIncrementalUpdates, int timeout, boolean withCredentials) {
        method.getClass();
        responseType.getClass();
        sendRequestInternalReal(method, url, requestId, headers, data, responseType, useIncrementalUpdates, timeout, withCredentials, extractOrGenerateDevToolsRequestId(data));
    }
}
