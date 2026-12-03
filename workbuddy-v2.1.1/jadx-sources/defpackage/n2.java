package defpackage;

import android.R;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n2 implements View.OnClickListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ n2(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        int i = this.h;
        Message message4 = null;
        String flattenToShortString = null;
        message4 = null;
        Object obj = this.i;
        switch (i) {
            case 0:
                ((ra3) obj).b();
                break;
            case 1:
                e4 e4Var = (e4) obj;
                if (view == e4Var.i && (message3 = e4Var.k) != null) {
                    message4 = Message.obtain(message3);
                } else if (view == e4Var.l && (message2 = e4Var.n) != null) {
                    message4 = Message.obtain(message2);
                } else if (view == e4Var.o && (message = e4Var.q) != null) {
                    message4 = Message.obtain(message);
                }
                if (message4 != null) {
                    message4.sendToTarget();
                }
                e4Var.E.obtainMessage(1, e4Var.b).sendToTarget();
                break;
            case 2:
                wn0 wn0Var = (wn0) obj;
                if (wn0Var.q && wn0Var.isShowing()) {
                    if (!wn0Var.s) {
                        TypedArray obtainStyledAttributes = wn0Var.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        wn0Var.r = obtainStyledAttributes.getBoolean(0, true);
                        obtainStyledAttributes.recycle();
                        wn0Var.s = true;
                    }
                    if (wn0Var.r) {
                        wn0Var.cancel();
                        break;
                    }
                }
                break;
            case 3:
                ok1 ok1Var = (ok1) obj;
                int i2 = ok1Var.i0;
                if (i2 != 2) {
                    if (i2 == 1) {
                        ok1Var.X(2);
                        ok1Var.k0.announceForAccessibility(ok1Var.q(ai.workbuddy.mobile.R.string.mtrl_picker_toggled_to_year_selection));
                        break;
                    }
                } else {
                    ok1Var.X(1);
                    ok1Var.l0.announceForAccessibility(ok1Var.q(ai.workbuddy.mobile.R.string.mtrl_picker_toggled_to_day_selection));
                    break;
                }
                break;
            case 4:
                lm1 itemData = ((zq1) view).getItemData();
                si siVar = (si) obj;
                boolean q = siVar.T.a.q(itemData, siVar.S, 0);
                if (itemData != null && itemData.isCheckable()) {
                    if (!q || itemData.isChecked()) {
                        siVar.setCheckedItem(itemData);
                        break;
                    }
                }
                break;
            case BinaryTag.DOUBLE /* 5 */:
                fz fzVar = (fz) obj;
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = fzVar.w;
                if (view != fzVar.A) {
                    if (view != fzVar.C) {
                        if (view != fzVar.B) {
                            if (view != fzVar.D) {
                                if (view == searchView$SearchAutoComplete) {
                                    fzVar.l();
                                    break;
                                }
                            } else {
                                SearchableInfo searchableInfo = fzVar.l0;
                                if (searchableInfo != null) {
                                    try {
                                        if (!searchableInfo.getVoiceSearchLaunchWebSearch()) {
                                            if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                                                fzVar.getContext().startActivity(fzVar.k(fzVar.P, searchableInfo));
                                                break;
                                            }
                                        } else {
                                            Intent intent = new Intent(fzVar.O);
                                            ComponentName searchActivity = searchableInfo.getSearchActivity();
                                            if (searchActivity != null) {
                                                flattenToShortString = searchActivity.flattenToShortString();
                                            }
                                            intent.putExtra("calling_package", flattenToShortString);
                                            fzVar.getContext().startActivity(intent);
                                            break;
                                        }
                                    } catch (ActivityNotFoundException unused) {
                                        Log.w("SearchView", "Could not find voice search activity");
                                        return;
                                    }
                                }
                            }
                        } else {
                            fzVar.q();
                            break;
                        }
                    } else {
                        fzVar.m();
                        break;
                    }
                } else {
                    fzVar.x(false);
                    searchView$SearchAutoComplete.requestFocus();
                    searchView$SearchAutoComplete.setImeVisibility(true);
                    View.OnClickListener onClickListener = fzVar.U;
                    if (onClickListener != null) {
                        onClickListener.onClick(fzVar);
                        break;
                    }
                }
                break;
            default:
                v33 v33Var = ((Toolbar) obj).T;
                lm1 lm1Var = v33Var != null ? v33Var.i : null;
                if (lm1Var != null) {
                    lm1Var.collapseActionView();
                    break;
                }
                break;
        }
    }
}
