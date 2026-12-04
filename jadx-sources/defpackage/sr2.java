package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.rnscreens.ScreenStackFragment;
import com.swmansion.rnscreens.bottomsheet.SheetDelegate;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sr2 extends zi {
    public final /* synthetic */ int a;
    public final /* synthetic */ SheetDelegate b;

    public /* synthetic */ sr2(SheetDelegate sheetDelegate, int i) {
        this.a = i;
        this.b = sheetDelegate;
    }

    private final void d(View view, float f) {
    }

    private final void e(View view, float f) {
    }

    @Override // defpackage.zi
    public final void b(View view, float f) {
        int i = this.a;
    }

    @Override // defpackage.zi
    public final void c(View view, int i) {
        int i2 = this.a;
        int i3 = 0;
        SheetDelegate sheetDelegate = this.b;
        switch (i2) {
            case 0:
                if (i == 4 && wh3.g(null, view.getRootWindowInsets()).a.s(8)) {
                    view.requestFocus();
                    InputMethodManager e = sheetDelegate.e();
                    if (e != null) {
                        e.hideSoftInputFromWindow(view.getWindowToken(), 0);
                        break;
                    }
                }
                break;
            default:
                pm2 pm2Var = sheetDelegate.h;
                boolean z = i == 3 || i == 4 || i == 5 || i == 6;
                if (z) {
                    int size = pm2Var.getSheetDetents().a.size();
                    if (size == 1) {
                        if (i != 3) {
                            if (i != 5) {
                                ya.i(st2.e(i, size, "[RNScreens] Invalid state ", " for detentCount "));
                                break;
                            }
                            i3 = -1;
                        }
                        sheetDelegate.l = i3;
                    } else if (size == 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    ya.i(st2.e(i, size, "[RNScreens] Invalid state ", " for detentCount "));
                                    break;
                                }
                                i3 = -1;
                            }
                            sheetDelegate.l = i3;
                        }
                        i3 = 1;
                        sheetDelegate.l = i3;
                    } else if (size != 3) {
                        ya.i(st2.e(i, size, "[RNScreens] Invalid state ", " for detentCount "));
                        break;
                    } else {
                        if (i == 3) {
                            i3 = 2;
                        } else if (i != 4) {
                            if (i != 5) {
                                if (i != 6) {
                                    ya.i(st2.e(i, size, "[RNScreens] Invalid state ", " for detentCount "));
                                    break;
                                }
                                i3 = 1;
                            }
                            i3 = -1;
                        }
                        sheetDelegate.l = i3;
                    }
                }
                int i4 = sheetDelegate.l;
                int C = a21.C(pm2Var.m);
                EventDispatcher reactEventDispatcher = pm2Var.getReactEventDispatcher();
                if (reactEventDispatcher != null) {
                    reactEventDispatcher.a(new ur2(C, pm2Var.getId(), i4, z));
                }
                if (z) {
                    pm2Var.d();
                }
                tm2 tm2Var = pm2Var.p;
                if (!(tm2Var != null ? tm2Var instanceof jn2 : true)) {
                    w82.r("[RNScreens] Expected native stack screen.");
                    break;
                } else {
                    jn2 jn2Var = (jn2) tm2Var;
                    if (jn2Var != null) {
                        jn2Var.l();
                    }
                    if (i == 5) {
                        dp0 fragment = pm2Var.getFragment();
                        fragment.getClass();
                        ((ScreenStackFragment) fragment).f0();
                        break;
                    }
                }
                break;
        }
    }
}
