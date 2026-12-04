package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g4 extends b9 implements DialogInterface {
    public final e4 m;

    public g4(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, g(contextThemeWrapper, i));
        this.m = new e4(getContext(), this, getWindow());
    }

    public static int g(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // defpackage.b9, defpackage.du, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i;
        ListAdapter listAdapter;
        View findViewById;
        super.onCreate(bundle);
        e4 e4Var = this.m;
        e4Var.b.setContentView(e4Var.z);
        Context context = e4Var.a;
        Window window = e4Var.c;
        View findViewById2 = window.findViewById(R.id.parentPanel);
        View findViewById3 = findViewById2.findViewById(R.id.topPanel);
        View findViewById4 = findViewById2.findViewById(R.id.contentPanel);
        View findViewById5 = findViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById2.findViewById(R.id.customPanel);
        View view = e4Var.g;
        if (view == null) {
            view = null;
        }
        boolean z = view != null;
        if (!z || !e4.a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (e4Var.h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (e4Var.f != null) {
                ((LinearLayout.LayoutParams) ((vf1) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View findViewById6 = viewGroup.findViewById(R.id.topPanel);
        View findViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View findViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup b = e4.b(findViewById6, findViewById3);
        ViewGroup b2 = e4.b(findViewById7, findViewById4);
        ViewGroup b3 = e4.b(findViewById8, findViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        e4Var.r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        e4Var.r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) b2.findViewById(android.R.id.message);
        e4Var.v = textView;
        if (textView != null) {
            String str = e4Var.e;
            if (str != null) {
                textView.setText(str);
            } else {
                textView.setVisibility(8);
                e4Var.r.removeView(e4Var.v);
                if (e4Var.f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) e4Var.r.getParent();
                    int indexOfChild = viewGroup2.indexOfChild(e4Var.r);
                    viewGroup2.removeViewAt(indexOfChild);
                    viewGroup2.addView(e4Var.f, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    b2.setVisibility(8);
                }
            }
        }
        Button button = (Button) b3.findViewById(android.R.id.button1);
        e4Var.i = button;
        n2 n2Var = e4Var.F;
        button.setOnClickListener(n2Var);
        boolean isEmpty = TextUtils.isEmpty(e4Var.j);
        Button button2 = e4Var.i;
        if (isEmpty) {
            button2.setVisibility(8);
            i = 0;
        } else {
            button2.setText(e4Var.j);
            e4Var.i.setVisibility(0);
            i = 1;
        }
        Button button3 = (Button) b3.findViewById(android.R.id.button2);
        e4Var.l = button3;
        button3.setOnClickListener(n2Var);
        boolean isEmpty2 = TextUtils.isEmpty(e4Var.m);
        Button button4 = e4Var.l;
        if (isEmpty2) {
            button4.setVisibility(8);
        } else {
            button4.setText(e4Var.m);
            e4Var.l.setVisibility(0);
            i |= 2;
        }
        Button button5 = (Button) b3.findViewById(android.R.id.button3);
        e4Var.o = button5;
        button5.setOnClickListener(n2Var);
        boolean isEmpty3 = TextUtils.isEmpty(e4Var.p);
        Button button6 = e4Var.o;
        if (isEmpty3) {
            button6.setVisibility(8);
        } else {
            button6.setText(e4Var.p);
            e4Var.o.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                Button button7 = e4Var.i;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button7.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button7.setLayoutParams(layoutParams);
            } else if (i == 2) {
                Button button8 = e4Var.l;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button8.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button8.setLayoutParams(layoutParams2);
            } else if (i == 4) {
                Button button9 = e4Var.o;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button9.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button9.setLayoutParams(layoutParams3);
            }
        }
        if (i == 0) {
            b3.setVisibility(8);
        }
        if (e4Var.w != null) {
            b.addView(e4Var.w, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            e4Var.t = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(e4Var.d) || !e4Var.D) {
                window.findViewById(R.id.title_template).setVisibility(8);
                e4Var.t.setVisibility(8);
                b.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                e4Var.u = textView2;
                textView2.setText(e4Var.d);
                Drawable drawable = e4Var.s;
                if (drawable != null) {
                    e4Var.t.setImageDrawable(drawable);
                } else {
                    e4Var.u.setPadding(e4Var.t.getPaddingLeft(), e4Var.t.getPaddingTop(), e4Var.t.getPaddingRight(), e4Var.t.getPaddingBottom());
                    e4Var.t.setVisibility(8);
                }
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i2 = (b == null || b.getVisibility() == 8) ? 0 : 1;
        boolean z3 = b3.getVisibility() != 8;
        if (!z3 && (findViewById = b2.findViewById(R.id.textSpacerNoButtons)) != null) {
            findViewById.setVisibility(0);
        }
        if (i2 != 0) {
            NestedScrollView nestedScrollView2 = e4Var.r;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View findViewById9 = (e4Var.e == null && e4Var.f == null) ? null : b.findViewById(R.id.titleDividerNoCustom);
            if (findViewById9 != null) {
                findViewById9.setVisibility(0);
            }
        } else {
            View findViewById10 = b2.findViewById(R.id.textSpacerNoTitle);
            if (findViewById10 != null) {
                findViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = e4Var.f;
        if (alertController$RecycleListView != null && (!z3 || i2 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i2 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.h, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.i);
        }
        if (!z2) {
            View view2 = e4Var.f;
            if (view2 == null) {
                view2 = e4Var.r;
            }
            if (view2 != null) {
                int i3 = z3 ? 2 : 0;
                View findViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View findViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = tc3.a;
                view2.setScrollIndicators(i2 | i3, 3);
                if (findViewById11 != null) {
                    b2.removeView(findViewById11);
                }
                if (findViewById12 != null) {
                    b2.removeView(findViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = e4Var.f;
        if (alertController$RecycleListView2 == null || (listAdapter = e4Var.x) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i4 = e4Var.y;
        if (i4 > -1) {
            alertController$RecycleListView2.setItemChecked(i4, true);
            alertController$RecycleListView2.setSelection(i4);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.m.r;
        if (nestedScrollView == null || !nestedScrollView.p(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.m.r;
        if (nestedScrollView == null || !nestedScrollView.p(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // defpackage.b9, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        e4 e4Var = this.m;
        e4Var.d = charSequence;
        TextView textView = e4Var.u;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
