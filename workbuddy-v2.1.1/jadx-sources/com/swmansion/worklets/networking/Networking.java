package com.swmansion.worklets.networking;

import com.swmansion.worklets.networking.Networking;
import defpackage.aq1;
import defpackage.c7;
import defpackage.c72;
import defpackage.fl1;
import defpackage.gy2;
import defpackage.i30;
import defpackage.ik;
import defpackage.jr0;
import defpackage.ka3;
import defpackage.km;
import defpackage.mc;
import defpackage.no0;
import defpackage.oc0;
import defpackage.pf2;
import defpackage.qd2;
import defpackage.qz2;
import defpackage.rm;
import defpackage.s5;
import defpackage.sw0;
import defpackage.tk;
import defpackage.to0;
import defpackage.uk;
import defpackage.ut1;
import defpackage.vd2;
import defpackage.vt1;
import defpackage.wa2;
import defpackage.ws;
import defpackage.ww;
import defpackage.xi2;
import defpackage.xu0;
import defpackage.xw;
import defpackage.y01;
import defpackage.yi2;
import defpackage.z01;
import defpackage.zh2;
import defpackage.zo;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0005\u0018\u0000 M2\u00020\u0001:\u0002MNB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J]\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#Je\u0010%\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b%\u0010&JQ\u0010*\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\u0011\u001a\u00020)H\u0007¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\f2\u0006\u0010,\u001a\u00020\nH\u0007¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\f2\u0006\u0010,\u001a\u00020\nH\u0007¢\u0006\u0004\b/\u0010.J'\u00102\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\f2\u0006\u00100\u001a\u00020!2\u0006\u00101\u001a\u00020\u0004H\u0007¢\u0006\u0004\b2\u00103J!\u00106\u001a\u0004\u0018\u00010\u00042\u0006\u00104\u001a\u00020\n2\u0006\u00105\u001a\u00020\u0004H\u0007¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\fH\u0007¢\u0006\u0004\b8\u00109R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010<\u001a\u0004\bB\u0010CR \u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00120E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR \u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020H0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010GR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001a0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006O"}, d2 = {"Lcom/swmansion/worklets/networking/Networking;", "", "<init>", "()V", "", "method", "url", "", "headerNames", "headerValues", "", "body", "", "timeoutMs", "", "withCredentials", "Lcom/swmansion/worklets/networking/NetworkRequestListener;", "listener", "Lkm;", "buildCall", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[BDZLcom/swmansion/worklets/networking/NetworkRequestListener;)Lkm;", "Lxi2;", "response", "", "handleResponse", "(Lxi2;Lcom/swmansion/worklets/networking/NetworkRequestListener;)V", "", "requestId", "cleanup", "(J)V", "call", "Ljava/io/IOException;", "e", "", "errorCode", "(JLkm;Ljava/io/IOException;)I", "requestIdAsDouble", "sendRequest", "(DLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[BDZLcom/swmansion/worklets/networking/NetworkRequestListener;)V", "socketIdAsDouble", "protocols", "Lcom/swmansion/worklets/networking/WebSocketListener;", "connectWebSocket", "(DLjava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/swmansion/worklets/networking/WebSocketListener;)V", "message", "sendWebSocketText", "(D[B)V", "sendWebSocketBinary", "code", "reason", "closeWebSocket", "(DILjava/lang/String;)V", "bytes", "label", "decodeText", "([BLjava/lang/String;)Ljava/lang/String;", "abortRequest", "(D)V", "Lno0;", "mCookieHandler$delegate", "Lkotlin/Lazy;", "getMCookieHandler", "()Lno0;", "mCookieHandler", "Lvt1;", "mClient$delegate", "getMClient", "()Lvt1;", "mClient", "Ljava/util/concurrent/ConcurrentHashMap;", "mCalls", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/swmansion/worklets/networking/WorkletsWebSocket;", "mWebSockets", "", "mAbortedIds", "Ljava/util/Set;", "Companion", "ProgressRequestBody", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Networking {
    public static final int ERROR_ABORTED = 2;
    public static final int ERROR_NETWORK = 0;
    public static final int ERROR_TIMEOUT = 1;
    private static final int MAX_CLOSE_REASON_BYTES = 123;
    private static final long PROGRESS_INTERVAL_MS = 50;
    private static final long READ_BUFFER_SIZE = 65536;
    private final Set<Long> mAbortedIds;
    private static final Set<String> METHODS_REQUIRING_BODY = mc.E0(new String[]{"POST", "PUT", "PATCH"});

    /* renamed from: mCookieHandler$delegate, reason: from kotlin metadata */
    private final Lazy mCookieHandler = new qz2(new s5(13));

    /* renamed from: mClient$delegate, reason: from kotlin metadata */
    private final Lazy mClient = new qz2(new c7(19, this));
    private final ConcurrentHashMap<Long, km> mCalls = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Long, WorkletsWebSocket> mWebSockets = new ConcurrentHashMap<>();

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swmansion/worklets/networking/Networking$ProgressRequestBody;", "Lzh2;", "", "body", "Lfl1;", "contentType", "Lcom/swmansion/worklets/networking/NetworkRequestListener;", "listener", "<init>", "([BLfl1;Lcom/swmansion/worklets/networking/NetworkRequestListener;)V", "()Lfl1;", "", "contentLength", "()J", "Ltk;", "sink", "", "writeTo", "(Ltk;)V", "[B", "Lfl1;", "Lcom/swmansion/worklets/networking/NetworkRequestListener;", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ProgressRequestBody extends zh2 {
        private final byte[] body;
        private final fl1 contentType;
        private final NetworkRequestListener listener;

        public ProgressRequestBody(byte[] bArr, fl1 fl1Var, NetworkRequestListener networkRequestListener) {
            bArr.getClass();
            networkRequestListener.getClass();
            this.body = bArr;
            this.contentType = fl1Var;
            this.listener = networkRequestListener;
        }

        @Override // defpackage.zh2
        public long contentLength() {
            return this.body.length;
        }

        @Override // defpackage.zh2
        /* renamed from: contentType, reason: from getter */
        public fl1 getContentType() {
            return this.contentType;
        }

        @Override // defpackage.zh2
        public void writeTo(final tk sink) {
            sink.getClass();
            final pf2 pf2Var = new pf2();
            final pf2 pf2Var2 = new pf2();
            final long length = this.body.length;
            qd2 qd2Var = new qd2(new to0(sink) { // from class: com.swmansion.worklets.networking.Networking$ProgressRequestBody$writeTo$countingSink$1
                @Override // defpackage.to0, defpackage.rs2
                public void write(ik source, long byteCount) {
                    NetworkRequestListener networkRequestListener;
                    source.getClass();
                    super.write(source, byteCount);
                    pf2Var.h += byteCount;
                    long currentTimeMillis = System.currentTimeMillis();
                    if (pf2Var.h == length || currentTimeMillis - pf2Var2.h >= 50) {
                        pf2Var2.h = currentTimeMillis;
                        networkRequestListener = this.listener;
                        networkRequestListener.onUploadProgress(pf2Var.h, length);
                    }
                }
            });
            qd2Var.write(this.body);
            qd2Var.flush();
            if (pf2Var.h == 0) {
                this.listener.onUploadProgress(0L, 0L);
            }
        }
    }

    public Networking() {
        Set<Long> newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        newSetFromMap.getClass();
        this.mAbortedIds = newSetFromMap;
    }

    private final km buildCall(String method, String url, String[] headerNames, String[] headerValues, byte[] body, double timeoutMs, boolean withCredentials, NetworkRequestListener listener) {
        i30 i30Var = new i30(3);
        i30Var.q(url);
        int length = headerNames.length;
        ProgressRequestBody progressRequestBody = null;
        fl1 fl1Var = null;
        for (int i = 0; i < length; i++) {
            i30Var.a(headerNames[i], headerValues[i]);
            if (gy2.x0(headerNames[i], "content-type")) {
                Pattern pattern = fl1.d;
                String str = headerValues[i];
                str.getClass();
                try {
                    fl1Var = aq1.z(str);
                } catch (IllegalArgumentException unused) {
                    fl1Var = null;
                }
            }
        }
        if (body != null) {
            progressRequestBody = new ProgressRequestBody(body, fl1Var, listener);
        } else {
            Set<String> set = METHODS_REQUIRING_BODY;
            String upperCase = method.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            if (set.contains(upperCase)) {
                progressRequestBody = new ProgressRequestBody(new byte[0], fl1Var, listener);
            }
        }
        i30Var.k(method, progressRequestBody);
        ut1 a = getMClient().a();
        long j = timeoutMs > 0.0d ? (long) timeoutMs : 0L;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        a.w = ka3.b(j, timeUnit);
        if (!withCredentials) {
            a.j = ww.b;
        }
        return new vd2(new vt1(a), i30Var.b(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanup(long requestId) {
        this.mCalls.remove(Long.valueOf(requestId));
        this.mAbortedIds.remove(Long.valueOf(requestId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit connectWebSocket$lambda$3(Networking networking, long j) {
        networking.mWebSockets.remove(Long.valueOf(j));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int errorCode(long requestId, km call, IOException e) {
        if (this.mAbortedIds.contains(Long.valueOf(requestId))) {
            return 2;
        }
        if (e instanceof InterruptedIOException) {
            return 1;
        }
        return ((vd2) call).s ? 2 : 0;
    }

    private final vt1 getMClient() {
        return (vt1) this.mClient.getValue();
    }

    private final no0 getMCookieHandler() {
        return (no0) this.mCookieHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleResponse(xi2 response, NetworkRequestListener listener) {
        xu0 xu0Var = response.n;
        int size = xu0Var.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = xu0Var.h(i);
        }
        int size2 = xu0Var.size();
        String[] strArr2 = new String[size2];
        for (int i2 = 0; i2 < size2; i2++) {
            strArr2[i2] = xu0Var.m(i2);
        }
        listener.onResponse(response.l, response.k, strArr, strArr2, ((sw0) response.i.j).i);
        yi2 yi2Var = response.o;
        if (yi2Var == null) {
            listener.onComplete(new byte[0]);
            return;
        }
        long m = yi2Var.m();
        uk r = yi2Var.r();
        ik ikVar = new ik();
        long j = 0;
        while (r.read(ikVar, READ_BUFFER_SIZE) != -1) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - j >= PROGRESS_INTERVAL_MS) {
                listener.onDownloadProgress(ikVar.i, m);
                j = currentTimeMillis;
            }
        }
        listener.onComplete(ikVar.y(ikVar.i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final vt1 mClient_delegate$lambda$1(Networking networking) {
        vt1 vt1Var = new vt1(wa2.l());
        ww wwVar = vt1Var.q;
        xw xwVar = wwVar instanceof xw ? (xw) wwVar : null;
        if (xwVar != null) {
            ((c72) xwVar).h = new oc0(networking.getMCookieHandler());
        }
        return vt1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final no0 mCookieHandler_delegate$lambda$0() {
        return new no0();
    }

    public final void abortRequest(double requestIdAsDouble) {
        long j = (long) requestIdAsDouble;
        this.mAbortedIds.add(Long.valueOf(j));
        km kmVar = this.mCalls.get(Long.valueOf(j));
        if (kmVar != null) {
            ((vd2) kmVar).d();
        }
    }

    public final void closeWebSocket(double socketIdAsDouble, int code, String reason) {
        WorkletsWebSocket workletsWebSocket;
        reason.getClass();
        byte[] bytes = reason.getBytes(zo.a);
        bytes.getClass();
        if (bytes.length <= MAX_CLOSE_REASON_BYTES && (workletsWebSocket = this.mWebSockets.get(Long.valueOf((long) socketIdAsDouble))) != null) {
            workletsWebSocket.close(code, reason);
        }
    }

    public final void connectWebSocket(double socketIdAsDouble, String url, String[] protocols, String[] headerNames, String[] headerValues, WebSocketListener listener) {
        url.getClass();
        protocols.getClass();
        headerNames.getClass();
        headerValues.getClass();
        listener.getClass();
        final long j = (long) socketIdAsDouble;
        List C0 = mc.C0(protocols);
        z01 z01Var = new z01(0, headerNames.length - 1, 1);
        ArrayList arrayList = new ArrayList(ws.T(z01Var));
        Iterator it = z01Var.iterator();
        while (true) {
            y01 y01Var = (y01) it;
            if (!y01Var.j) {
                WorkletsWebSocket workletsWebSocket = new WorkletsWebSocket(url, C0, arrayList, getMCookieHandler(), listener, new jr0() { // from class: sr1
                    @Override // defpackage.jr0
                    public final Object invoke() {
                        Unit connectWebSocket$lambda$3;
                        connectWebSocket$lambda$3 = Networking.connectWebSocket$lambda$3(Networking.this, j);
                        return connectWebSocket$lambda$3;
                    }
                });
                this.mWebSockets.put(Long.valueOf(j), workletsWebSocket);
                workletsWebSocket.connect();
                return;
            }
            int nextInt = y01Var.nextInt();
            arrayList.add(new Pair(headerNames[nextInt], headerValues[nextInt]));
        }
    }

    public final String decodeText(byte[] bytes, String label) {
        bytes.getClass();
        label.getClass();
        try {
            Charset forName = Charset.forName(label);
            forName.getClass();
            return new String(bytes, forName);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final void sendRequest(double requestIdAsDouble, String method, String url, String[] headerNames, String[] headerValues, byte[] body, double timeoutMs, boolean withCredentials, final NetworkRequestListener listener) {
        method.getClass();
        url.getClass();
        headerNames.getClass();
        headerValues.getClass();
        listener.getClass();
        final long j = (long) requestIdAsDouble;
        try {
            km buildCall = buildCall(method, url, headerNames, headerValues, body, timeoutMs, withCredentials, listener);
            this.mCalls.put(Long.valueOf(j), buildCall);
            if (this.mAbortedIds.contains(Long.valueOf(j))) {
                ((vd2) buildCall).d();
            }
            ((vd2) buildCall).e(new rm() { // from class: com.swmansion.worklets.networking.Networking$sendRequest$1
                @Override // defpackage.rm
                public void onFailure(km call, IOException e) {
                    int errorCode;
                    call.getClass();
                    e.getClass();
                    errorCode = Networking.this.errorCode(j, call, e);
                    Networking.this.cleanup(j);
                    NetworkRequestListener networkRequestListener = listener;
                    String message = e.getMessage();
                    if (message == null) {
                        message = e.getClass().getSimpleName();
                    }
                    networkRequestListener.onError(errorCode, message);
                }

                @Override // defpackage.rm
                public void onResponse(km call, xi2 response) {
                    call.getClass();
                    response.getClass();
                    try {
                        try {
                            Networking.this.handleResponse(response, listener);
                            response.close();
                        } finally {
                        }
                    } finally {
                        try {
                            Networking.this.cleanup(j);
                        } catch (Throwable th) {
                        }
                    }
                    Networking.this.cleanup(j);
                }
            });
        } catch (Exception e) {
            cleanup(j);
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            listener.onError(0, message);
        }
    }

    public final void sendWebSocketBinary(double socketIdAsDouble, byte[] message) {
        message.getClass();
        WorkletsWebSocket workletsWebSocket = this.mWebSockets.get(Long.valueOf((long) socketIdAsDouble));
        if (workletsWebSocket != null) {
            workletsWebSocket.sendBinary(message);
        }
    }

    public final void sendWebSocketText(double socketIdAsDouble, byte[] message) {
        message.getClass();
        WorkletsWebSocket workletsWebSocket = this.mWebSockets.get(Long.valueOf((long) socketIdAsDouble));
        if (workletsWebSocket != null) {
            workletsWebSocket.sendText(message);
        }
    }
}
