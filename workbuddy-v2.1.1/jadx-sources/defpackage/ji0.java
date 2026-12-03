package defpackage;

import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class ji0 implements Function1 {
    public final /* synthetic */ int h;
    public final Object i;
    public final Serializable j;
    public final Object k;

    public /* synthetic */ ji0(Object obj, Serializable serializable, Object obj2, int i) {
        this.h = i;
        this.i = obj;
        this.j = serializable;
        this.k = obj2;
    }

    public static /* synthetic */ void c(int i) {
        String str = (i == 3 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 3 || i == 4) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "map";
        } else if (i == 2) {
            objArr[0] = "compute";
        } else if (i == 3 || i == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 3) {
            objArr[1] = "recursionDetected";
        } else if (i != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[1] = "raceCondition";
        }
        if (i != 3 && i != 4) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 3 && i != 4) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public AssertionError d(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Inconsistent key detected. " + rh1.i + " is expected, was: " + obj2 + ", most probably race condition detected on input " + obj + " under " + ((sh1) this.i));
        sh1.e(assertionError);
        return assertionError;
    }

    public AssertionError g(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + ((sh1) this.i));
        sh1.e(assertionError);
        return assertionError;
    }

    public AssertionError h(Object obj, Throwable th) {
        AssertionError assertionError = new AssertionError("Unable to remove " + obj + " under " + ((sh1) this.i), th);
        sh1.e(assertionError);
        return assertionError;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        AssertionError h;
        int i = this.h;
        Object obj2 = this.k;
        Serializable serializable = this.j;
        Object obj3 = this.i;
        switch (i) {
            case 0:
                ((vd2) obj3).d();
                String str = (String) serializable;
                if (str != null) {
                    tw2 tw2Var = (tw2) obj2;
                    tw2Var.getClass();
                    ((ConcurrentHashMap) tw2Var.i).remove(str);
                }
                return Unit.INSTANCE;
            default:
                Object obj4 = fr0.p;
                sh1 sh1Var = (sh1) obj3;
                nb0 nb0Var = sh1Var.b;
                js2 js2Var = sh1Var.a;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) serializable;
                Object obj5 = concurrentHashMap.get(obj);
                AssertionError assertionError = null;
                rh1 rh1Var = rh1.i;
                if (obj5 != null && obj5 != rh1Var) {
                    fr0.N(obj5);
                    if (obj5 == obj4) {
                        return null;
                    }
                    return obj5;
                }
                js2Var.lock();
                try {
                    Object obj6 = concurrentHashMap.get(obj);
                    rh1 rh1Var2 = rh1.j;
                    if (obj6 == rh1Var) {
                        xi d = sh1Var.d("", obj);
                        if (d == null) {
                            c(3);
                            throw null;
                        }
                        if (!d.i) {
                            obj6 = d.j;
                            return obj6;
                        }
                        obj6 = rh1Var2;
                    }
                    if (obj6 == rh1Var2) {
                        xi d2 = sh1Var.d("", obj);
                        if (d2 == null) {
                            c(3);
                            throw null;
                        }
                        if (!d2.i) {
                            obj6 = d2.j;
                            return obj6;
                        }
                    }
                    if (obj6 != null) {
                        fr0.N(obj6);
                        if (obj6 == obj4) {
                            obj6 = null;
                        }
                    } else {
                        try {
                            concurrentHashMap.put(obj, rh1Var);
                            obj6 = ((Function1) obj2).invoke(obj);
                            if (obj6 != null) {
                                obj4 = obj6;
                            }
                            Object put = concurrentHashMap.put(obj, obj4);
                            if (put != rh1Var) {
                                assertionError = g(obj, put);
                                throw assertionError;
                            }
                        } catch (Throwable th) {
                            if (tx2.L(th)) {
                                try {
                                    Object remove = concurrentHashMap.remove(obj);
                                    if (remove != rh1Var) {
                                        throw d(obj, remove);
                                    }
                                    throw th;
                                } finally {
                                }
                            }
                            if (th == assertionError) {
                                try {
                                    concurrentHashMap.remove(obj);
                                    nb0Var.getClass();
                                    throw th;
                                } finally {
                                }
                            }
                            Object put2 = concurrentHashMap.put(obj, new vi3(th));
                            if (put2 != rh1Var) {
                                throw g(obj, put2);
                            }
                            nb0Var.getClass();
                            throw th;
                        }
                    }
                    return obj6;
                } finally {
                    js2Var.unlock();
                }
        }
    }
}
