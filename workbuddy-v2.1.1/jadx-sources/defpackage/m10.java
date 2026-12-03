package defpackage;

import android.view.View;
import com.facebook.react.bridge.Callback;
import com.facebook.react.modules.camera.ImageStoreManager;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class m10 implements Runnable {
    public final /* synthetic */ int h = 1;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ m10(ImageStoreManager imageStoreManager, String str, Callback callback, Callback callback2) {
        this.j = imageStoreManager;
        this.i = str;
        this.k = callback;
        this.l = callback2;
    }

    public /* synthetic */ m10(Map map, View view, PseudoSelectorManager pseudoSelectorManager, View view2) {
        this.i = map;
        this.j = view;
        this.k = pseudoSelectorManager;
        this.l = view2;
    }

    public /* synthetic */ m10(w8 w8Var, String str, Double d, Double d2, Boolean bool) {
        this.i = str;
        this.j = d;
        this.k = d2;
        this.l = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        Object obj = this.l;
        Object obj2 = this.k;
        Object obj3 = this.j;
        Object obj4 = this.i;
        switch (i) {
            case 0:
                throw null;
            case 1:
                ImageStoreManager.getBase64ForTag$lambda$0((ImageStoreManager) obj3, (String) obj4, (Callback) obj2, (Callback) obj);
                return;
            default:
                PseudoSelectorManager.attachPressSelector$lambda$9((Map) obj4, (View) obj3, (PseudoSelectorManager) obj2, (View) obj);
                return;
        }
    }
}
