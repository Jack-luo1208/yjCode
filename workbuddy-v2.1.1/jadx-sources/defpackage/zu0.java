package defpackage;

import android.util.SparseArray;
import com.facebook.react.bridge.ReactContext;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zu0 {
    public static final WeakHashMap e = new WeakHashMap();
    public final CopyOnWriteArraySet a;
    public final CopyOnWriteArraySet b;
    public final ConcurrentHashMap c;
    public final SparseArray d;

    public zu0(ReactContext reactContext) {
        new WeakReference(reactContext);
        this.a = new CopyOnWriteArraySet();
        new AtomicInteger(0);
        this.b = new CopyOnWriteArraySet();
        this.c = new ConcurrentHashMap();
        this.d = new SparseArray();
    }

    public final synchronized void a(av0 av0Var) {
        this.a.add(av0Var);
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            av0Var.onHeadlessJsTaskStart(((Number) it.next()).intValue());
        }
    }
}
