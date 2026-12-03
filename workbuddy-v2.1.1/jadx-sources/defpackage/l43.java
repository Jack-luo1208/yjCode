package defpackage;

import com.swmansion.reanimated.pseudoSelectors.TouchHoverCoordinator;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class l43 implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ TouchHoverCoordinator i;

    public /* synthetic */ l43(TouchHoverCoordinator touchHoverCoordinator, int i) {
        this.h = i;
        this.i = touchHoverCoordinator;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean removeActivityWindowObservers$lambda$12;
        int i = this.h;
        TouchHoverCoordinator touchHoverCoordinator = this.i;
        WeakReference weakReference = (WeakReference) obj;
        switch (i) {
            case 0:
                removeActivityWindowObservers$lambda$12 = TouchHoverCoordinator.removeActivityWindowObservers$lambda$12(touchHoverCoordinator, weakReference);
                break;
            default:
                removeActivityWindowObservers$lambda$12 = TouchHoverCoordinator.installObserverOnWindow$lambda$10(touchHoverCoordinator, weakReference);
                break;
        }
        return Boolean.valueOf(removeActivityWindowObservers$lambda$12);
    }
}
