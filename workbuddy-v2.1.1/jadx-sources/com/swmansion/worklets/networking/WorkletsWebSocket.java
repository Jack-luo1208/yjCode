package com.swmansion.worklets.networking;

import android.security.NetworkSecurityPolicy;
import android.util.Base64;
import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import defpackage.a21;
import defpackage.a6;
import defpackage.ad0;
import defpackage.fy2;
import defpackage.gy2;
import defpackage.jr0;
import defpackage.jv1;
import defpackage.ld3;
import defpackage.mc;
import defpackage.of2;
import defpackage.qf2;
import defpackage.si3;
import defpackage.st2;
import defpackage.ti3;
import defpackage.us;
import defpackage.w82;
import defpackage.wu1;
import defpackage.ya;
import defpackage.yx2;
import defpackage.z01;
import defpackage.z7;
import defpackage.zo;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.CookieHandler;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.net.URI;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.SocketFactory;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 w2\u00020\u0001:\u0002xwBW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00060\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u0012J\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u0012J\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010&\u001a\u00028\u0000\"\b\b\u0000\u0010$*\u00020#2\u0006\u0010%\u001a\u00028\u0000H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020+2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u0018H\u0002¢\u0006\u0004\b,\u0010-J'\u00100\u001a\u00020\r2\u0006\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0018H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b2\u00103J\u0017\u00107\u001a\u0002062\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00022\u0006\u00105\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\rH\u0002¢\u0006\u0004\b<\u0010\u0012J!\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010=\u001a\u00020\u00182\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\r2\u0006\u0010A\u001a\u00020\u0013H\u0002¢\u0006\u0004\bB\u0010\u0016J\u0017\u0010C\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010E\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\bG\u0010DJ'\u0010J\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\r2\u0006\u0010A\u001a\u00020\u0013H\u0002¢\u0006\u0004\bL\u0010\u0016J\u000f\u0010M\u001a\u00020\rH\u0002¢\u0006\u0004\bM\u0010\u0012J\u001f\u0010O\u001a\u00020\r2\u0006\u0010N\u001a\u00020\u00182\u0006\u0010A\u001a\u00020\u0013H\u0002¢\u0006\u0004\bO\u0010PJ\u001d\u0010R\u001a\u00020\r2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\bR\u0010SJ\u001f\u0010T\u001a\u00020\r2\u0006\u0010N\u001a\u00020\u00182\u0006\u0010A\u001a\u00020\u0013H\u0002¢\u0006\u0004\bT\u0010PJ\u001f\u0010U\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020H2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bW\u0010XJ\u0019\u0010Z\u001a\u00020\r2\b\u0010Y\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\bZ\u0010[R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\\R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010]R&\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010]R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010^R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010_R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010`R\u0014\u0010a\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010j\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010Y\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010lR\u0018\u0010m\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010p\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010r\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010t\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010sR\u0016\u0010u\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010sR\u0014\u0010v\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010e¨\u0006y"}, d2 = {"Lcom/swmansion/worklets/networking/WorkletsWebSocket;", "", "", "url", "", "protocols", "Lkotlin/Pair;", "headers", "Ljava/net/CookieHandler;", "cookieHandler", "Lcom/swmansion/worklets/networking/WebSocketListener;", "listener", "Lkotlin/Function0;", "", "onSettled", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/net/CookieHandler;Lcom/swmansion/worklets/networking/WebSocketListener;Ljr0;)V", "connect", "()V", "", "message", "sendText", "([B)V", "sendBinary", "", "code", "reason", "close", "(ILjava/lang/String;)V", "cancel", "run", "Ljava/net/URI;", "uri", "checkCleartextPermitted", "(Ljava/net/URI;)V", "Ljava/net/Socket;", "T", "candidate", "register", "(Ljava/net/Socket;)Ljava/net/Socket;", "openSocket", "(Ljava/net/URI;)Ljava/net/Socket;", "port", "Ljava/net/Proxy;", "selectProxy", "(Ljava/net/URI;I)Ljava/net/Proxy;", "plain", "host", "tunnelThroughProxy", "(Ljava/net/Socket;Ljava/lang/String;I)V", "handshake", "(Ljava/net/URI;)Ljava/lang/String;", "Ljava/io/DataInputStream;", "stream", "Lcom/swmansion/worklets/networking/WorkletsWebSocket$HttpResponse;", "readHttpResponse", "(Ljava/io/DataInputStream;)Lcom/swmansion/worklets/networking/WorkletsWebSocket$HttpResponse;", "Ljava/io/InputStream;", "readLine", "(Ljava/io/InputStream;)Ljava/lang/String;", "readFrames", "indicator", "", "readPayloadLength", "(ILjava/io/DataInputStream;)Ljava/lang/Long;", "payload", "handleClose", "protocolError", "(Ljava/lang/String;)V", "fail", "(Ljava/lang/String;I)V", "abort", "", "wasClean", "settle", "(ILjava/lang/String;Z)V", "sendPong", "scheduleForcedClose", "opcode", "enqueueData", "(I[B)V", "action", "enqueue", "(Ljr0;)V", "writeFrame", "closePayload", "(I[B)[B", "isValidReceivedCloseCode", "(I)Z", "socket", "closeQuietly", "(Ljava/net/Socket;)V", "Ljava/lang/String;", "Ljava/util/List;", "Ljava/net/CookieHandler;", "Lcom/swmansion/worklets/networking/WebSocketListener;", "Ljr0;", "lock", "Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "settled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/security/SecureRandom;", "random", "Ljava/security/SecureRandom;", "Ljava/util/concurrent/ExecutorService;", "writer", "Ljava/util/concurrent/ExecutorService;", "Ljava/net/Socket;", "input", "Ljava/io/DataInputStream;", "Ljava/io/OutputStream;", "output", "Ljava/io/OutputStream;", "closeSent", "Z", "failed", "opened", "pongPending", "Companion", "HttpResponse", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class WorkletsWebSocket {

    @Deprecated
    public static final int BYTE_MASK = 255;

    @Deprecated
    public static final int CLOSE_ABNORMAL = 1006;

    @Deprecated
    public static final int CLOSE_BAD_GATEWAY = 1014;

    @Deprecated
    public static final int CLOSE_INVALID_PAYLOAD = 1007;

    @Deprecated
    public static final int CLOSE_MESSAGE_TOO_BIG = 1009;

    @Deprecated
    public static final int CLOSE_NORMAL = 1000;

    @Deprecated
    public static final int CLOSE_NO_STATUS = 1005;

    @Deprecated
    public static final int CLOSE_PROTOCOL_ERROR = 1002;

    @Deprecated
    public static final int CLOSE_TIMEOUT_MS = 60000;

    @Deprecated
    public static final int CLOSE_UNSUPPORTED_DATA = 1003;

    @Deprecated
    public static final int CONNECT_TIMEOUT_MS = 30000;

    @Deprecated
    public static final int CONTROL_OPCODE_BIT = 8;

    @Deprecated
    public static final int DEFAULT_PORT = 80;

    @Deprecated
    public static final int DEFAULT_TLS_PORT = 443;

    @Deprecated
    public static final int FIN_BIT = 128;
    private static final ScheduledExecutorService FORCED_CLOSE_TIMER;

    @Deprecated
    public static final int HTTP_OK = 200;

    @Deprecated
    public static final int HTTP_SWITCHING_PROTOCOLS = 101;

    @Deprecated
    public static final int LENGTH_16_BIT = 126;

    @Deprecated
    public static final int LENGTH_64_BIT = 127;

    @Deprecated
    public static final int LENGTH_MASK = 127;

    @Deprecated
    public static final int MASK_BIT = 128;

    @Deprecated
    public static final int MASK_BYTES = 4;

    @Deprecated
    public static final int MAX_16_BIT_LENGTH = 65535;

    @Deprecated
    public static final int MAX_CONTROL_PAYLOAD = 125;

    @Deprecated
    public static final int MAX_HANDSHAKE_BYTES = 65536;

    @Deprecated
    public static final int MAX_MESSAGE_BYTES = 16777216;

    @Deprecated
    public static final int OPCODE_BINARY = 2;

    @Deprecated
    public static final int OPCODE_CLOSE = 8;

    @Deprecated
    public static final int OPCODE_CONTINUATION = 0;

    @Deprecated
    public static final int OPCODE_MASK = 15;

    @Deprecated
    public static final int OPCODE_PING = 9;

    @Deprecated
    public static final int OPCODE_PONG = 10;

    @Deprecated
    public static final int OPCODE_TEXT = 1;

    @Deprecated
    public static final int RSV_BITS = 112;

    @Deprecated
    public static final int STATUS_LINE_PARTS = 3;

    @Deprecated
    public static final String WEBSOCKET_GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";

    @Deprecated
    public static final int WEBSOCKET_KEY_BYTES = 16;
    private boolean closeSent;
    private final CookieHandler cookieHandler;
    private boolean failed;
    private final List<Pair<String, String>> headers;
    private DataInputStream input;
    private final WebSocketListener listener;
    private final Object lock;
    private final jr0 onSettled;
    private boolean opened;
    private OutputStream output;
    private final AtomicBoolean pongPending;
    private final List<String> protocols;
    private final SecureRandom random;
    private final AtomicBoolean settled;
    private Socket socket;
    private final String url;
    private final ExecutorService writer;
    private static final Companion Companion = new Companion(null);
    private static final Set<Integer> KNOWN_OPCODES = mc.E0(new Integer[]{0, 1, 2, 8, 9, 10});
    private static final z01 CLOSE_PRIVATE_RANGE = new z01(3000, 4999, 1);

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b,\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000bJ\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u000bJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010&R\u0014\u0010(\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010)\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010&R\u0014\u0010*\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010&R\u0014\u0010+\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010&R\u0014\u0010,\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010&R\u0014\u0010-\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010&R\u0014\u0010.\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010&R\u0014\u0010/\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010&R\u0014\u00100\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010&R\u0014\u00101\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010&R\u0014\u00102\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u0010&R\u0014\u00103\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010&R\u0014\u00104\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u0010&R\u0014\u00105\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u0010&R\u0014\u00106\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u0010&R\u0014\u00107\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u0010&R\u0014\u00108\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u0010&R\u0014\u00109\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u0010&R\u0014\u0010:\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010&R\u0014\u0010;\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u0010&R\u0014\u0010<\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010&R\u0014\u0010=\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u0010&R\u0014\u0010>\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010&R\u0014\u0010?\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010&R\u0014\u0010@\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u0010&R\u0014\u0010A\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u0010&R\u0014\u0010B\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010&R\u0014\u0010C\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u0010&R\u0014\u0010D\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010&R\u0014\u0010E\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010&R\u0014\u0010F\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010&R\u0014\u0010G\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u0010&R\u0014\u0010H\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010&R\u0014\u0010I\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\bI\u0010&¨\u0006J"}, d2 = {"Lcom/swmansion/worklets/networking/WorkletsWebSocket$Companion;", "", "<init>", "()V", "", "url", "Ljava/net/URI;", "parseUrl", "(Ljava/lang/String;)Ljava/net/URI;", "uri", "hostOf", "(Ljava/net/URI;)Ljava/lang/String;", "httpScheme", "", "portOf", "(Ljava/net/URI;)I", "requestTarget", "hostHeader", "cookieUri", "(Ljava/net/URI;)Ljava/net/URI;", "", "KNOWN_OPCODES", "Ljava/util/Set;", "getKNOWN_OPCODES", "()Ljava/util/Set;", "Lz01;", "CLOSE_PRIVATE_RANGE", "Lz01;", "getCLOSE_PRIVATE_RANGE", "()Lz01;", "Ljava/util/concurrent/ScheduledExecutorService;", "FORCED_CLOSE_TIMER", "Ljava/util/concurrent/ScheduledExecutorService;", "getFORCED_CLOSE_TIMER", "()Ljava/util/concurrent/ScheduledExecutorService;", "WEBSOCKET_GUID", "Ljava/lang/String;", "WEBSOCKET_KEY_BYTES", "I", "DEFAULT_PORT", "DEFAULT_TLS_PORT", "HTTP_OK", "HTTP_SWITCHING_PROTOCOLS", "STATUS_LINE_PARTS", "CONNECT_TIMEOUT_MS", "CLOSE_TIMEOUT_MS", "MAX_HANDSHAKE_BYTES", "MAX_MESSAGE_BYTES", "MAX_CONTROL_PAYLOAD", "MAX_16_BIT_LENGTH", "MASK_BYTES", "BYTE_MASK", "FIN_BIT", "RSV_BITS", "OPCODE_MASK", "MASK_BIT", "LENGTH_MASK", "LENGTH_16_BIT", "LENGTH_64_BIT", "CONTROL_OPCODE_BIT", "OPCODE_CONTINUATION", "OPCODE_TEXT", "OPCODE_BINARY", "OPCODE_CLOSE", "OPCODE_PING", "OPCODE_PONG", "CLOSE_NORMAL", "CLOSE_PROTOCOL_ERROR", "CLOSE_UNSUPPORTED_DATA", "CLOSE_NO_STATUS", "CLOSE_ABNORMAL", "CLOSE_INVALID_PAYLOAD", "CLOSE_MESSAGE_TOO_BIG", "CLOSE_BAD_GATEWAY", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final URI cookieUri(URI uri) {
            uri.getClass();
            String httpScheme = httpScheme(uri);
            String rawAuthority = uri.getRawAuthority();
            String rawPath = uri.getRawPath();
            if (rawPath.length() == 0) {
                rawPath = "/";
            }
            return new URI(httpScheme, rawAuthority, rawPath, uri.getRawQuery(), null);
        }

        public final z01 getCLOSE_PRIVATE_RANGE() {
            return WorkletsWebSocket.CLOSE_PRIVATE_RANGE;
        }

        public final ScheduledExecutorService getFORCED_CLOSE_TIMER() {
            return WorkletsWebSocket.FORCED_CLOSE_TIMER;
        }

        public final Set<Integer> getKNOWN_OPCODES() {
            return WorkletsWebSocket.KNOWN_OPCODES;
        }

        public final String hostHeader(URI uri) {
            String host;
            uri.getClass();
            String host2 = uri.getHost();
            host2.getClass();
            if (yx2.E0(host2, ':')) {
                String host3 = uri.getHost();
                host3.getClass();
                char[] cArr = {'[', ']'};
                int length = host3.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean c0 = mc.c0(cArr, host3.charAt(!z ? i : length));
                    if (z) {
                        if (!c0) {
                            break;
                        }
                        length--;
                    } else if (c0) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                host = jv1.g("[", host3.subSequence(i, length + 1).toString(), "]");
            } else {
                host = uri.getHost();
            }
            int i2 = a21.h(uri.getScheme(), "wss") ? WorkletsWebSocket.DEFAULT_TLS_PORT : 80;
            if (uri.getPort() == -1 || uri.getPort() == i2) {
                host.getClass();
                return host;
            }
            return host + ":" + uri.getPort();
        }

        public final String hostOf(URI uri) {
            uri.getClass();
            String host = uri.getHost();
            host.getClass();
            return yx2.U0(host, "[", "]");
        }

        public final String httpScheme(URI uri) {
            uri.getClass();
            return a21.h(uri.getScheme(), "wss") ? "https" : "http";
        }

        public final URI parseUrl(String url) {
            url.getClass();
            URI uri = new URI(url);
            if (!a21.h(uri.getScheme(), "ws") && !a21.h(uri.getScheme(), "wss")) {
                ya.t(st2.j("Unsupported URL scheme: ", uri.getScheme()));
                return null;
            }
            String host = uri.getHost();
            if (host != null && host.length() != 0) {
                return uri;
            }
            ya.t("The URL has no host.");
            return null;
        }

        public final int portOf(URI uri) {
            uri.getClass();
            if (uri.getPort() != -1) {
                return uri.getPort();
            }
            if (a21.h(uri.getScheme(), "wss")) {
                return WorkletsWebSocket.DEFAULT_TLS_PORT;
            }
            return 80;
        }

        public final String requestTarget(URI uri) {
            uri.getClass();
            String rawPath = uri.getRawPath();
            if (rawPath.length() == 0) {
                rawPath = "/";
            }
            return uri.getRawQuery() != null ? st2.k(rawPath, "?", uri.getRawQuery()) : rawPath;
        }
    }

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR#\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/swmansion/worklets/networking/WorkletsWebSocket$HttpResponse;", "", "statusLine", "", "statusCode", "", "headers", "", "", "<init>", "(Ljava/lang/String;ILjava/util/Map;)V", "getStatusLine", "()Ljava/lang/String;", "getStatusCode", "()I", "getHeaders", "()Ljava/util/Map;", "header", "name", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HttpResponse {
        private final Map<String, List<String>> headers;
        private final int statusCode;
        private final String statusLine;

        /* JADX WARN: Multi-variable type inference failed */
        public HttpResponse(String str, int i, Map<String, ? extends List<String>> map) {
            str.getClass();
            map.getClass();
            this.statusLine = str;
            this.statusCode = i;
            this.headers = map;
        }

        public final Map<String, List<String>> getHeaders() {
            return this.headers;
        }

        public final int getStatusCode() {
            return this.statusCode;
        }

        public final String getStatusLine() {
            return this.statusLine;
        }

        public final String header(String name) {
            Object obj;
            List list;
            name.getClass();
            Iterator<T> it = this.headers.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (gy2.x0((String) ((Map.Entry) obj).getKey(), name)) {
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) obj;
            if (entry == null || (list = (List) entry.getValue()) == null) {
                return null;
            }
            return us.o0(list, ", ", null, null, null, 62);
        }
    }

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new a6(2));
        newSingleThreadScheduledExecutor.getClass();
        FORCED_CLOSE_TIMER = newSingleThreadScheduledExecutor;
    }

    public WorkletsWebSocket(String str, List<String> list, List<Pair<String, String>> list2, CookieHandler cookieHandler, WebSocketListener webSocketListener, jr0 jr0Var) {
        str.getClass();
        list.getClass();
        list2.getClass();
        webSocketListener.getClass();
        jr0Var.getClass();
        this.url = str;
        this.protocols = list;
        this.headers = list2;
        this.cookieHandler = cookieHandler;
        this.listener = webSocketListener;
        this.onSettled = jr0Var;
        this.lock = new Object();
        this.settled = new AtomicBoolean(false);
        this.random = new SecureRandom();
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new a6(1));
        newSingleThreadExecutor.getClass();
        this.writer = newSingleThreadExecutor;
        this.pongPending = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread FORCED_CLOSE_TIMER$lambda$25(Runnable runnable) {
        Thread thread = new Thread(runnable, "WorkletsWebSocketCloseTimer");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void abort(String message) {
        synchronized (this.lock) {
            if (this.settled.get()) {
                return;
            }
            boolean z = this.failed;
            this.failed = true;
            this.closeSent = true;
            if (!z) {
                this.listener.onError(message);
            }
            settle(CLOSE_ABNORMAL, "", false);
        }
    }

    private final void checkCleartextPermitted(URI uri) {
        if (a21.h(uri.getScheme(), "ws")) {
            NetworkSecurityPolicy networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
            Companion companion = Companion;
            if (networkSecurityPolicy.isCleartextTrafficPermitted(companion.hostOf(uri))) {
                return;
            }
            ya.t(jv1.g("Cleartext WebSocket traffic to ", companion.hostOf(uri), " is not permitted by the network security policy."));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit close$lambda$3(WorkletsWebSocket workletsWebSocket, byte[] bArr) {
        workletsWebSocket.writeFrame(8, bArr);
        return Unit.INSTANCE;
    }

    private final byte[] closePayload(int code, byte[] reason) {
        byte[] bArr = new byte[reason.length + 2];
        bArr[0] = (byte) (code >>> 8);
        bArr[1] = (byte) code;
        mc.h0(reason, bArr, 0, 0, 12);
        return bArr;
    }

    private final void closeQuietly(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
    }

    private final void enqueue(jr0 action) {
        try {
            this.writer.execute(new z7(action, 18, this));
        } catch (RejectedExecutionException unused) {
            if (this.settled.get()) {
                return;
            }
            w82.r("Check failed.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enqueue$lambda$22(jr0 jr0Var, WorkletsWebSocket workletsWebSocket) {
        try {
            jr0Var.invoke();
        } catch (IOException e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            workletsWebSocket.abort(message);
        }
    }

    private final void enqueueData(final int opcode, final byte[] payload) {
        synchronized (this.lock) {
            if (this.closeSent) {
                return;
            }
            enqueue(new jr0() { // from class: ri3
                @Override // defpackage.jr0
                public final Object invoke() {
                    Unit enqueueData$lambda$21;
                    enqueueData$lambda$21 = WorkletsWebSocket.enqueueData$lambda$21(WorkletsWebSocket.this, opcode, payload);
                    return enqueueData$lambda$21;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit enqueueData$lambda$21(WorkletsWebSocket workletsWebSocket, int i, byte[] bArr) {
        workletsWebSocket.writeFrame(i, bArr);
        workletsWebSocket.listener.onFlushed(bArr.length);
        return Unit.INSTANCE;
    }

    private final void fail(String message, int code) {
        synchronized (this.lock) {
            try {
                if (!this.failed && !this.settled.get()) {
                    int i = 1;
                    this.failed = true;
                    boolean z = !this.closeSent && this.opened;
                    this.closeSent = true;
                    this.listener.onError(message);
                    if (!z) {
                        settle(CLOSE_ABNORMAL, "", false);
                    } else {
                        enqueue(new ld3(code, i, this));
                        scheduleForcedClose();
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fail$lambda$15(WorkletsWebSocket workletsWebSocket, int i) {
        workletsWebSocket.writeFrame(8, workletsWebSocket.closePayload(i, new byte[0]));
        workletsWebSocket.settle(CLOSE_ABNORMAL, "", false);
        return Unit.INSTANCE;
    }

    private final void handleClose(final byte[] payload) {
        boolean z;
        if (payload.length == 1) {
            protocolError("The peer sent a Close frame with a one byte payload.");
            return;
        }
        final of2 of2Var = new of2();
        of2Var.h = CLOSE_NO_STATUS;
        final qf2 qf2Var = new qf2();
        qf2Var.h = "";
        if (payload.length >= 2) {
            int i = ((payload[0] & 255) << 8) | (payload[1] & 255);
            of2Var.h = i;
            if (!isValidReceivedCloseCode(i)) {
                protocolError(st2.g("The peer sent an invalid close code: ", of2Var.h, "."));
                return;
            }
            Utf8Validator utf8Validator = new Utf8Validator();
            if (!utf8Validator.feed(payload, 2, payload.length - 2) || !utf8Validator.isComplete()) {
                fail("The peer sent a close reason that is not valid UTF-8.", CLOSE_INVALID_PAYLOAD);
                return;
            }
            qf2Var.h = new String(payload, 2, payload.length - 2, zo.a);
        }
        synchronized (this.lock) {
            z = this.closeSent;
            this.closeSent = true;
        }
        if (z) {
            settle(of2Var.h, (String) qf2Var.h, true);
        } else {
            enqueue(new jr0() { // from class: ui3
                @Override // defpackage.jr0
                public final Object invoke() {
                    Unit handleClose$lambda$13;
                    handleClose$lambda$13 = WorkletsWebSocket.handleClose$lambda$13(WorkletsWebSocket.this, payload, of2Var, qf2Var);
                    return handleClose$lambda$13;
                }
            });
            scheduleForcedClose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleClose$lambda$13(WorkletsWebSocket workletsWebSocket, byte[] bArr, of2 of2Var, qf2 qf2Var) {
        workletsWebSocket.writeFrame(8, bArr);
        workletsWebSocket.settle(of2Var.h, (String) qf2Var.h, true);
        return Unit.INSTANCE;
    }

    private final String handshake(URI uri) {
        Map<String, List<String>> map;
        OutputStream outputStream = this.output;
        if (outputStream == null) {
            w82.r("Required value was null.");
            return null;
        }
        byte[] bArr = new byte[16];
        this.random.nextBytes(bArr);
        String encodeToString = Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("GET ");
        Companion companion = Companion;
        sb.append(companion.requestTarget(uri));
        sb.append(" HTTP/1.1\r\nHost: ");
        sb.append(companion.hostHeader(uri));
        sb.append("\r\nUpgrade: websocket\r\nConnection: Upgrade\r\nSec-WebSocket-Key: ");
        sb.append(encodeToString);
        sb.append("\r\nSec-WebSocket-Version: 13\r\n");
        if (!this.protocols.isEmpty()) {
            sb.append("Sec-WebSocket-Protocol: ");
            sb.append(us.o0(this.protocols, ", ", null, null, null, 62));
            sb.append("\r\n");
        }
        URI cookieUri = companion.cookieUri(uri);
        CookieHandler cookieHandler = this.cookieHandler;
        if (cookieHandler != null && (map = cookieHandler.get(cookieUri, ad0.h)) != null) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (key != null) {
                    value.getClass();
                    if (!value.isEmpty()) {
                        sb.append(key);
                        sb.append(": ");
                        sb.append(us.o0(value, "; ", null, null, null, 62));
                        sb.append("\r\n");
                    }
                }
            }
        }
        for (Pair<String, String> pair : this.headers) {
            String str = (String) pair.h;
            String str2 = (String) pair.i;
            sb.append(str);
            sb.append(": ");
            sb.append(str2);
            sb.append("\r\n");
        }
        sb.append("\r\n");
        byte[] bytes = sb.toString().getBytes(zo.a);
        bytes.getClass();
        outputStream.write(bytes);
        outputStream.flush();
        DataInputStream dataInputStream = this.input;
        if (dataInputStream == null) {
            w82.r("Required value was null.");
            return null;
        }
        HttpResponse readHttpResponse = readHttpResponse(dataInputStream);
        if (readHttpResponse.getStatusCode() != 101) {
            ya.t(jv1.g("Expected HTTP 101 response but was '", readHttpResponse.getStatusLine(), "'"));
            return null;
        }
        String header = readHttpResponse.header("Upgrade");
        if (!gy2.x0(header, "websocket")) {
            ya.t(jv1.g("Expected 'Upgrade' header value 'websocket' but was '", header, "'"));
            return null;
        }
        String header2 = readHttpResponse.header("Connection");
        if (header2 == null) {
            header2 = "";
        }
        List Y0 = yx2.Y0(header2, new char[]{','}, 6);
        if (!Y0.isEmpty()) {
            Iterator it = Y0.iterator();
            while (it.hasNext()) {
                if (gy2.x0(yx2.f1((String) it.next()).toString(), "upgrade")) {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                    byte[] bytes2 = (encodeToString + WEBSOCKET_GUID).getBytes(zo.b);
                    bytes2.getClass();
                    String encodeToString2 = Base64.encodeToString(messageDigest.digest(bytes2), 2);
                    String header3 = readHttpResponse.header("Sec-WebSocket-Accept");
                    if (!a21.h(header3, encodeToString2)) {
                        ya.t(st2.l("Expected 'Sec-WebSocket-Accept' header value '", encodeToString2, "' but was '", header3, "'"));
                        return null;
                    }
                    if (readHttpResponse.header("Sec-WebSocket-Extensions") != null) {
                        ya.t("The server negotiated an extension that was not requested.");
                        return null;
                    }
                    String header4 = readHttpResponse.header("Sec-WebSocket-Protocol");
                    String str3 = header4 != null ? header4 : "";
                    if (str3.length() > 0) {
                        List<String> list = this.protocols;
                        if (list == null || !list.isEmpty()) {
                            Iterator<T> it2 = list.iterator();
                            while (it2.hasNext()) {
                                if (a21.h((String) it2.next(), str3)) {
                                }
                            }
                        }
                        ya.t(jv1.g("The server selected a subprotocol that was not requested: '", str3, "'"));
                        return null;
                    }
                    CookieHandler cookieHandler2 = this.cookieHandler;
                    if (cookieHandler2 != null) {
                        cookieHandler2.put(cookieUri, readHttpResponse.getHeaders());
                    }
                    return str3;
                }
            }
        }
        ya.t(jv1.g("Expected 'Connection' header value 'Upgrade' but was '", header2, "'"));
        return null;
    }

    private final boolean isValidReceivedCloseCode(int code) {
        if (1000 <= code && code < 1004) {
            return true;
        }
        if (1007 <= code && code < 1015) {
            return true;
        }
        z01 z01Var = CLOSE_PRIVATE_RANGE;
        return code <= z01Var.i && z01Var.h <= code;
    }

    private final Socket openSocket(URI uri) {
        Companion companion = Companion;
        String hostOf = companion.hostOf(uri);
        int portOf = companion.portOf(uri);
        Proxy selectProxy = selectProxy(uri, portOf);
        Socket register = register(selectProxy.type() == Proxy.Type.SOCKS ? new Socket(selectProxy) : new Socket());
        register.setSoTimeout(CONNECT_TIMEOUT_MS);
        Proxy.Type type = selectProxy.type();
        if ((type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) == 1) {
            register.connect(selectProxy.address(), CONNECT_TIMEOUT_MS);
            tunnelThroughProxy(register, hostOf, portOf);
        } else {
            register.connect(new InetSocketAddress(hostOf, portOf), CONNECT_TIMEOUT_MS);
        }
        register.setTcpNoDelay(true);
        if (!a21.h(uri.getScheme(), "wss")) {
            return register;
        }
        SocketFactory socketFactory = SSLSocketFactory.getDefault();
        socketFactory.getClass();
        Socket createSocket = ((SSLSocketFactory) socketFactory).createSocket(register, hostOf, portOf, true);
        createSocket.getClass();
        SSLSocket sSLSocket = (SSLSocket) register((SSLSocket) createSocket);
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        sSLParameters.setEndpointIdentificationAlgorithm("HTTPS");
        sSLSocket.setSSLParameters(sSLParameters);
        sSLSocket.setSoTimeout(CONNECT_TIMEOUT_MS);
        sSLSocket.startHandshake();
        if (HttpsURLConnection.getDefaultHostnameVerifier().verify(hostOf, sSLSocket.getSession())) {
            return sSLSocket;
        }
        ya.t(jv1.g("The TLS certificate does not match the host ", hostOf, "."));
        return null;
    }

    private final void protocolError(String message) {
        fail(message, CLOSE_PROTOCOL_ERROR);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        protocolError("The peer sent an invalid control frame.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d0, code lost:
    
        if (r4 != 1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d6, code lost:
    
        if (r2.isComplete() != false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00dc, code lost:
    
        r4 = r15.listener;
        r5 = r1.toByteArray();
        r5.getClass();
        r4.onTextMessage(new java.lang.String(r5, defpackage.zo.a));
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d8, code lost:
    
        fail("The peer sent a text frame that is not valid UTF-8.", com.swmansion.worklets.networking.WorkletsWebSocket.CLOSE_INVALID_PAYLOAD);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00db, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f0, code lost:
    
        r4 = r15.listener;
        r5 = r1.toByteArray();
        r5.getClass();
        r4.onBinaryMessage(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void readFrames() {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.worklets.networking.WorkletsWebSocket.readFrames():void");
    }

    private final HttpResponse readHttpResponse(DataInputStream stream) {
        String readLine = readLine(stream);
        List Y0 = yx2.Y0(readLine, new char[]{' '}, 2);
        if (Y0.size() < 2 || !gy2.D0((String) Y0.get(0), "HTTP/1.", false)) {
            ya.t(jv1.g("Unexpected status line '", readLine, "'"));
            return null;
        }
        Integer u0 = fy2.u0((String) Y0.get(1));
        if (u0 == null) {
            ya.t(jv1.g("Unexpected status line '", readLine, "'"));
            return null;
        }
        int intValue = u0.intValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = readLine.length();
        while (true) {
            String readLine2 = readLine(stream);
            if (readLine2.length() == 0) {
                return new HttpResponse(readLine, intValue, linkedHashMap);
            }
            length += readLine2.length();
            if (length > 65536) {
                ya.t("The handshake response is too large.");
                return null;
            }
            int J0 = yx2.J0(readLine2, ':', 0, 6);
            if (J0 <= 0) {
                ya.t(jv1.g("Unexpected header line '", readLine2, "'"));
                return null;
            }
            String obj = yx2.f1(readLine2.substring(0, J0)).toString();
            String obj2 = yx2.f1(readLine2.substring(J0 + 1)).toString();
            Object obj3 = linkedHashMap.get(obj);
            if (obj3 == null) {
                obj3 = new ArrayList();
                linkedHashMap.put(obj, obj3);
            }
            ((List) obj3).add(obj2);
        }
    }

    private final String readLine(InputStream stream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        do {
            int read = stream.read();
            if (read == -1) {
                throw new EOFException("The connection closed during the handshake.");
            }
            if (read == 10) {
                String byteArrayOutputStream2 = byteArrayOutputStream.toString(zo.c.name());
                byteArrayOutputStream2.getClass();
                return yx2.g1(byteArrayOutputStream2, '\r');
            }
            byteArrayOutputStream.write(read);
        } while (byteArrayOutputStream.size() <= 65536);
        ya.t("The handshake response is too large.");
        return null;
    }

    private final Long readPayloadLength(int indicator, DataInputStream stream) {
        long readLong = indicator != 126 ? indicator != 127 ? indicator : stream.readLong() : stream.readUnsignedShort();
        if (readLong < 0) {
            protocolError("The peer sent a frame with a negative length.");
            return null;
        }
        if ((indicator == 126 && readLong < 126) || (indicator == 127 && readLong <= 65535)) {
            protocolError("The peer did not use the minimal payload length encoding.");
            return null;
        }
        if (readLong <= CxxInspectorPackagerConnection.MAX_QUEUE_SIZE) {
            return Long.valueOf(readLong);
        }
        fail("The peer sent a frame larger than 16777216 bytes.", CLOSE_MESSAGE_TOO_BIG);
        return null;
    }

    private final <T extends Socket> T register(T candidate) {
        boolean z;
        synchronized (this.lock) {
            if (!this.settled.get() && !this.closeSent) {
                this.socket = candidate;
                z = false;
            }
            z = true;
        }
        if (!z) {
            return candidate;
        }
        closeQuietly(candidate);
        ya.t("The socket was closed before the connection was established.");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void run() {
        try {
            URI parseUrl = Companion.parseUrl(this.url);
            checkCleartextPermitted(parseUrl);
            Socket openSocket = openSocket(parseUrl);
            synchronized (this.lock) {
                this.input = new DataInputStream(new BufferedInputStream(openSocket.getInputStream()));
                this.output = openSocket.getOutputStream();
            }
            String handshake = handshake(parseUrl);
            openSocket.setSoTimeout(0);
            synchronized (this.lock) {
                if (!this.settled.get() && !this.closeSent) {
                    this.opened = true;
                    this.listener.onOpen(handshake, "");
                    try {
                        readFrames();
                    } catch (IOException e) {
                        String message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        abort(message);
                    }
                }
            }
        } catch (Exception e2) {
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = e2.getClass().getSimpleName();
            }
            abort(message2);
        }
    }

    private final void scheduleForcedClose() {
        FORCED_CLOSE_TIMER.schedule(new si3(this, 0), 60000L, TimeUnit.MILLISECONDS);
    }

    private final Proxy selectProxy(URI uri, int port) {
        Object obj;
        ProxySelector proxySelector = ProxySelector.getDefault();
        if (proxySelector == null) {
            Proxy proxy = Proxy.NO_PROXY;
            proxy.getClass();
            return proxy;
        }
        Companion companion = Companion;
        List<Proxy> select = proxySelector.select(new URI(companion.httpScheme(uri), null, companion.hostOf(uri), port, null, null, null));
        select.getClass();
        Iterator<T> it = select.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Proxy) obj).type() != Proxy.Type.DIRECT) {
                break;
            }
        }
        Proxy proxy2 = (Proxy) obj;
        if (proxy2 != null) {
            return proxy2;
        }
        Proxy proxy3 = Proxy.NO_PROXY;
        proxy3.getClass();
        return proxy3;
    }

    private final void sendPong(byte[] payload) {
        if (this.pongPending.compareAndSet(false, true)) {
            enqueue(new ti3(this, 1, payload));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendPong$lambda$18(WorkletsWebSocket workletsWebSocket, byte[] bArr) {
        workletsWebSocket.pongPending.set(false);
        workletsWebSocket.writeFrame(10, bArr);
        return Unit.INSTANCE;
    }

    private final void settle(int code, String reason, boolean wasClean) {
        if (this.settled.compareAndSet(false, true)) {
            synchronized (this.lock) {
                closeQuietly(this.socket);
                this.socket = null;
            }
            this.writer.shutdown();
            this.onSettled.invoke();
            this.listener.onClose(code, reason, wasClean);
        }
    }

    private final void tunnelThroughProxy(Socket plain, String host, int port) {
        StringBuilder sb;
        String str;
        if (yx2.E0(host, ':')) {
            sb = new StringBuilder("[");
            sb.append(host);
            str = "]:";
        } else {
            sb = new StringBuilder();
            sb.append(host);
            str = ":";
        }
        sb.append(str);
        sb.append(port);
        String sb2 = sb.toString();
        String l = st2.l("CONNECT ", sb2, " HTTP/1.1\r\nHost: ", sb2, "\r\n\r\n");
        OutputStream outputStream = plain.getOutputStream();
        byte[] bytes = l.getBytes(zo.c);
        bytes.getClass();
        outputStream.write(bytes);
        plain.getOutputStream().flush();
        HttpResponse readHttpResponse = readHttpResponse(new DataInputStream(plain.getInputStream()));
        if (readHttpResponse.getStatusCode() == 200) {
            return;
        }
        ya.t(st2.j("The proxy refused the tunnel: ", readHttpResponse.getStatusLine()));
    }

    private final void writeFrame(int opcode, byte[] payload) {
        OutputStream outputStream;
        synchronized (this.lock) {
            outputStream = this.output;
        }
        if (outputStream == null) {
            ya.t("The socket is closed.");
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(opcode | 128);
        if (payload.length <= 125) {
            byteArrayOutputStream.write(payload.length | 128);
        } else if (payload.length <= 65535) {
            byteArrayOutputStream.write(254);
            byteArrayOutputStream.write(payload.length >>> 8);
            byteArrayOutputStream.write(payload.length);
        } else {
            byteArrayOutputStream.write(255);
            int i = 56;
            int y = wu1.y(56, 0, -8);
            if (y <= 56) {
                while (true) {
                    byteArrayOutputStream.write((int) (payload.length >>> i));
                    if (i == y) {
                        break;
                    } else {
                        i -= 8;
                    }
                }
            }
        }
        byte[] bArr = new byte[4];
        this.random.nextBytes(bArr);
        byteArrayOutputStream.write(bArr);
        byte[] bArr2 = new byte[payload.length];
        int length = payload.length;
        for (int i2 = 0; i2 < length; i2++) {
            bArr2[i2] = (byte) (payload[i2] ^ bArr[i2 % 4]);
        }
        outputStream.write(byteArrayOutputStream.toByteArray());
        outputStream.write(bArr2);
        outputStream.flush();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread writer$lambda$0(Runnable runnable) {
        return new Thread(runnable, "WorkletsWebSocketWriter");
    }

    public final void cancel() {
        abort("The socket was cancelled.");
    }

    public final void close(int code, String reason) {
        byte[] closePayload;
        reason.getClass();
        synchronized (this.lock) {
            if (this.closeSent) {
                return;
            }
            this.closeSent = true;
            boolean z = this.opened;
            if (!z) {
                abort("The socket was closed before the connection was established.");
                return;
            }
            int i = 0;
            if (code == 1005) {
                closePayload = new byte[0];
            } else {
                byte[] bytes = reason.getBytes(zo.a);
                bytes.getClass();
                closePayload = closePayload(code, bytes);
            }
            enqueue(new ti3(this, i, closePayload));
            scheduleForcedClose();
        }
    }

    public final void connect() {
        new Thread(new si3(this, 1), "WorkletsWebSocketReader").start();
    }

    public final void sendBinary(byte[] message) {
        message.getClass();
        enqueueData(2, message);
    }

    public final void sendText(byte[] message) {
        message.getClass();
        enqueueData(1, message);
    }
}
