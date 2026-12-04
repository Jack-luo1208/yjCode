package defpackage;

import ai.workbuddy.mobile.R;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.inspector.FrameTimingSequence;
import com.facebook.react.fabric.mounting.MountItemDispatcher;
import com.facebook.react.fabric.mounting.mountitems.DispatchCommandMountItem;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactHostInspectorTarget;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.NativeProxy;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.converters.EnumConverter;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class q implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ q(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    public /* synthetic */ q(fp1 fp1Var, ep1 ep1Var) {
        this.h = 7;
        this.i = fp1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CharSequence entryOf$lambda$6;
        Unit dispatchMountItems$lambda$1;
        Unit userDrivenScrollEnded$lambda$2$lambda$1;
        Unit registerEventHandler$lambda$23;
        int i = this.h;
        zx0 zx0Var = zx0.a;
        int i2 = 1;
        Object obj2 = this.i;
        switch (i) {
            case 0:
                return obj == ((h0) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                ((Function2) ((k81) obj2)).invoke(objArr[0], objArr[1]);
                return Unit.INSTANCE;
            case 2:
                entryOf$lambda$6 = EnumConverter.entryOf$lambda$6((EnumConverter) obj2, obj);
                return entryOf$lambda$6;
            case 3:
                File file = (File) obj;
                return new Pair(file, new File(file, (String) obj2).getCanonicalFile());
            case 4:
                int intValue = ((Integer) obj).intValue();
                li liVar = ((xn0) obj2).i;
                v91 v91Var = xn0.j[0];
                liVar.getClass();
                v91Var.getClass();
                bo0 bo0Var = (bo0) liVar.a;
                if (bo0Var != null) {
                    ((EventDispatcher) bo0Var.c).a(new ia0(a21.C((ReactContext) bo0Var.b), bo0Var.a, intValue, i2));
                }
                return Unit.INSTANCE;
            case BinaryTag.DOUBLE /* 5 */:
                new Handler(Looper.getMainLooper()).post(new z7((Function1) obj2, 6, (Drawable) obj));
                return Unit.INSTANCE;
            case BinaryTag.LIST /* 6 */:
                dispatchMountItems$lambda$1 = MountItemDispatcher.dispatchMountItems$lambda$1((MountItemDispatcher) obj2, (DispatchCommandMountItem) obj);
                return dispatchMountItems$lambda$1;
            case BinaryTag.MAP /* 7 */:
                ((fp1) obj2).f(null);
                return Unit.INSTANCE;
            case 8:
                userDrivenScrollEnded$lambda$2$lambda$1 = NativeAnimatedModule.userDrivenScrollEnded$lambda$2$lambda$1((HashSet) obj2, (ReadableArrayBuilder) obj);
                return userDrivenScrollEnded$lambda$2$lambda$1;
            case 9:
                registerEventHandler$lambda$23 = NativeProxy.registerEventHandler$lambda$23((NativeProxy) obj2, (jr0) obj);
                return registerEventHandler$lambda$23;
            case 10:
                Boolean bool = (Boolean) ((Function1) obj).invoke((aj2) obj2);
                bool.getClass();
                return bool;
            case 11:
                o62 o62Var = (o62) obj2;
                if (obj != null) {
                    throw new ClassCastException();
                }
                o62Var.getReactHost();
                throw null;
            case 12:
                FrameTimingSequence frameTimingSequence = (FrameTimingSequence) obj;
                AtomicInteger atomicInteger = ReactHostImpl.x;
                frameTimingSequence.getClass();
                ((ReactHostInspectorTarget) obj2).recordFrameTimings(frameTimingSequence);
                return Unit.INSTANCE;
            case 13:
                ReactHostImpl reactHostImpl = (ReactHostImpl) obj2;
                g13 g13Var = (g13) obj;
                AtomicInteger atomicInteger2 = ReactHostImpl.x;
                g13Var.getClass();
                if (g13Var.f()) {
                    reactHostImpl.e.execute(new z7(reactHostImpl, 13, g13Var));
                    return Unit.INSTANCE;
                }
                Object d = g13Var.d();
                if (d == null) {
                    w82.r("Required value was null.");
                    return null;
                }
                s82 s82Var = (s82) d;
                zj zjVar = s82Var.b;
                boolean z = s82Var.c;
                jp0 jp0Var = reactHostImpl.o;
                LifecycleState lifecycleState = (LifecycleState) jp0Var.j;
                il0 il0Var = (il0) jp0Var.i;
                LifecycleState lifecycleState2 = LifecycleState.j;
                boolean z2 = lifecycleState == lifecycleState2;
                if (!z || z2) {
                    Activity b = reactHostImpl.b();
                    if (((LifecycleState) jp0Var.j) == lifecycleState2) {
                        il0Var.f("ReactContext.onHostResume()", null);
                        zjVar.onHostResume(b);
                    }
                } else {
                    Activity b2 = reactHostImpl.b();
                    if (((LifecycleState) jp0Var.j) != lifecycleState2) {
                        il0Var.f("ReactContext.onHostResume()", null);
                        zjVar.onHostResume(b2);
                        jp0Var.j = lifecycleState2;
                    }
                }
                reactHostImpl.n.f("getOrCreateReactInstanceTask()", "Executing ReactInstanceEventListeners");
                Iterator it = reactHostImpl.r.iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((ig0) it.next()).a.iterator();
                    if (it2.hasNext()) {
                        throw st2.d(it2);
                    }
                }
                return Unit.INSTANCE;
            case 14:
                return to2.q((to2) obj2, (fz) obj);
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                obj.getClass();
                return ((c1) obj2).invoke();
            case 16:
                return Float.valueOf(((rr2) obj2).b().getHeight());
            case 17:
                xu2 xu2Var = (xu2) obj2;
                ay0 ay0Var = (ay0) obj;
                ay0Var.getClass();
                if (!ay0Var.equals(zx0Var)) {
                    if (!(ay0Var instanceof yx0)) {
                        ka1.a();
                        return null;
                    }
                    xu2Var.setBackButtonIcon$react_native_screens_release(((yx0) ay0Var).a);
                    if (!xu2Var.m0) {
                        xu2Var.s();
                    }
                }
                return Unit.INSTANCE;
            case 18:
                Drawable drawable = (Drawable) obj;
                ((bw2) obj2).invoke(drawable != null ? new lv2(drawable) : kv2.a);
                return Unit.INSTANCE;
            case 19:
                g03 g03Var = (g03) obj2;
                int intValue2 = ((Integer) obj).intValue();
                nw nwVar = g03Var.q;
                if (intValue2 == 16) {
                    nwVar.setTheme(R.style.Theme_Material3_Light_NoActionBar);
                } else if (intValue2 != 32) {
                    nwVar.setTheme(R.style.Theme_Material3_DayNight_NoActionBar);
                } else {
                    nwVar.setTheme(R.style.Theme_Material3_Dark_NoActionBar);
                }
                g03Var.x.I(nwVar, g03Var);
                return Unit.INSTANCE;
            default:
                w03 w03Var = (w03) obj2;
                ay0 ay0Var2 = (ay0) obj;
                ay0Var2.getClass();
                if (ay0Var2.equals(zx0Var)) {
                    if (w03Var.b() != w03Var.j) {
                        w03Var.a();
                    }
                } else {
                    if (!(ay0Var2 instanceof yx0)) {
                        ka1.a();
                        return null;
                    }
                    w03Var.i = ((yx0) ay0Var2).a;
                    w03Var.a();
                }
                return Unit.INSTANCE;
        }
    }
}
