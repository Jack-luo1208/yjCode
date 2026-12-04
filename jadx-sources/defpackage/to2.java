package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.ImageView;
import com.facebook.react.bridge.ReactContext;
import com.swmansion.rnscreens.ScreenStackFragment;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class to2 extends ad2 {
    public so2 D;
    public no2 E;
    public Integer F;
    public Integer G;
    public Integer H;
    public Integer I;
    public String J;
    public boolean K;
    public boolean L;
    public boolean M;
    public rz N;
    public boolean O;
    public final int P;

    public to2(v23 v23Var) {
        super(v23Var);
        this.D = so2.h;
        this.E = no2.h;
        this.J = "";
        this.K = true;
        this.M = true;
        this.P = a21.D(this);
    }

    private final on2 getHeaderConfig() {
        ViewParent parent = getParent();
        if (parent instanceof sn2) {
            return ((sn2) parent).getConfig();
        }
        return null;
    }

    private final ScreenStackFragment getScreenStackFragment() {
        on2 headerConfig = getHeaderConfig();
        if (headerConfig != null) {
            return headerConfig.getScreenFragment();
        }
        return null;
    }

    public static Unit q(to2 to2Var, fz fzVar) {
        ScreenStackFragment screenStackFragment;
        fz fzVar2;
        fzVar.getClass();
        if (to2Var.N == null) {
            rz rzVar = new rz(28);
            rzVar.i = fzVar;
            to2Var.N = rzVar;
        }
        to2Var.z();
        if (to2Var.L && (screenStackFragment = to2Var.getScreenStackFragment()) != null && (fzVar2 = screenStackFragment.s0) != null) {
            fzVar2.setIconified(false);
            fzVar2.requestFocusFromTouch();
        }
        return Unit.INSTANCE;
    }

    public static void r(to2 to2Var) {
        to2Var.y(new z90(to2Var.P, to2Var.getId(), 19));
        to2Var.setToolbarElementsVisibility(0);
    }

    public static void s(to2 to2Var) {
        to2Var.y(new z90(to2Var.P, to2Var.getId(), 21));
        to2Var.setToolbarElementsVisibility(8);
    }

    private final void setSearchViewListeners(fp2 fp2Var) {
        fp2Var.setOnQueryTextListener(new uz1(10, this));
        fp2Var.setOnQueryTextFocusChangeListener(new gr(2, this));
        fp2Var.setOnCloseListener(new ej(12, this));
        fp2Var.setOnSearchClickListener(new fr(9, this));
    }

    private final void setToolbarElementsVisibility(int i) {
        sn2 sn2Var;
        on2 headerConfig = getHeaderConfig();
        int configSubviewsCount = headerConfig != null ? headerConfig.getConfigSubviewsCount() - 1 : 0;
        if (configSubviewsCount < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            on2 headerConfig2 = getHeaderConfig();
            if (headerConfig2 != null) {
                Object obj = headerConfig2.n.get(i2);
                obj.getClass();
                sn2Var = (sn2) obj;
            } else {
                sn2Var = null;
            }
            if ((sn2Var != null ? sn2Var.getType() : null) != rn2.l && sn2Var != null) {
                sn2Var.setHiddenBySearchBar$react_native_screens_release(i == 8);
            }
            if (i2 == configSubviewsCount) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final no2 getAutoCapitalize() {
        return this.E;
    }

    public final boolean getAutoFocus() {
        return this.L;
    }

    public final Integer getHeaderIconColor() {
        return this.H;
    }

    public final Integer getHintTextColor() {
        return this.I;
    }

    public final so2 getInputType() {
        return this.D;
    }

    public final String getPlaceholder() {
        return this.J;
    }

    public final boolean getShouldOverrideBackButton() {
        return this.K;
    }

    public final boolean getShouldShowHintSearchIcon() {
        return this.M;
    }

    public final Integer getTextColor() {
        return this.F;
    }

    public final Integer getTintColor() {
        return this.G;
    }

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ScreenStackFragment screenStackFragment = getScreenStackFragment();
        if (screenStackFragment != null) {
            screenStackFragment.t0 = new q(14, this);
        }
    }

    public final void setAutoCapitalize(no2 no2Var) {
        no2Var.getClass();
        this.E = no2Var;
    }

    public final void setAutoFocus(boolean z) {
        this.L = z;
    }

    public final void setHeaderIconColor(Integer num) {
        this.H = num;
    }

    public final void setHintTextColor(Integer num) {
        this.I = num;
    }

    public final void setInputType(so2 so2Var) {
        so2Var.getClass();
        this.D = so2Var;
    }

    public final void setPlaceholder(String str) {
        str.getClass();
        this.J = str;
    }

    public final void setShouldOverrideBackButton(boolean z) {
        this.K = z;
    }

    public final void setShouldShowHintSearchIcon(boolean z) {
        this.M = z;
    }

    public final void setTextColor(Integer num) {
        this.F = num;
    }

    public final void setTintColor(Integer num) {
        this.G = num;
    }

    public final void t() {
        fz fzVar;
        ScreenStackFragment screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (fzVar = screenStackFragment.s0) == null) {
            return;
        }
        fzVar.clearFocus();
    }

    public final void u() {
        fz fzVar;
        ScreenStackFragment screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (fzVar = screenStackFragment.s0) == null) {
            return;
        }
        fzVar.r("");
        fzVar.setIconified(true);
    }

    public final void v() {
        fz fzVar;
        ScreenStackFragment screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (fzVar = screenStackFragment.s0) == null) {
            return;
        }
        fzVar.r("");
    }

    public final void w() {
        fz fzVar;
        ScreenStackFragment screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (fzVar = screenStackFragment.s0) == null) {
            return;
        }
        fzVar.setIconified(false);
        fzVar.requestFocusFromTouch();
    }

    public final void x(String str) {
        ScreenStackFragment screenStackFragment;
        fz fzVar;
        if (str == null || (screenStackFragment = getScreenStackFragment()) == null || (fzVar = screenStackFragment.s0) == null) {
            return;
        }
        fzVar.setText(str);
    }

    public final void y(me0 me0Var) {
        Context context = getContext();
        context.getClass();
        getId();
        a21.x((ReactContext) context).a(me0Var);
    }

    public final void z() {
        Integer num;
        EditText I;
        ColorStateList textColors;
        ScreenStackFragment screenStackFragment = getScreenStackFragment();
        Integer num2 = null;
        fz fzVar = screenStackFragment != null ? screenStackFragment.s0 : null;
        if (fzVar != null) {
            if (!this.O) {
                setSearchViewListeners(fzVar);
                this.O = true;
            }
            fzVar.setInputType(this.D.a(this.E));
            rz rzVar = this.N;
            if (rzVar != null) {
                Integer num3 = this.F;
                Integer num4 = (Integer) rzVar.j;
                if (num3 != null) {
                    if (num4 == null) {
                        EditText I2 = rzVar.I();
                        if (I2 != null && (textColors = I2.getTextColors()) != null) {
                            num2 = Integer.valueOf(textColors.getDefaultColor());
                        }
                        rzVar.j = num2;
                    }
                    EditText I3 = rzVar.I();
                    if (I3 != null) {
                        I3.setTextColor(num3.intValue());
                    }
                } else if (num4 != null && (I = rzVar.I()) != null) {
                    I.setTextColor(num4.intValue());
                }
            }
            rz rzVar2 = this.N;
            if (rzVar2 != null) {
                fz fzVar2 = (fz) rzVar2.i;
                Integer num5 = this.G;
                Drawable drawable = (Drawable) rzVar2.k;
                if (num5 != null) {
                    if (drawable == null) {
                        rzVar2.k = fzVar2.findViewById(R.id.search_plate).getBackground();
                    }
                    fzVar2.findViewById(R.id.search_plate).setBackgroundColor(num5.intValue());
                } else if (drawable != null) {
                    fzVar2.findViewById(R.id.search_plate).setBackground(drawable);
                }
            }
            rz rzVar3 = this.N;
            if (rzVar3 != null) {
                Integer num6 = this.H;
                fz fzVar3 = (fz) rzVar3.i;
                if (num6 != null) {
                    int intValue = num6.intValue();
                    ((ImageView) fzVar3.findViewById(R.id.search_button)).setColorFilter(intValue);
                    ((ImageView) fzVar3.findViewById(R.id.search_close_btn)).setColorFilter(intValue);
                }
            }
            rz rzVar4 = this.N;
            if (rzVar4 != null && (num = this.I) != null) {
                int intValue2 = num.intValue();
                EditText I4 = rzVar4.I();
                if (I4 != null) {
                    I4.setHintTextColor(intValue2);
                }
            }
            rz rzVar5 = this.N;
            if (rzVar5 != null) {
                String str = this.J;
                boolean z = this.M;
                str.getClass();
                if (z) {
                    ((fz) rzVar5.i).setQueryHint(str);
                } else {
                    EditText I5 = rzVar5.I();
                    if (I5 != null) {
                        I5.setHint(str);
                    }
                }
            }
            fzVar.setOverrideBackAction(this.K);
        }
    }
}
