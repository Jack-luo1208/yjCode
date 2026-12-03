package defpackage;

import com.facebook.react.module.model.ReactModuleInfo;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class c00 implements u92 {
    public final /* synthetic */ int a;

    @Override // defpackage.u92
    public final Map a() {
        switch (this.a) {
            case 0:
                return ad0.h;
            case 1:
                Annotation annotation = RNGestureHandlerModule.class.getAnnotation(t92.class);
                annotation.getClass();
                t92 t92Var = (t92) annotation;
                String name = t92Var.name();
                String name2 = RNGestureHandlerModule.class.getName();
                boolean canOverrideExistingModule = t92Var.canOverrideExistingModule();
                boolean needsEagerInit = t92Var.needsEagerInit();
                t92Var.isCxxModule();
                return tj1.o0(new Pair("RNGestureHandlerModule", new ReactModuleInfo(name, name2, canOverrideExistingModule, needsEagerInit, true)));
            default:
                HashMap hashMap = new HashMap();
                hashMap.put("RNSModule", new ReactModuleInfo("RNSModule", "RNSModule", false, false, true));
                return hashMap;
        }
    }
}
