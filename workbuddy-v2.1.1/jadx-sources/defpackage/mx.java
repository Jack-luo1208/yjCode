package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeResponse;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.webview.DomWebView;
import expo.modules.webview.DomWebViewSource;
import expo.modules.webview.ScrollToParam;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mx implements jr0 {
    public final /* synthetic */ int h;
    public static final mx i = new mx(0);
    public static final mx j = new mx(1);
    public static final mx k = new mx(2);
    public static final mx l = new mx(3);
    public static final mx m = new mx(4);
    public static final mx n = new mx(5);
    public static final mx o = new mx(6);
    public static final mx p = new mx(7);
    public static final mx q = new mx(8);
    public static final mx r = new mx(9);
    public static final mx s = new mx(10);
    public static final mx t = new mx(11);
    public static final mx u = new mx(12);
    public static final mx v = new mx(13);
    public static final mx w = new mx(14);
    public static final mx x = new mx(15);
    public static final mx y = new mx(16);
    public static final mx z = new mx(17);
    public static final mx A = new mx(18);
    public static final mx B = new mx(19);
    public static final mx C = new mx(20);
    public static final mx D = new mx(21);
    public static final mx E = new mx(22);
    public static final mx F = new mx(23);
    public static final mx G = new mx(24);
    public static final mx H = new mx(25);
    public static final mx I = new mx(26);
    public static final mx J = new mx(27);
    public static final mx K = new mx(28);
    public static final mx L = new mx(29);

    public /* synthetic */ mx(int i2) {
        this.h = i2;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i2 = this.h;
        Class cls = Boolean.TYPE;
        switch (i2) {
            case 0:
                return ah2.d(String.class);
            case 1:
                return ah2.b(String.class);
            case 2:
                return ah2.d(JavaScriptObject.class);
            case 3:
                g10 g10Var = new g10(new sh1("DefaultBuiltIns"));
                g10Var.c();
                return g10Var;
            case 4:
                Set set = k50.b;
                return zc0.h;
            case BinaryTag.DOUBLE /* 5 */:
                return ah2.d(Integer.TYPE);
            case BinaryTag.LIST /* 6 */:
                return ah2.d(String.class);
            case BinaryTag.MAP /* 7 */:
                return ah2.d(DomWebView.class);
            case 8:
                return ah2.d(DomWebView.class);
            case 9:
                return ah2.d(ScrollToParam.class);
            case 10:
                return ah2.d(DomWebView.class);
            case 11:
                return ah2.d(String.class);
            case 12:
                return ah2.d(DomWebView.class);
            case 13:
                return ah2.d(cls);
            case 14:
                return ah2.d(DomWebViewSource.class);
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                return ah2.d(String.class);
            case 16:
                return ah2.d(String.class);
            case 17:
                return ah2.d(String.class);
            case 18:
                return ah2.d(cls);
            case 19:
                return ah2.d(cls);
            case 20:
                return ah2.d(cls);
            case 21:
                return ah2.d(cls);
            case 22:
                return ah2.d(cls);
            case 23:
                zd0 zd0Var = zd0.h;
                return (g10) g10.f.getValue();
            case 24:
                return ah2.d(byte[].class);
            case 25:
                return ah2.d(NativeResponse.class);
            case 26:
                return ah2.d(NativeRequest.class);
            case 27:
                return ah2.d(NativeResponse.class);
            case 28:
                return ah2.d(NativeResponse.class);
            default:
                return ah2.d(String.class);
        }
    }
}
