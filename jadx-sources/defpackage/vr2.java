package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vr2 {
    public final List a;

    public vr2(List list) {
        this.a = us.G0(list);
        if (list.isEmpty()) {
            ya.i("[RNScreens] At least one detent must be provided.");
            throw null;
        }
        if (list.size() > 3) {
            ya.i("[RNScreens] Maximum of 3 detents supported.");
            throw null;
        }
        if (list.size() == 1) {
            double doubleValue = ((Number) list.get(0)).doubleValue();
            if ((0.0d > doubleValue || doubleValue > 1.0d) && doubleValue != -1.0d) {
                w82.h("[RNScreens] Detent value must be within 0.0 and 1.0, or SHEET_FIT_TO_CONTENTS should be defined, got ", doubleValue);
                throw null;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            double doubleValue2 = ((Number) it.next()).doubleValue();
            if (0.0d > doubleValue2 || doubleValue2 > 1.0d) {
                w82.h("[RNScreens] Detent values must be within 0.0 and 1.0, got ", doubleValue2);
                throw null;
            }
        }
        if (list.equals(us.B0(list))) {
            return;
        }
        ya.i("[RNScreens] Detents must be sorted in ascending order.");
        throw null;
    }

    public static int d(pm2 pm2Var) {
        wm2 contentWrapper = pm2Var.getContentWrapper();
        if (contentWrapper == null) {
            return 0;
        }
        Integer valueOf = Integer.valueOf(contentWrapper.getHeight());
        if (!contentWrapper.isLaidOut() && contentWrapper.getHeight() <= 0 && contentWrapper.getWidth() <= 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    public final int a(int i, int i2, boolean z) {
        List list = this.a;
        if (list.size() < 3) {
            w82.r("[RNScreens] At least 3 detents required for expandedOffsetFromTop.");
            return 0;
        }
        int doubleValue = (int) ((1.0d - ((Number) list.get(2)).doubleValue()) * i);
        if (z) {
            i2 = 0;
        }
        return doubleValue + i2;
    }

    public final int b(int i, int i2) {
        double doubleValue = ((Number) this.a.get(i)).doubleValue();
        if (doubleValue != -1.0d) {
            return (int) (doubleValue * i2);
        }
        ya.i("[RNScreens] FIT_TO_CONTENTS is not supported by heightAt.");
        return 0;
    }

    public final int c(int i) {
        return b(this.a.size() - 1, i);
    }

    public final int e(int i) {
        int size = this.a.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    ya.i(st2.e(size, i, "[RNScreens] Invalid detentCount/index combination ", " / "));
                    return 0;
                }
                if (i == -1) {
                    return 5;
                }
                if (i == 0) {
                    return 4;
                }
                if (i == 1) {
                    return 6;
                }
                if (i != 2) {
                    ya.i(st2.e(size, i, "[RNScreens] Invalid detentCount/index combination ", " / "));
                    return 0;
                }
            } else {
                if (i == -1) {
                    return 5;
                }
                if (i == 0) {
                    return 4;
                }
                if (i != 1) {
                    ya.i(st2.e(size, i, "[RNScreens] Invalid detentCount/index combination ", " / "));
                    return 0;
                }
            }
        } else {
            if (i == -1) {
                return 5;
            }
            if (i != 0) {
                ya.i(st2.e(size, i, "[RNScreens] Invalid detentCount/index combination ", " / "));
                return 0;
            }
        }
        return 3;
    }
}
