package defpackage;

import android.graphics.Bitmap;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import com.swmansion.reanimated.keyboard.WindowsInsetsManager;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class jk implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;
    public final /* synthetic */ Object k;

    public /* synthetic */ jk(int i, int i2, PseudoSelectorManager pseudoSelectorManager) {
        this.h = 1;
        this.i = i;
        this.j = i2;
        this.k = pseudoSelectorManager;
    }

    public /* synthetic */ jk(Object obj, int i, int i2, int i3) {
        this.h = i3;
        this.k = obj;
        this.i = i;
        this.j = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int intValue;
        switch (this.h) {
            case 0:
                lk lkVar = (lk) this.k;
                int i = this.i;
                int i2 = this.j;
                while (true) {
                    int i3 = lkVar.m;
                    if (i3 < 0) {
                        i3 = 0;
                    }
                    il0 il0Var = lkVar.l;
                    int i4 = lkVar.f;
                    il0Var.getClass();
                    z01 d0 = a21.d0(0, i4);
                    ArrayList arrayList = new ArrayList(ws.T(d0));
                    Iterator it = d0.iterator();
                    while (true) {
                        y01 y01Var = (y01) it;
                        if (!y01Var.j) {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                if (lkVar.o.contains(Integer.valueOf(((Number) next).intValue()))) {
                                    arrayList2.add(next);
                                }
                            }
                            Set K0 = us.K0(arrayList2);
                            Set keySet = lkVar.i.keySet();
                            keySet.getClass();
                            ArrayDeque arrayDeque = new ArrayDeque(mq2.n0(keySet, K0));
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                int intValue2 = ((Number) it3.next()).intValue();
                                if (lkVar.i.get(Integer.valueOf(intValue2)) == null) {
                                    int i5 = lkVar.m;
                                    if (i5 == -1 || K0.contains(Integer.valueOf(i5))) {
                                        Integer num = (Integer) arrayDeque.pollFirst();
                                        int intValue3 = num != null ? num.intValue() : -1;
                                        kk kkVar = (kk) lkVar.i.get(Integer.valueOf(intValue3));
                                        j10 j = kkVar != null ? kkVar.a.j() : null;
                                        if (j == null) {
                                            j10 a = lkVar.a.a(i, i2, Bitmap.Config.ARGB_8888);
                                            kkVar = new kk(a);
                                            j = a.clone();
                                        }
                                        kkVar.b = true;
                                        try {
                                            lkVar.g(intValue2, j);
                                            j.close();
                                            lkVar.i.remove(Integer.valueOf(intValue3));
                                            kkVar.b = false;
                                            lkVar.i.put(Integer.valueOf(intValue2), kkVar);
                                        } finally {
                                        }
                                    }
                                }
                            }
                            if (arrayList2.isEmpty()) {
                                intValue = (int) (lkVar.f * 0.5f);
                            } else {
                                int size = arrayList2.size();
                                intValue = ((Number) arrayList2.get(a21.l((int) (size * 0.5f), 0, size - 1))).intValue();
                            }
                            lkVar.j = intValue;
                            lkVar.k = false;
                            return;
                        }
                        arrayList.add(Integer.valueOf(il0Var.g(y01Var.nextInt() + i3)));
                    }
                }
                break;
            case 1:
                PseudoSelectorManager.detach$lambda$18(this.i, this.j, (PseudoSelectorManager) this.k);
                return;
            case 2:
                ((RNGestureHandlerModule) this.k).setGestureStateSync(this.i, this.j);
                return;
            default:
                WindowsInsetsManager.updateInsets$lambda$1((WindowsInsetsManager) this.k, this.i, this.j);
                return;
        }
    }
}
