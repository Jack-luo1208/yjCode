package com.swmansion.reanimated.css;

import android.view.View;
import android.view.ViewTreeObserver;
import defpackage.jr0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R0\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0015j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/swmansion/reanimated/css/CSSPlatformTransitionReconciler;", "", "Lkotlin/Function0;", "", "beforeDraw", "<init>", "(Ljr0;)V", "Landroid/view/ViewTreeObserver;", "observer", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "listener", "", "retire", "(Landroid/view/ViewTreeObserver;Landroid/view/ViewTreeObserver$OnPreDrawListener;)V", "Landroid/view/View;", "view", "track", "(Landroid/view/View;)V", "invalidate", "()V", "Ljr0;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "tracked", "Ljava/util/HashMap;", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CSSPlatformTransitionReconciler {
    private final jr0 beforeDraw;
    private final HashMap<ViewTreeObserver, ViewTreeObserver.OnPreDrawListener> tracked;

    public CSSPlatformTransitionReconciler(jr0 jr0Var) {
        jr0Var.getClass();
        this.beforeDraw = jr0Var;
        this.tracked = new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retire(ViewTreeObserver observer, ViewTreeObserver.OnPreDrawListener listener) {
        if (observer.isAlive()) {
            observer.removeOnPreDrawListener(listener);
        }
        this.tracked.remove(observer);
    }

    private static final boolean track$lambda$0(ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.getClass();
        return !viewTreeObserver.isAlive();
    }

    public final void invalidate() {
        for (Map.Entry<ViewTreeObserver, ViewTreeObserver.OnPreDrawListener> entry : this.tracked.entrySet()) {
            ViewTreeObserver key = entry.getKey();
            ViewTreeObserver.OnPreDrawListener value = entry.getValue();
            if (key.isAlive()) {
                key.removeOnPreDrawListener(value);
            }
        }
        this.tracked.clear();
    }

    public final void track(View view) {
        view.getClass();
        Set<ViewTreeObserver> keySet = this.tracked.keySet();
        keySet.getClass();
        Iterator<T> it = keySet.iterator();
        while (it.hasNext()) {
            if (track$lambda$0((ViewTreeObserver) it.next())) {
                it.remove();
            }
        }
        if (view.isAttachedToWindow()) {
            final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (!viewTreeObserver.isAlive() || this.tracked.containsKey(viewTreeObserver)) {
                return;
            }
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.swmansion.reanimated.css.CSSPlatformTransitionReconciler$track$listener$1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    jr0 jr0Var;
                    jr0Var = CSSPlatformTransitionReconciler.this.beforeDraw;
                    if (((Boolean) jr0Var.invoke()).booleanValue()) {
                        return true;
                    }
                    CSSPlatformTransitionReconciler cSSPlatformTransitionReconciler = CSSPlatformTransitionReconciler.this;
                    ViewTreeObserver viewTreeObserver2 = viewTreeObserver;
                    viewTreeObserver2.getClass();
                    cSSPlatformTransitionReconciler.retire(viewTreeObserver2, this);
                    return true;
                }
            };
            this.tracked.put(viewTreeObserver, onPreDrawListener);
            viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
        }
    }
}
