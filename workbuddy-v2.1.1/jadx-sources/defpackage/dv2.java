package defpackage;

import android.view.MenuItem;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class dv2 implements Function2 {
    public final /* synthetic */ ev2 h;
    public final /* synthetic */ tu2 i;

    public /* synthetic */ dv2(ev2 ev2Var, tu2 tu2Var) {
        this.h = ev2Var;
        this.i = tu2Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        MenuItem menuItem = (MenuItem) obj2;
        str.getClass();
        menuItem.getClass();
        boolean isCheckable = menuItem.isCheckable();
        ev2 ev2Var = this.h;
        if (isCheckable) {
            tu2 tu2Var = this.i;
            String z = ev2Var.z(tu2Var.getToolbar(), str, null);
            if (z != null) {
                ev2Var.A(tu2Var.getToolbar(), z);
            }
        } else {
            xu2 xu2Var = ev2Var.H;
            if (xu2Var != null) {
                yu2 eventEmitter$react_native_screens_release = xu2Var.getEventEmitter$react_native_screens_release();
                eventEmitter$react_native_screens_release.getClass();
                ((EventDispatcher) eventEmitter$react_native_screens_release.c).a(new gc2(a21.C((ReactContext) eventEmitter$react_native_screens_release.b), eventEmitter$react_native_screens_release.a, 5, str));
            }
        }
        return Unit.INSTANCE;
    }
}
