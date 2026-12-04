package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class tc3 {
    public static WeakHashMap a = null;
    public static Field b = null;
    public static boolean c = false;
    public static final int[] d = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
    public static final gc3 e = new gc3();
    public static final ic3 f = new ic3();

    public static void a(ViewGroup viewGroup, View view) {
        viewGroup.getOverlay().add(view);
        View view2 = (View) view.getParent();
        view2.getClass();
        view2.setTag(R.id.view_tree_disjoint_parent, viewGroup);
    }

    public static he3 b(View view) {
        if (a == null) {
            a = new WeakHashMap();
        }
        he3 he3Var = (he3) a.get(view);
        if (he3Var != null) {
            return he3Var;
        }
        he3 he3Var2 = new he3(view);
        a.put(view, he3Var2);
        return he3Var2;
    }

    public static void c(View view, wh3 wh3Var) {
        WindowInsets f2 = wh3Var.f();
        if (f2 != null) {
            WindowInsets a2 = Build.VERSION.SDK_INT >= 30 ? qc3.a(view, f2) : jc3.a(view, f2);
            if (a2.equals(f2)) {
                return;
            }
            wh3.g(view, a2);
        }
    }

    public static boolean d(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = sc3.d;
        sc3 sc3Var = (sc3) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (sc3Var == null) {
            sc3Var = new sc3();
            sc3Var.a = null;
            sc3Var.b = null;
            sc3Var.c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, sc3Var);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = sc3Var.a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = sc3.d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (sc3Var.a == null) {
                            sc3Var.a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = sc3.d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                sc3Var.a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    sc3Var.a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
        View a2 = sc3Var.a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (a2 != null && !KeyEvent.isModifierKey(keyCode)) {
                if (sc3Var.b == null) {
                    sc3Var.b = new SparseArray();
                }
                sc3Var.b.put(keyCode, new WeakReference(a2));
            }
        }
        return a2 != null;
    }

    public static j1 e(View view) {
        View.AccessibilityDelegate f2 = f(view);
        if (f2 == null) {
            return null;
        }
        return f2 instanceof i1 ? ((i1) f2).a : new j1(f2);
    }

    public static View.AccessibilityDelegate f(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return pc3.a(view);
        }
        if (c) {
            return null;
        }
        if (b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                c = true;
                return null;
            }
        }
        try {
            Object obj = b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            c = true;
            return null;
        }
    }

    public static CharSequence g(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = oc3.a(view);
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static ArrayList h(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] i(f9 f9Var) {
        return Build.VERSION.SDK_INT >= 31 ? rc3.a(f9Var) : (String[]) f9Var.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static void j(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = g(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z ? 32 : 2048);
                obtain.setContentChangeTypes(i);
                if (z) {
                    obtain.getText().add(g(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(obtain2);
            obtain2.setEventType(32);
            obtain2.setContentChangeTypes(i);
            obtain2.setSource(view);
            view.onPopulateAccessibilityEvent(obtain2);
            obtain2.getText().add(g(view));
            accessibilityManager.sendAccessibilityEvent(obtain2);
        }
    }

    public static wh3 k(View view, wh3 wh3Var) {
        WindowInsets f2 = wh3Var.f();
        if (f2 != null) {
            WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(f2);
            if (!onApplyWindowInsets.equals(f2)) {
                return wh3.g(view, onApplyWindowInsets);
            }
        }
        return wh3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ew l(View view, ew ewVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + ewVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return rc3.b(view, ewVar);
        }
        s23 s23Var = (s23) view.getTag(R.id.tag_on_receive_content_listener);
        qu1 qu1Var = e;
        if (s23Var == null) {
            if (view instanceof qu1) {
                qu1Var = (qu1) view;
            }
            return qu1Var.a(ewVar);
        }
        ew a2 = s23.a(view, ewVar);
        if (a2 == null) {
            return null;
        }
        if (view instanceof qu1) {
            qu1Var = (qu1) view;
        }
        return qu1Var.a(a2);
    }

    public static void m(View view, int i) {
        ArrayList h = h(view);
        for (int i2 = 0; i2 < h.size(); i2++) {
            if (((u1) h.get(i2)).a() == i) {
                h.remove(i2);
                return;
            }
        }
    }

    public static void n(View view, u1 u1Var, String str, l2 l2Var) {
        if (l2Var == null && str == null) {
            m(view, u1Var.a());
            j(view, 0);
            return;
        }
        u1 u1Var2 = new u1(null, u1Var.b, str, l2Var, u1Var.c);
        j1 e2 = e(view);
        if (e2 == null) {
            e2 = new j1();
        }
        p(view, e2);
        m(view, u1Var2.a());
        h(view).add(u1Var2);
        j(view, 0);
    }

    public static void o(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            pc3.b(view, context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    public static void p(View view, j1 j1Var) {
        if (j1Var == null && (f(view) instanceof i1)) {
            j1Var = new j1();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(j1Var == null ? null : j1Var.b);
    }

    public static void q(View view, CharSequence charSequence) {
        new hc3(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).j(view, charSequence);
        ic3 ic3Var = f;
        if (charSequence == null) {
            ic3Var.h.remove(view);
            view.removeOnAttachStateChangeListener(ic3Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(ic3Var);
        } else {
            ic3Var.h.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(ic3Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(ic3Var);
            }
        }
    }

    public static void r(View view, tg3 tg3Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(tg3Var != null ? new xg3(tg3Var) : null);
            return;
        }
        PathInterpolator pathInterpolator = wg3.e;
        View.OnApplyWindowInsetsListener vg3Var = tg3Var != null ? new vg3(view, tg3Var) : null;
        view.setTag(R.id.tag_window_insets_animation_callback, vg3Var);
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(vg3Var);
        }
    }
}
