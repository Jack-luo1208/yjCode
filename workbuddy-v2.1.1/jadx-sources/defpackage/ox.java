package defpackage;

import com.swmansion.worklets.WorkletsPackage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class ox implements u92 {
    public final /* synthetic */ int a;
    public final /* synthetic */ HashMap b;

    public /* synthetic */ ox(HashMap hashMap, int i) {
        this.a = i;
        this.b = hashMap;
    }

    @Override // defpackage.u92
    public final Map a() {
        Map reactModuleInfoProvider$lambda$0;
        int i = this.a;
        HashMap hashMap = this.b;
        switch (i) {
            case 0:
                return hashMap;
            case 1:
                reactModuleInfoProvider$lambda$0 = WorkletsPackage.getReactModuleInfoProvider$lambda$0(hashMap);
                return reactModuleInfoProvider$lambda$0;
            default:
                return (LinkedHashMap) hashMap;
        }
    }
}
