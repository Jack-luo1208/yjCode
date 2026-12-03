package defpackage;

import com.swmansion.reanimated.NativeProxy;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class fq1 implements jr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ NativeProxy i;

    public /* synthetic */ fq1(NativeProxy nativeProxy, int i) {
        this.h = i;
        this.i = nativeProxy;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        Object mountingManager_delegate$lambda$15;
        Method updatePropsSynchronouslyMethod_delegate$lambda$18;
        Method viewExistsMethod_delegate$lambda$20;
        boolean registerEventHandler$lambda$22;
        int i = this.h;
        NativeProxy nativeProxy = this.i;
        switch (i) {
            case 0:
                mountingManager_delegate$lambda$15 = NativeProxy.mountingManager_delegate$lambda$15(nativeProxy);
                return mountingManager_delegate$lambda$15;
            case 1:
                updatePropsSynchronouslyMethod_delegate$lambda$18 = NativeProxy.updatePropsSynchronouslyMethod_delegate$lambda$18(nativeProxy);
                return updatePropsSynchronouslyMethod_delegate$lambda$18;
            case 2:
                viewExistsMethod_delegate$lambda$20 = NativeProxy.getViewExistsMethod_delegate$lambda$20(nativeProxy);
                return viewExistsMethod_delegate$lambda$20;
            default:
                registerEventHandler$lambda$22 = NativeProxy.registerEventHandler$lambda$22(nativeProxy);
                return Boolean.valueOf(registerEventHandler$lambda$22);
        }
    }
}
