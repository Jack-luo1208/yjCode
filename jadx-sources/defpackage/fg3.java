package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.blob.BlobModule;
import com.facebook.react.modules.network.InspectorNetworkReporter;
import com.facebook.react.modules.websocket.WebSocketModule;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fg3 extends wa2 {
    public final /* synthetic */ WebSocketModule m;
    public final /* synthetic */ int n;

    public fg3(WebSocketModule webSocketModule, int i) {
        this.m = webSocketModule;
        this.n = i;
    }

    @Override // defpackage.wa2
    public final void I(fe2 fe2Var, int i, String str) {
        String str2;
        fe2Var.getClass();
        str.getClass();
        WebSocketModule webSocketModule = this.m;
        boolean isInspectorNetworkReportingEnabled = webSocketModule.isInspectorNetworkReportingEnabled();
        int i2 = this.n;
        if (isInspectorNetworkReportingEnabled && (str2 = (String) webSocketModule.inspectorRequestIds.get(Integer.valueOf(i2))) != null) {
            InspectorNetworkReporter.reportWebSocketClosed(str2);
        }
        webSocketModule.inspectorRequestIds.remove(Integer.valueOf(i2));
        WritableMap createMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("id", i2);
        readableMapBuilder.put("code", i);
        readableMapBuilder.put("reason", str);
        webSocketModule.sendEvent("websocketClosed", createMap);
    }

    @Override // defpackage.wa2
    public final void J(fe2 fe2Var, int i, String str) {
        fe2Var.getClass();
        fe2Var.b(i, str);
    }

    @Override // defpackage.wa2
    public final void K(fe2 fe2Var, Exception exc) {
        String str;
        WebSocketModule webSocketModule = this.m;
        boolean isInspectorNetworkReportingEnabled = webSocketModule.isInspectorNetworkReportingEnabled();
        int i = this.n;
        if (isInspectorNetworkReportingEnabled && (str = (String) webSocketModule.inspectorRequestIds.get(Integer.valueOf(i))) != null) {
            InspectorNetworkReporter.reportWebSocketClosed(str);
        }
        webSocketModule.inspectorRequestIds.remove(Integer.valueOf(i));
        webSocketModule.notifyWebSocketFailed(i, exc.getMessage());
    }

    @Override // defpackage.wa2
    public final void L(fe2 fe2Var, nl nlVar) {
        Map map;
        String str;
        fe2Var.getClass();
        WebSocketModule webSocketModule = this.m;
        boolean isInspectorNetworkReportingEnabled = webSocketModule.isInspectorNetworkReportingEnabled();
        int i = this.n;
        if (isInspectorNetworkReportingEnabled && (str = (String) webSocketModule.inspectorRequestIds.get(Integer.valueOf(i))) != null) {
            InspectorNetworkReporter.reportWebSocketMessageReceived(str, nlVar);
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("id", i);
        createMap.putString("type", "binary");
        map = webSocketModule.contentHandlers;
        eg3 eg3Var = (eg3) map.get(Integer.valueOf(i));
        if (eg3Var != null) {
            byte[] j = nlVar.j();
            BlobModule blobModule = ((ei) eg3Var).a;
            WritableMap createMap2 = Arguments.createMap();
            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap2);
            readableMapBuilder.put("blobId", blobModule.store(j));
            readableMapBuilder.put("offset", 0);
            readableMapBuilder.put("size", j.length);
            createMap.putMap("data", createMap2);
            createMap.putString("type", "blob");
        } else {
            createMap.putString("data", nlVar.a());
        }
        webSocketModule.sendEvent("websocketMessage", createMap);
    }

    @Override // defpackage.wa2
    public final void M(fe2 fe2Var, String str) {
        Map map;
        String str2;
        fe2Var.getClass();
        WebSocketModule webSocketModule = this.m;
        boolean isInspectorNetworkReportingEnabled = webSocketModule.isInspectorNetworkReportingEnabled();
        int i = this.n;
        if (isInspectorNetworkReportingEnabled && (str2 = (String) webSocketModule.inspectorRequestIds.get(Integer.valueOf(i))) != null) {
            InspectorNetworkReporter.reportWebSocketMessageReceived(str2, str);
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("id", i);
        createMap.putString("type", "text");
        map = webSocketModule.contentHandlers;
        if (((eg3) map.get(Integer.valueOf(i))) != null) {
            createMap.putString("data", str);
        } else {
            createMap.putString("data", str);
        }
        webSocketModule.sendEvent("websocketMessage", createMap);
    }

    @Override // defpackage.wa2
    public final void N(fe2 fe2Var, xi2 xi2Var) {
        Map map;
        String str;
        xu0 xu0Var = xi2Var.n;
        WebSocketModule webSocketModule = this.m;
        map = webSocketModule.webSocketConnections;
        int i = this.n;
        map.put(Integer.valueOf(i), fe2Var);
        if (webSocketModule.isInspectorNetworkReportingEnabled() && (str = (String) webSocketModule.inspectorRequestIds.get(Integer.valueOf(i))) != null) {
            InspectorNetworkReporter.reportWebSocketHandshakeResponseReceived(str, xi2Var.l, aq1.P(xu0Var));
        }
        WritableMap createMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("id", i);
        String c = xu0Var.c("Sec-WebSocket-Protocol");
        if (c == null) {
            c = "";
        }
        readableMapBuilder.put("protocol", c);
        webSocketModule.sendEvent("websocketOpen", createMap);
    }
}
