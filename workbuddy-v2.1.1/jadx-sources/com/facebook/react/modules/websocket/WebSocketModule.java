package com.facebook.react.modules.websocket;

import com.facebook.fbreact.specs.NativeWebSocketModuleSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.network.InspectorNetworkReporter;
import defpackage.aq1;
import defpackage.az;
import defpackage.c9;
import defpackage.dg3;
import defpackage.eg3;
import defpackage.fe2;
import defpackage.fg3;
import defpackage.gy2;
import defpackage.i30;
import defpackage.ir0;
import defpackage.jv1;
import defpackage.ka3;
import defpackage.nb0;
import defpackage.nl;
import defpackage.no0;
import defpackage.st2;
import defpackage.t92;
import defpackage.ut1;
import defpackage.vt1;
import defpackage.w82;
import defpackage.wa2;
import defpackage.wg0;
import defpackage.ww;
import defpackage.xu0;
import defpackage.ya;
import defpackage.yx2;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 D2\u00020\u0001:\u0002\u001eEB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\u000f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J3\u0010(\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010\u00122\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J)\u0010,\u001a\u00020\r2\u0006\u0010*\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010\f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\r2\u0006\u00100\u001a\u00020\f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b1\u0010/J\u001d\u00101\u001a\u00020\r2\u0006\u00103\u001a\u0002022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b1\u00104J\u0017\u00105\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\r2\u0006\u00109\u001a\u00020&H\u0016¢\u0006\u0004\b:\u00106R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R \u0010?\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001e0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010>R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR \u0010C\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010>¨\u0006F"}, d2 = {"Lcom/facebook/react/modules/websocket/WebSocketModule;", "Lcom/facebook/fbreact/specs/NativeWebSocketModuleSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "context", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "isInspectorNetworkReportingEnabled", "()Z", "", "id", "Lkotlin/Function1;", "", "", "block", "reportToInspector", "(ILkotlin/jvm/functions/Function1;)V", "eventName", "Lcom/facebook/react/bridge/ReadableMap;", "params", "sendEvent", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V", "message", "notifyWebSocketFailed", "(ILjava/lang/String;)V", "uri", "getCookie", "(Ljava/lang/String;)Ljava/lang/String;", "invalidate", "()V", "Leg3;", "contentHandler", "setContentHandler", "(ILeg3;)V", "url", "Lcom/facebook/react/bridge/ReadableArray;", "protocols", "options", "", "socketID", "connect", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;D)V", "code", "reason", "close", "(DLjava/lang/String;D)V", "send", "(Ljava/lang/String;D)V", "base64String", "sendBinary", "Lnl;", "byteString", "(Lnl;I)V", "ping", "(D)V", "addListener", "(Ljava/lang/String;)V", "count", "removeListeners", "", "Lfe2;", "webSocketConnections", "Ljava/util/Map;", "contentHandlers", "Lno0;", "cookieHandler", "Lno0;", "inspectorRequestIds", "Companion", "dg3", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = "WebSocketModule")
/* loaded from: classes.dex */
public final class WebSocketModule extends NativeWebSocketModuleSpec {
    public static final dg3 Companion = new dg3();
    public static final String NAME = "WebSocketModule";
    private static az customClientBuilder;
    private final Map<Integer, eg3> contentHandlers;
    private final no0 cookieHandler;
    private final Map<Integer, String> inspectorRequestIds;
    private final Map<Integer, fe2> webSocketConnections;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocketModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        this.webSocketConnections = new ConcurrentHashMap();
        this.contentHandlers = new ConcurrentHashMap();
        this.cookieHandler = new no0();
        this.inspectorRequestIds = new ConcurrentHashMap();
    }

    public static final /* synthetic */ az access$getCustomClientBuilder$cp() {
        return null;
    }

    public static final /* synthetic */ void access$setCustomClientBuilder$cp(az azVar) {
    }

    private final String getCookie(String uri) {
        try {
            List list = (List) this.cookieHandler.get(new URI(dg3.a(Companion, uri)), new HashMap()).get("Cookie");
            if (list != null && !list.isEmpty()) {
                return (String) list.get(0);
            }
            return null;
        } catch (IOException unused) {
            ya.i(st2.j("Unable to get cookie from ", uri));
            return null;
        } catch (URISyntaxException unused2) {
            ya.i(st2.j("Unable to get cookie from ", uri));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isInspectorNetworkReportingEnabled() {
        return ir0.d.fuseboxWebSocketEventsEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyWebSocketFailed(int id, String message) {
        WritableMap createMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("id", id);
        readableMapBuilder.put("message", message);
        sendEvent("websocketFailed", createMap);
    }

    private final void reportToInspector(int id, Function1 block) {
        String str;
        if (!isInspectorNetworkReportingEnabled() || (str = (String) this.inspectorRequestIds.get(Integer.valueOf(id))) == null) {
            return;
        }
        block.invoke(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendEvent(String eventName, ReadableMap params) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        if (reactApplicationContext.hasActiveReactInstance()) {
            reactApplicationContext.emitDeviceEvent(eventName, params);
        }
    }

    public static final void setCustomClientBuilder(az azVar) {
        Companion.getClass();
        access$setCustomClientBuilder$cp(azVar);
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void addListener(String eventName) {
        eventName.getClass();
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void close(double code, String reason, double socketID) {
        int i = (int) socketID;
        fe2 fe2Var = this.webSocketConnections.get(Integer.valueOf(i));
        if (fe2Var == null) {
            return;
        }
        try {
            fe2Var.b((int) code, reason);
            this.webSocketConnections.remove(Integer.valueOf(i));
            this.contentHandlers.remove(Integer.valueOf(i));
        } catch (Exception e) {
            wg0.h("ReactNative", "Could not close WebSocket connection for id " + i, e);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void connect(String url, ReadableArray protocols, ReadableMap options, double socketID) {
        boolean z;
        url.getClass();
        int i = (int) socketID;
        vt1 vt1Var = wa2.l;
        if (vt1Var == null) {
            vt1 vt1Var2 = new vt1(wa2.l());
            wa2.l = vt1Var2;
            vt1Var = vt1Var2;
        }
        ut1 a = vt1Var.a();
        a.j = ww.b;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        a.a(10L, timeUnit);
        a.z = ka3.b(10L, timeUnit);
        a.b(0L, TimeUnit.MINUTES);
        Companion.getClass();
        access$getCustomClientBuilder$cp();
        vt1 vt1Var3 = new vt1(a);
        i30 i30Var = new i30(3);
        i30Var.o(Integer.valueOf(i));
        i30Var.q(url);
        String cookie = getCookie(url);
        if (cookie != null) {
            i30Var.a("Cookie", cookie);
        }
        if (options != null && options.hasKey("headers") && options.getType("headers") == ReadableType.Map) {
            ReadableMap map = options.getMap("headers");
            if (map == null) {
                w82.r("Required value was null.");
                return;
            }
            ReadableMapKeySetIterator keySetIterator = map.keySetIterator();
            z = false;
            while (keySetIterator.hasNextKey()) {
                String nextKey = keySetIterator.nextKey();
                if (ReadableType.String == map.getType(nextKey)) {
                    if (gy2.x0(nextKey, "origin")) {
                        z = true;
                    }
                    String string = map.getString(nextKey);
                    if (string == null) {
                        w82.d(jv1.g("value for name ", nextKey, " == null"));
                        return;
                    }
                    i30Var.a(nextKey, string);
                } else {
                    wg0.t("ReactNative", "Ignoring: requested " + nextKey + ", value not a string");
                }
            }
        } else {
            z = false;
        }
        if (!z) {
            i30Var.a("origin", dg3.a(Companion, url));
        }
        String str = null;
        if (protocols != null && protocols.size() > 0) {
            StringBuilder sb = new StringBuilder("");
            int size = protocols.size();
            for (int i2 = 0; i2 < size; i2++) {
                String string2 = protocols.getString(i2);
                String obj = string2 != null ? yx2.f1(string2).toString() : null;
                if (obj != null && obj.length() != 0 && !yx2.F0(obj, ",")) {
                    sb.append(obj);
                    sb.append(",");
                }
            }
            if (sb.length() > 0) {
                sb.replace(sb.length() - 1, sb.length(), "");
                i30Var.a("Sec-WebSocket-Protocol", sb.toString());
            }
        }
        c9 b = i30Var.b();
        if (isInspectorNetworkReportingEnabled()) {
            if (options != null && options.hasKey("unstable_devToolsRequestId") && options.getType("unstable_devToolsRequestId") == ReadableType.String) {
                str = options.getString("unstable_devToolsRequestId");
            }
            if (str == null) {
                str = UUID.randomUUID().toString();
                str.getClass();
            }
            this.inspectorRequestIds.put(Integer.valueOf(i), str);
            InspectorNetworkReporter.reportWebSocketCreated(str, url);
            InspectorNetworkReporter.reportWebSocketWillSendHandshakeRequest(str, aq1.P((xu0) b.l));
        }
        vt1Var3.b(b, new fg3(this, i));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        Iterator<fe2> it = this.webSocketConnections.values().iterator();
        while (it.hasNext()) {
            it.next().b(1001, null);
        }
        this.webSocketConnections.clear();
        this.contentHandlers.clear();
        this.inspectorRequestIds.clear();
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void ping(double socketID) {
        int i = (int) socketID;
        fe2 fe2Var = this.webSocketConnections.get(Integer.valueOf(i));
        if (fe2Var != null) {
            try {
                nl nlVar = nl.k;
                nlVar.getClass();
                fe2Var.g(nlVar, 2);
                return;
            } catch (Exception e) {
                notifyWebSocketFailed(i, e.getMessage());
                return;
            }
        }
        WritableMap createMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("id", i);
        readableMapBuilder.put("message", "client is null");
        sendEvent("websocketFailed", createMap);
        WritableMap createMap2 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(createMap2);
        readableMapBuilder2.put("id", i);
        readableMapBuilder2.put("code", 0);
        readableMapBuilder2.put("reason", "client is null");
        sendEvent("websocketClosed", createMap2);
        this.webSocketConnections.remove(Integer.valueOf(i));
        this.contentHandlers.remove(Integer.valueOf(i));
        this.inspectorRequestIds.remove(Integer.valueOf(i));
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void removeListeners(double count) {
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void send(String message, double socketID) {
        String str;
        message.getClass();
        int i = (int) socketID;
        fe2 fe2Var = this.webSocketConnections.get(Integer.valueOf(i));
        if (fe2Var != null) {
            try {
                if (isInspectorNetworkReportingEnabled() && (str = (String) this.inspectorRequestIds.get(Integer.valueOf(i))) != null) {
                    InspectorNetworkReporter.reportWebSocketMessageSent(str, message);
                }
                fe2Var.h(message);
                return;
            } catch (Exception e) {
                notifyWebSocketFailed(i, e.getMessage());
                return;
            }
        }
        WritableMap createMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("id", i);
        readableMapBuilder.put("message", "client is null");
        sendEvent("websocketFailed", createMap);
        WritableMap createMap2 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(createMap2);
        readableMapBuilder2.put("id", i);
        readableMapBuilder2.put("code", 0);
        readableMapBuilder2.put("reason", "client is null");
        sendEvent("websocketClosed", createMap2);
        this.webSocketConnections.remove(Integer.valueOf(i));
        this.contentHandlers.remove(Integer.valueOf(i));
        this.inspectorRequestIds.remove(Integer.valueOf(i));
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void sendBinary(String base64String, double socketID) {
        String str;
        base64String.getClass();
        int i = (int) socketID;
        fe2 fe2Var = this.webSocketConnections.get(Integer.valueOf(i));
        if (fe2Var != null) {
            try {
                nl nlVar = nl.k;
                nl i2 = nb0.i(base64String);
                if (i2 == null) {
                    throw new IllegalStateException("bytes == null");
                }
                if (isInspectorNetworkReportingEnabled() && (str = (String) this.inspectorRequestIds.get(Integer.valueOf(i))) != null) {
                    InspectorNetworkReporter.reportWebSocketMessageSent(str, i2);
                }
                fe2Var.g(i2, 2);
                return;
            } catch (Exception e) {
                notifyWebSocketFailed(i, e.getMessage());
                return;
            }
        }
        WritableMap createMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("id", i);
        readableMapBuilder.put("message", "client is null");
        sendEvent("websocketFailed", createMap);
        WritableMap createMap2 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(createMap2);
        readableMapBuilder2.put("id", i);
        readableMapBuilder2.put("code", 0);
        readableMapBuilder2.put("reason", "client is null");
        sendEvent("websocketClosed", createMap2);
        this.webSocketConnections.remove(Integer.valueOf(i));
        this.contentHandlers.remove(Integer.valueOf(i));
        this.inspectorRequestIds.remove(Integer.valueOf(i));
    }

    public final void sendBinary(nl byteString, int id) {
        String str;
        byteString.getClass();
        fe2 fe2Var = this.webSocketConnections.get(Integer.valueOf(id));
        if (fe2Var != null) {
            try {
                if (isInspectorNetworkReportingEnabled() && (str = (String) this.inspectorRequestIds.get(Integer.valueOf(id))) != null) {
                    InspectorNetworkReporter.reportWebSocketMessageSent(str, byteString);
                }
                fe2Var.g(byteString, 2);
                return;
            } catch (Exception e) {
                notifyWebSocketFailed(id, e.getMessage());
                return;
            }
        }
        WritableMap createMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("id", id);
        readableMapBuilder.put("message", "client is null");
        sendEvent("websocketFailed", createMap);
        WritableMap createMap2 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(createMap2);
        readableMapBuilder2.put("id", id);
        readableMapBuilder2.put("code", 0);
        readableMapBuilder2.put("reason", "client is null");
        sendEvent("websocketClosed", createMap2);
        this.webSocketConnections.remove(Integer.valueOf(id));
        this.contentHandlers.remove(Integer.valueOf(id));
        this.inspectorRequestIds.remove(Integer.valueOf(id));
    }

    public final void setContentHandler(int id, eg3 contentHandler) {
        Map<Integer, eg3> map = this.contentHandlers;
        if (contentHandler != null) {
            map.put(Integer.valueOf(id), contentHandler);
        } else {
            map.remove(Integer.valueOf(id));
        }
    }
}
