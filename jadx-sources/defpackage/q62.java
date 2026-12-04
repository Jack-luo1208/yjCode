package defpackage;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q62 {
    public static final Map b = tj1.n0(new Pair(23, "select"), new Pair(66, "select"), new Pair(62, "select"), new Pair(Integer.valueOf(WorkletsWebSocket.LENGTH_16_BIT), "play"), new Pair(127, "pause"), new Pair(85, "playPause"), new Pair(89, "rewind"), new Pair(90, "fastForward"), new Pair(86, "stop"), new Pair(87, "next"), new Pair(88, "previous"), new Pair(19, "up"), new Pair(22, "right"), new Pair(20, "down"), new Pair(21, "left"), new Pair(165, "info"), new Pair(82, "menu"), new Pair(166, "channelUp"), new Pair(167, "channelDown"));
    public int a;

    public static void a(ReactContext reactContext, String str, int i, int i2) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("eventType", str);
        writableNativeMap.putInt("eventKeyAction", i2);
        if (i != -1) {
            writableNativeMap.putInt("tag", i);
        }
        reactContext.emitDeviceEvent("onHWKeyEvent", writableNativeMap);
    }
}
