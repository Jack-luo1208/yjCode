package defpackage;

import expo.modules.adapters.react.ReactAdapterPackage;
import expo.modules.constants.ConstantsService;
import expo.modules.core.BasePackage;
import expo.modules.kotlin.edgeToEdge.EdgeToEdgePackage;
import expo.modules.kotlin.services.Service;
import expo.modules.linking.ExpoLinkingPackage;
import expo.modules.logbox.ExpoLogBoxPackage;
import expo.modules.statusbar.StatusBarPackage;
import expo.modules.systemui.SystemUIPackage;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fg0 implements fo1 {
    public static final eg0 Companion = new eg0();
    public static final List a = vs.P(new ExpoLogBoxPackage(), new ExpoLinkingPackage(), new ReactAdapterPackage(), new BasePackage(), new EdgeToEdgePackage(), new StatusBarPackage(), new SystemUIPackage());
    public static final Map b = tj1.n0(new Pair(b90.class, null), new Pair(xf0.class, null), new Pair(bd.class, null), new Pair(zr.class, null), new Pair(cv.class, null), new Pair(wj0.class, null), new Pair(fj0.class, null), new Pair(om0.class, null), new Pair(gn0.class, null), new Pair(qa1.class, null), new Pair(bg0.class, null), new Pair(kg0.class, null), new Pair(lp2.class, null), new Pair(yz2.class, null));

    public static final List<yv1> getPackageList() {
        Companion.getClass();
        return a;
    }

    @Override // defpackage.fo1
    public Map<Class<? extends qn1>, String> getModulesMap() {
        return b;
    }

    @Override // defpackage.fo1
    public List<Class<? extends Service>> getServices() {
        return zk2.w(ConstantsService.class);
    }
}
