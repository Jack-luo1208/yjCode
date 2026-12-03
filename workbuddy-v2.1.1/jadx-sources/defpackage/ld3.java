package defpackage;

import com.facebook.react.uimanager.ViewManager;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class ld3 implements jr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;

    public /* synthetic */ ld3(int i, int i2, Object obj) {
        this.h = i2;
        this.j = obj;
        this.i = i;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        Unit fail$lambda$15;
        int i = this.h;
        int i2 = this.i;
        Object obj = this.j;
        switch (i) {
            case 0:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((ViewManager) it.next()).onSurfaceStopped(i2);
                }
                return Unit.INSTANCE;
            default:
                fail$lambda$15 = WorkletsWebSocket.fail$lambda$15((WorkletsWebSocket) obj, i2);
                return fail$lambda$15;
        }
    }
}
