package defpackage;

import android.graphics.drawable.Drawable;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class j02 implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ j02(Object obj, Object obj2, Object obj3, int i) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        Object obj2 = this.k;
        Object obj3 = this.j;
        Object obj4 = this.i;
        switch (i) {
            case 0:
                k02 k02Var = (k02) obj3;
                Function1 function1 = (Function1) obj2;
                Drawable drawable = (Drawable) obj;
                if (a21.h((String) obj4, k02Var.b) && k02Var.a == null) {
                    function1.invoke(new yx0(drawable));
                }
                break;
            case 1:
                ReactInstance reactInstance = (ReactInstance) obj;
                AtomicInteger atomicInteger = ReactHostImpl.x;
                reactInstance.getClass();
                reactInstance.callFunctionOnModule((String) obj4, (String) obj3, (NativeArray) obj2);
                break;
            default:
                n03 n03Var = (n03) obj4;
                i03 i03Var = (i03) obj;
                i03Var.getClass();
                n03Var.getClass();
                j03 eventEmitter$react_native_screens_release = i03Var.getEventEmitter$react_native_screens_release();
                eventEmitter$react_native_screens_release.getClass();
                ((EventDispatcher) eventEmitter$react_native_screens_release.c).a(new l03(a21.C((ReactContext) eventEmitter$react_native_screens_release.b), eventEmitter$react_native_screens_release.a, n03Var, (q03) obj3, (p03) obj2));
                break;
        }
        return Unit.INSTANCE;
    }
}
