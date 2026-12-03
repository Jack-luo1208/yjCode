package defpackage;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeResponse;
import expo.modules.webview.DomWebView;
import expo.modules.webview.DomWebViewSource;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class k implements Function2 {
    public static final k i = new k(0);
    public static final k j = new k(1);
    public static final k k = new k(2);
    public static final k l = new k(3);
    public static final k m = new k(4);
    public static final k n = new k(5);
    public static final k o = new k(6);
    public static final k p = new k(7);
    public static final k q = new k(8);
    public static final k r = new k(9);
    public static final k s = new k(10);
    public static final k t = new k(11);
    public static final k u = new k(12);
    public static final k v = new k(13);
    public static final k w = new k(14);
    public static final k x = new k(15);
    public final /* synthetic */ int h;

    public /* synthetic */ k(int i2) {
        this.h = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v33, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v34, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v36, types: [zc0] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        pi piVar;
        ?? arrayList;
        int i2 = this.h;
        aj2 aj2Var = aj2.BODY_COMPLETED;
        switch (i2) {
            case 0:
                x6 x6Var = (x6) obj;
                ul1 ul1Var = (ul1) obj2;
                x6Var.getClass();
                ul1Var.getClass();
                return x6Var.c.get(ul1Var);
            case 1:
                x6 x6Var2 = (x6) obj;
                ul1 ul1Var2 = (ul1) obj2;
                x6Var2.getClass();
                ul1Var2.getClass();
                return x6Var2.b.get(ul1Var2);
            case 2:
                return Boolean.FALSE;
            case 3:
                DomWebView domWebView = (DomWebView) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                domWebView.getClass();
                domWebView.setNestedScrollEnabled(booleanValue);
                return Unit.INSTANCE;
            case 4:
                DomWebView domWebView2 = (DomWebView) obj;
                DomWebViewSource domWebViewSource = (DomWebViewSource) obj2;
                domWebView2.getClass();
                domWebViewSource.getClass();
                domWebView2.setSource(domWebViewSource);
                return Unit.INSTANCE;
            case BinaryTag.DOUBLE /* 5 */:
                DomWebView domWebView3 = (DomWebView) obj;
                String str = (String) obj2;
                domWebView3.getClass();
                str.getClass();
                domWebView3.setInjectedJS(str);
                return Unit.INSTANCE;
            case BinaryTag.LIST /* 6 */:
                DomWebView domWebView4 = (DomWebView) obj;
                String str2 = (String) obj2;
                domWebView4.getClass();
                str2.getClass();
                domWebView4.setInjectedJSBeforeContentLoaded(str2);
                return Unit.INSTANCE;
            case BinaryTag.MAP /* 7 */:
                DomWebView domWebView5 = (DomWebView) obj;
                String str3 = (String) obj2;
                domWebView5.getClass();
                str3.getClass();
                domWebView5.setInjectedJavaScriptObject(str3);
                return Unit.INSTANCE;
            case 8:
                DomWebView domWebView6 = (DomWebView) obj;
                boolean booleanValue2 = ((Boolean) obj2).booleanValue();
                domWebView6.getClass();
                domWebView6.setWebviewDebuggingEnabled(booleanValue2);
                return Unit.INSTANCE;
            case 9:
                DomWebView domWebView7 = (DomWebView) obj;
                boolean booleanValue3 = ((Boolean) obj2).booleanValue();
                domWebView7.getClass();
                domWebView7.setUseExpoModulesBridge(booleanValue3);
                return Unit.INSTANCE;
            case 10:
                DomWebView domWebView8 = (DomWebView) obj;
                boolean booleanValue4 = ((Boolean) obj2).booleanValue();
                domWebView8.getClass();
                domWebView8.setMediaPlaybackRequiresUserAction(booleanValue4);
                return Unit.INSTANCE;
            case 11:
                DomWebView domWebView9 = (DomWebView) obj;
                boolean booleanValue5 = ((Boolean) obj2).booleanValue();
                domWebView9.getClass();
                domWebView9.getWebView().post(new a90(domWebView9, booleanValue5, 0));
                return Unit.INSTANCE;
            case 12:
                DomWebView domWebView10 = (DomWebView) obj;
                boolean booleanValue6 = ((Boolean) obj2).booleanValue();
                domWebView10.getClass();
                domWebView10.getWebView().post(new a90(domWebView10, booleanValue6, 1));
                return Unit.INSTANCE;
            case 13:
                IOException iOException = (IOException) obj2;
                ((File) obj).getClass();
                iOException.getClass();
                throw iOException;
            case 14:
                nl1 nl1Var = (nl1) obj;
                g22 g22Var = (g22) obj2;
                HashSet hashSet = w71.k;
                nl1Var.getClass();
                g22Var.getClass();
                return nl1Var.f(g22Var, true);
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                nl1 nl1Var2 = (nl1) obj;
                g22 g22Var2 = (g22) obj2;
                int i3 = d91.k;
                nl1Var2.getClass();
                g22Var2.getClass();
                return nl1Var2.f(g22Var2, true);
            case 16:
                View view = (View) obj;
                view.getClass();
                f00.a0(view, (Integer) obj2);
                return Unit.INSTANCE;
            case 17:
                View view2 = (View) obj;
                String str4 = (String) obj2;
                view2.getClass();
                if (str4 != null) {
                    pi.h.getClass();
                    piVar = ks1.k(str4);
                } else {
                    piVar = null;
                }
                f00.d0(view2, piVar);
                return Unit.INSTANCE;
            case 18:
                View view3 = (View) obj;
                ReadableArray readableArray = (ReadableArray) obj2;
                view3.getClass();
                if (readableArray == null) {
                    arrayList = zc0.h;
                } else {
                    arrayList = new ArrayList();
                    int size = readableArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        ReadableMap map = readableArray.getMap(i4);
                        Context context = view3.getContext();
                        context.getClass();
                        sj K = bq1.K(context, map);
                        if (K != null) {
                            arrayList.add(K);
                        }
                    }
                }
                f00.f0(view3, arrayList);
                return Unit.INSTANCE;
            case 19:
                Object obj3 = (h02) obj2;
                ((Object[]) obj).getClass();
                obj3.getClass();
                ((NativeResponse) obj3).J();
                return Unit.INSTANCE;
            case 20:
                Object[] objArr = (Object[]) obj;
                h02 h02Var = (h02) obj2;
                objArr.getClass();
                h02Var.getClass();
                NativeResponse nativeResponse = (NativeResponse) objArr[0];
                nativeResponse.K(zk2.w(aj2Var), new rf0(nativeResponse, h02Var, 0));
                return Unit.INSTANCE;
            case 21:
                Object[] objArr2 = (Object[]) obj;
                h02 h02Var2 = (h02) obj2;
                objArr2.getClass();
                h02Var2.getClass();
                NativeResponse nativeResponse2 = (NativeResponse) objArr2[0];
                nativeResponse2.K(zk2.w(aj2Var), new rf0(nativeResponse2, h02Var2, 1));
                return Unit.INSTANCE;
            default:
                Object obj4 = (h02) obj2;
                ((Object[]) obj).getClass();
                obj4.getClass();
                ((NativeRequest) obj4).r();
                return Unit.INSTANCE;
        }
    }
}
