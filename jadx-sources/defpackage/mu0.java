package defpackage;

import android.graphics.drawable.Drawable;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.rnscreens.ScreenFragment;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class mu0 implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ mu0(Object obj, int i, Object obj2) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Drawable drawable;
        Map map;
        int i = this.h;
        Object obj2 = this.j;
        Object obj3 = this.i;
        switch (i) {
            case 0:
                ((nu0) obj3).h.removeCallbacks((z7) obj2);
                return Unit.INSTANCE;
            case 1:
                Function1 function1 = (Function1) obj2;
                aj2 aj2Var = (aj2) obj;
                aj2Var.getClass();
                if (((List) obj3).contains(aj2Var)) {
                    function1.invoke(aj2Var);
                    r1 = true;
                }
                return Boolean.valueOf(r1);
            case 2:
                jn2 jn2Var = (jn2) obj2;
                en2 en2Var = (en2) obj;
                en2Var.getClass();
                return Boolean.valueOf(!(en2Var == ((qf2) obj3).h || us.d0(jn2Var.p, en2Var)) || ((ScreenFragment) en2Var).a0().getActivityState() == km2.h);
            case 3:
                xu2 xu2Var = (xu2) obj3;
                String str = (String) obj2;
                ay0 ay0Var = (ay0) obj;
                ay0Var.getClass();
                if (ay0Var.equals(zx0.a)) {
                    drawable = (Drawable) xu2Var.e0.get(str);
                } else {
                    if (!(ay0Var instanceof yx0)) {
                        ka1.a();
                        return null;
                    }
                    Map map2 = xu2Var.e0;
                    drawable = ((yx0) ay0Var).a;
                    Pair pair = new Pair(str, drawable);
                    map2.getClass();
                    if (map2.isEmpty()) {
                        map = uj1.k0(pair);
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                        linkedHashMap.put(str, drawable);
                        map = linkedHashMap;
                    }
                    xu2Var.e0 = map;
                }
                nv2 toolbarMenu = xu2Var.getToolbarMenu();
                toolbarMenu.getClass();
                str.getClass();
                List list = toolbarMenu.b;
                List b = nv2.b(list, str, drawable);
                nv2 a = b != list ? nv2.a(toolbarMenu, b) : toolbarMenu;
                if (a != toolbarMenu) {
                    xu2Var.setToolbarMenu$react_native_screens_release(a);
                    if (!xu2Var.m0) {
                        xu2Var.s();
                    }
                }
                return Unit.INSTANCE;
            default:
                n03 n03Var = (n03) obj3;
                i03 i03Var = (i03) obj;
                i03Var.getClass();
                n03Var.getClass();
                j03 eventEmitter$react_native_screens_release = i03Var.getEventEmitter$react_native_screens_release();
                eventEmitter$react_native_screens_release.getClass();
                ((EventDispatcher) eventEmitter$react_native_screens_release.c).a(new wv2(a21.C((ReactContext) eventEmitter$react_native_screens_release.b), eventEmitter$react_native_screens_release.a, n03Var, (String) obj2));
                return Unit.INSTANCE;
        }
    }
}
