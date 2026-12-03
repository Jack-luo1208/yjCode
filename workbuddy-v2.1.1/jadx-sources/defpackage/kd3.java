package defpackage;

import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class kd3 implements jr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;

    public /* synthetic */ kd3(ArrayList arrayList, int i) {
        this.h = i;
        this.i = arrayList;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        ArrayList arrayList = this.i;
        switch (i) {
            case 0:
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((ViewManager) it.next()).invalidate();
                }
                break;
            default:
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((ViewManager) it2.next()).trimMemory();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
