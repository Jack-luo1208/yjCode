package defpackage;

import com.facebook.imagepipeline.memory.AshmemMemoryChunkPool;
import com.facebook.imagepipeline.memory.BufferMemoryChunkPool;
import com.facebook.imagepipeline.memory.NativeMemoryChunkPool;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fy1 {
    public final dy1 a;
    public final qz2 b;
    public final qz2 c;
    public final qz2 d;
    public final qz2 e;
    public jp0 f;
    public final qz2 g;
    public final qz2 h;

    public fy1(dy1 dy1Var) {
        this.a = dy1Var;
        final int i = 0;
        this.b = new qz2(new jr0(this) { // from class: ey1
            public final /* synthetic */ fy1 i;

            {
                this.i = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
             */
            @Override // defpackage.jr0
            public final Object invoke() {
                int i2 = i;
                fy1 fy1Var = this.i;
                switch (i2) {
                    case 0:
                        dy1 dy1Var2 = fy1Var.a;
                        String str = dy1Var2.i;
                        gy1 gy1Var = dy1Var2.a;
                        ms1 ms1Var = dy1Var2.b;
                        ls1 ls1Var = dy1Var2.d;
                        switch (str.hashCode()) {
                            case -1868884870:
                                if (str.equals("legacy_default_params")) {
                                    return new ek(ls1Var, new gy1(f10.a), ms1Var);
                                }
                                break;
                            case -1106578487:
                                if (str.equals("legacy")) {
                                    return new ek(ls1Var, gy1Var, ms1Var);
                                }
                                break;
                            case -404562712:
                                if (str.equals("experimental")) {
                                    return new vi1(dy1Var2.j, ms1.u());
                                }
                                break;
                            case -402149703:
                                if (str.equals("dummy_with_tracking")) {
                                    return new za0();
                                }
                                break;
                            case 95945896:
                                if (str.equals("dummy")) {
                                    return new ya0();
                                }
                                break;
                        }
                        return new ek(ls1Var, gy1Var, ms1Var);
                    case 1:
                        try {
                            Constructor constructor = BufferMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var3 = fy1Var.a;
                            Object newInstance = constructor.newInstance(dy1Var3.d, dy1Var3.e, dy1Var3.f);
                            newInstance.getClass();
                            return (yl1) newInstance;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                            return null;
                        }
                    case 2:
                        dy1 dy1Var4 = fy1Var.a;
                        return new oc0(dy1Var4.d, dy1Var4.c);
                    case 3:
                        try {
                            Constructor constructor2 = NativeMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var5 = fy1Var.a;
                            Object newInstance2 = constructor2.newInstance(dy1Var5.d, dy1Var5.e, dy1Var5.f);
                            newInstance2.getClass();
                            return (yl1) newInstance2;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                            return null;
                        }
                    case 4:
                        try {
                            Constructor constructor3 = AshmemMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var6 = fy1Var.a;
                            Object newInstance3 = constructor3.newInstance(dy1Var6.d, dy1Var6.e, dy1Var6.f);
                            newInstance3.getClass();
                            return (yl1) newInstance3;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused3) {
                            return null;
                        }
                    case BinaryTag.DOUBLE /* 5 */:
                        return new ky1((mt0) fy1Var.h.getValue());
                    default:
                        dy1 dy1Var7 = fy1Var.a;
                        return new mt0(dy1Var7.d, dy1Var7.g, dy1Var7.h);
                }
            }
        });
        final int i2 = 1;
        this.c = new qz2(new jr0(this) { // from class: ey1
            public final /* synthetic */ fy1 i;

            {
                this.i = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
             */
            @Override // defpackage.jr0
            public final Object invoke() {
                int i22 = i2;
                fy1 fy1Var = this.i;
                switch (i22) {
                    case 0:
                        dy1 dy1Var2 = fy1Var.a;
                        String str = dy1Var2.i;
                        gy1 gy1Var = dy1Var2.a;
                        ms1 ms1Var = dy1Var2.b;
                        ls1 ls1Var = dy1Var2.d;
                        switch (str.hashCode()) {
                            case -1868884870:
                                if (str.equals("legacy_default_params")) {
                                    return new ek(ls1Var, new gy1(f10.a), ms1Var);
                                }
                                break;
                            case -1106578487:
                                if (str.equals("legacy")) {
                                    return new ek(ls1Var, gy1Var, ms1Var);
                                }
                                break;
                            case -404562712:
                                if (str.equals("experimental")) {
                                    return new vi1(dy1Var2.j, ms1.u());
                                }
                                break;
                            case -402149703:
                                if (str.equals("dummy_with_tracking")) {
                                    return new za0();
                                }
                                break;
                            case 95945896:
                                if (str.equals("dummy")) {
                                    return new ya0();
                                }
                                break;
                        }
                        return new ek(ls1Var, gy1Var, ms1Var);
                    case 1:
                        try {
                            Constructor constructor = BufferMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var3 = fy1Var.a;
                            Object newInstance = constructor.newInstance(dy1Var3.d, dy1Var3.e, dy1Var3.f);
                            newInstance.getClass();
                            return (yl1) newInstance;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                            return null;
                        }
                    case 2:
                        dy1 dy1Var4 = fy1Var.a;
                        return new oc0(dy1Var4.d, dy1Var4.c);
                    case 3:
                        try {
                            Constructor constructor2 = NativeMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var5 = fy1Var.a;
                            Object newInstance2 = constructor2.newInstance(dy1Var5.d, dy1Var5.e, dy1Var5.f);
                            newInstance2.getClass();
                            return (yl1) newInstance2;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                            return null;
                        }
                    case 4:
                        try {
                            Constructor constructor3 = AshmemMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var6 = fy1Var.a;
                            Object newInstance3 = constructor3.newInstance(dy1Var6.d, dy1Var6.e, dy1Var6.f);
                            newInstance3.getClass();
                            return (yl1) newInstance3;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused3) {
                            return null;
                        }
                    case BinaryTag.DOUBLE /* 5 */:
                        return new ky1((mt0) fy1Var.h.getValue());
                    default:
                        dy1 dy1Var7 = fy1Var.a;
                        return new mt0(dy1Var7.d, dy1Var7.g, dy1Var7.h);
                }
            }
        });
        final int i3 = 2;
        new qz2(new jr0(this) { // from class: ey1
            public final /* synthetic */ fy1 i;

            {
                this.i = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
             */
            @Override // defpackage.jr0
            public final Object invoke() {
                int i22 = i3;
                fy1 fy1Var = this.i;
                switch (i22) {
                    case 0:
                        dy1 dy1Var2 = fy1Var.a;
                        String str = dy1Var2.i;
                        gy1 gy1Var = dy1Var2.a;
                        ms1 ms1Var = dy1Var2.b;
                        ls1 ls1Var = dy1Var2.d;
                        switch (str.hashCode()) {
                            case -1868884870:
                                if (str.equals("legacy_default_params")) {
                                    return new ek(ls1Var, new gy1(f10.a), ms1Var);
                                }
                                break;
                            case -1106578487:
                                if (str.equals("legacy")) {
                                    return new ek(ls1Var, gy1Var, ms1Var);
                                }
                                break;
                            case -404562712:
                                if (str.equals("experimental")) {
                                    return new vi1(dy1Var2.j, ms1.u());
                                }
                                break;
                            case -402149703:
                                if (str.equals("dummy_with_tracking")) {
                                    return new za0();
                                }
                                break;
                            case 95945896:
                                if (str.equals("dummy")) {
                                    return new ya0();
                                }
                                break;
                        }
                        return new ek(ls1Var, gy1Var, ms1Var);
                    case 1:
                        try {
                            Constructor constructor = BufferMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var3 = fy1Var.a;
                            Object newInstance = constructor.newInstance(dy1Var3.d, dy1Var3.e, dy1Var3.f);
                            newInstance.getClass();
                            return (yl1) newInstance;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                            return null;
                        }
                    case 2:
                        dy1 dy1Var4 = fy1Var.a;
                        return new oc0(dy1Var4.d, dy1Var4.c);
                    case 3:
                        try {
                            Constructor constructor2 = NativeMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var5 = fy1Var.a;
                            Object newInstance2 = constructor2.newInstance(dy1Var5.d, dy1Var5.e, dy1Var5.f);
                            newInstance2.getClass();
                            return (yl1) newInstance2;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                            return null;
                        }
                    case 4:
                        try {
                            Constructor constructor3 = AshmemMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var6 = fy1Var.a;
                            Object newInstance3 = constructor3.newInstance(dy1Var6.d, dy1Var6.e, dy1Var6.f);
                            newInstance3.getClass();
                            return (yl1) newInstance3;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused3) {
                            return null;
                        }
                    case BinaryTag.DOUBLE /* 5 */:
                        return new ky1((mt0) fy1Var.h.getValue());
                    default:
                        dy1 dy1Var7 = fy1Var.a;
                        return new mt0(dy1Var7.d, dy1Var7.g, dy1Var7.h);
                }
            }
        });
        final int i4 = 3;
        this.d = new qz2(new jr0(this) { // from class: ey1
            public final /* synthetic */ fy1 i;

            {
                this.i = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
             */
            @Override // defpackage.jr0
            public final Object invoke() {
                int i22 = i4;
                fy1 fy1Var = this.i;
                switch (i22) {
                    case 0:
                        dy1 dy1Var2 = fy1Var.a;
                        String str = dy1Var2.i;
                        gy1 gy1Var = dy1Var2.a;
                        ms1 ms1Var = dy1Var2.b;
                        ls1 ls1Var = dy1Var2.d;
                        switch (str.hashCode()) {
                            case -1868884870:
                                if (str.equals("legacy_default_params")) {
                                    return new ek(ls1Var, new gy1(f10.a), ms1Var);
                                }
                                break;
                            case -1106578487:
                                if (str.equals("legacy")) {
                                    return new ek(ls1Var, gy1Var, ms1Var);
                                }
                                break;
                            case -404562712:
                                if (str.equals("experimental")) {
                                    return new vi1(dy1Var2.j, ms1.u());
                                }
                                break;
                            case -402149703:
                                if (str.equals("dummy_with_tracking")) {
                                    return new za0();
                                }
                                break;
                            case 95945896:
                                if (str.equals("dummy")) {
                                    return new ya0();
                                }
                                break;
                        }
                        return new ek(ls1Var, gy1Var, ms1Var);
                    case 1:
                        try {
                            Constructor constructor = BufferMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var3 = fy1Var.a;
                            Object newInstance = constructor.newInstance(dy1Var3.d, dy1Var3.e, dy1Var3.f);
                            newInstance.getClass();
                            return (yl1) newInstance;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                            return null;
                        }
                    case 2:
                        dy1 dy1Var4 = fy1Var.a;
                        return new oc0(dy1Var4.d, dy1Var4.c);
                    case 3:
                        try {
                            Constructor constructor2 = NativeMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var5 = fy1Var.a;
                            Object newInstance2 = constructor2.newInstance(dy1Var5.d, dy1Var5.e, dy1Var5.f);
                            newInstance2.getClass();
                            return (yl1) newInstance2;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                            return null;
                        }
                    case 4:
                        try {
                            Constructor constructor3 = AshmemMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var6 = fy1Var.a;
                            Object newInstance3 = constructor3.newInstance(dy1Var6.d, dy1Var6.e, dy1Var6.f);
                            newInstance3.getClass();
                            return (yl1) newInstance3;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused3) {
                            return null;
                        }
                    case BinaryTag.DOUBLE /* 5 */:
                        return new ky1((mt0) fy1Var.h.getValue());
                    default:
                        dy1 dy1Var7 = fy1Var.a;
                        return new mt0(dy1Var7.d, dy1Var7.g, dy1Var7.h);
                }
            }
        });
        final int i5 = 4;
        this.e = new qz2(new jr0(this) { // from class: ey1
            public final /* synthetic */ fy1 i;

            {
                this.i = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
             */
            @Override // defpackage.jr0
            public final Object invoke() {
                int i22 = i5;
                fy1 fy1Var = this.i;
                switch (i22) {
                    case 0:
                        dy1 dy1Var2 = fy1Var.a;
                        String str = dy1Var2.i;
                        gy1 gy1Var = dy1Var2.a;
                        ms1 ms1Var = dy1Var2.b;
                        ls1 ls1Var = dy1Var2.d;
                        switch (str.hashCode()) {
                            case -1868884870:
                                if (str.equals("legacy_default_params")) {
                                    return new ek(ls1Var, new gy1(f10.a), ms1Var);
                                }
                                break;
                            case -1106578487:
                                if (str.equals("legacy")) {
                                    return new ek(ls1Var, gy1Var, ms1Var);
                                }
                                break;
                            case -404562712:
                                if (str.equals("experimental")) {
                                    return new vi1(dy1Var2.j, ms1.u());
                                }
                                break;
                            case -402149703:
                                if (str.equals("dummy_with_tracking")) {
                                    return new za0();
                                }
                                break;
                            case 95945896:
                                if (str.equals("dummy")) {
                                    return new ya0();
                                }
                                break;
                        }
                        return new ek(ls1Var, gy1Var, ms1Var);
                    case 1:
                        try {
                            Constructor constructor = BufferMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var3 = fy1Var.a;
                            Object newInstance = constructor.newInstance(dy1Var3.d, dy1Var3.e, dy1Var3.f);
                            newInstance.getClass();
                            return (yl1) newInstance;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                            return null;
                        }
                    case 2:
                        dy1 dy1Var4 = fy1Var.a;
                        return new oc0(dy1Var4.d, dy1Var4.c);
                    case 3:
                        try {
                            Constructor constructor2 = NativeMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var5 = fy1Var.a;
                            Object newInstance2 = constructor2.newInstance(dy1Var5.d, dy1Var5.e, dy1Var5.f);
                            newInstance2.getClass();
                            return (yl1) newInstance2;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                            return null;
                        }
                    case 4:
                        try {
                            Constructor constructor3 = AshmemMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var6 = fy1Var.a;
                            Object newInstance3 = constructor3.newInstance(dy1Var6.d, dy1Var6.e, dy1Var6.f);
                            newInstance3.getClass();
                            return (yl1) newInstance3;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused3) {
                            return null;
                        }
                    case BinaryTag.DOUBLE /* 5 */:
                        return new ky1((mt0) fy1Var.h.getValue());
                    default:
                        dy1 dy1Var7 = fy1Var.a;
                        return new mt0(dy1Var7.d, dy1Var7.g, dy1Var7.h);
                }
            }
        });
        final int i6 = 5;
        this.g = new qz2(new jr0(this) { // from class: ey1
            public final /* synthetic */ fy1 i;

            {
                this.i = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
             */
            @Override // defpackage.jr0
            public final Object invoke() {
                int i22 = i6;
                fy1 fy1Var = this.i;
                switch (i22) {
                    case 0:
                        dy1 dy1Var2 = fy1Var.a;
                        String str = dy1Var2.i;
                        gy1 gy1Var = dy1Var2.a;
                        ms1 ms1Var = dy1Var2.b;
                        ls1 ls1Var = dy1Var2.d;
                        switch (str.hashCode()) {
                            case -1868884870:
                                if (str.equals("legacy_default_params")) {
                                    return new ek(ls1Var, new gy1(f10.a), ms1Var);
                                }
                                break;
                            case -1106578487:
                                if (str.equals("legacy")) {
                                    return new ek(ls1Var, gy1Var, ms1Var);
                                }
                                break;
                            case -404562712:
                                if (str.equals("experimental")) {
                                    return new vi1(dy1Var2.j, ms1.u());
                                }
                                break;
                            case -402149703:
                                if (str.equals("dummy_with_tracking")) {
                                    return new za0();
                                }
                                break;
                            case 95945896:
                                if (str.equals("dummy")) {
                                    return new ya0();
                                }
                                break;
                        }
                        return new ek(ls1Var, gy1Var, ms1Var);
                    case 1:
                        try {
                            Constructor constructor = BufferMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var3 = fy1Var.a;
                            Object newInstance = constructor.newInstance(dy1Var3.d, dy1Var3.e, dy1Var3.f);
                            newInstance.getClass();
                            return (yl1) newInstance;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                            return null;
                        }
                    case 2:
                        dy1 dy1Var4 = fy1Var.a;
                        return new oc0(dy1Var4.d, dy1Var4.c);
                    case 3:
                        try {
                            Constructor constructor2 = NativeMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var5 = fy1Var.a;
                            Object newInstance2 = constructor2.newInstance(dy1Var5.d, dy1Var5.e, dy1Var5.f);
                            newInstance2.getClass();
                            return (yl1) newInstance2;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                            return null;
                        }
                    case 4:
                        try {
                            Constructor constructor3 = AshmemMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var6 = fy1Var.a;
                            Object newInstance3 = constructor3.newInstance(dy1Var6.d, dy1Var6.e, dy1Var6.f);
                            newInstance3.getClass();
                            return (yl1) newInstance3;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused3) {
                            return null;
                        }
                    case BinaryTag.DOUBLE /* 5 */:
                        return new ky1((mt0) fy1Var.h.getValue());
                    default:
                        dy1 dy1Var7 = fy1Var.a;
                        return new mt0(dy1Var7.d, dy1Var7.g, dy1Var7.h);
                }
            }
        });
        final int i7 = 6;
        this.h = new qz2(new jr0(this) { // from class: ey1
            public final /* synthetic */ fy1 i;

            {
                this.i = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
             */
            @Override // defpackage.jr0
            public final Object invoke() {
                int i22 = i7;
                fy1 fy1Var = this.i;
                switch (i22) {
                    case 0:
                        dy1 dy1Var2 = fy1Var.a;
                        String str = dy1Var2.i;
                        gy1 gy1Var = dy1Var2.a;
                        ms1 ms1Var = dy1Var2.b;
                        ls1 ls1Var = dy1Var2.d;
                        switch (str.hashCode()) {
                            case -1868884870:
                                if (str.equals("legacy_default_params")) {
                                    return new ek(ls1Var, new gy1(f10.a), ms1Var);
                                }
                                break;
                            case -1106578487:
                                if (str.equals("legacy")) {
                                    return new ek(ls1Var, gy1Var, ms1Var);
                                }
                                break;
                            case -404562712:
                                if (str.equals("experimental")) {
                                    return new vi1(dy1Var2.j, ms1.u());
                                }
                                break;
                            case -402149703:
                                if (str.equals("dummy_with_tracking")) {
                                    return new za0();
                                }
                                break;
                            case 95945896:
                                if (str.equals("dummy")) {
                                    return new ya0();
                                }
                                break;
                        }
                        return new ek(ls1Var, gy1Var, ms1Var);
                    case 1:
                        try {
                            Constructor constructor = BufferMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var3 = fy1Var.a;
                            Object newInstance = constructor.newInstance(dy1Var3.d, dy1Var3.e, dy1Var3.f);
                            newInstance.getClass();
                            return (yl1) newInstance;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                            return null;
                        }
                    case 2:
                        dy1 dy1Var4 = fy1Var.a;
                        return new oc0(dy1Var4.d, dy1Var4.c);
                    case 3:
                        try {
                            Constructor constructor2 = NativeMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var5 = fy1Var.a;
                            Object newInstance2 = constructor2.newInstance(dy1Var5.d, dy1Var5.e, dy1Var5.f);
                            newInstance2.getClass();
                            return (yl1) newInstance2;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                            return null;
                        }
                    case 4:
                        try {
                            Constructor constructor3 = AshmemMemoryChunkPool.class.getConstructor(dm1.class, gy1.class, hy1.class);
                            dy1 dy1Var6 = fy1Var.a;
                            Object newInstance3 = constructor3.newInstance(dy1Var6.d, dy1Var6.e, dy1Var6.f);
                            newInstance3.getClass();
                            return (yl1) newInstance3;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused3) {
                            return null;
                        }
                    case BinaryTag.DOUBLE /* 5 */:
                        return new ky1((mt0) fy1Var.h.getValue());
                    default:
                        dy1 dy1Var7 = fy1Var.a;
                        return new mt0(dy1Var7.d, dy1Var7.g, dy1Var7.h);
                }
            }
        });
    }

    public final yh a() {
        return (yh) this.b.getValue();
    }

    public final jp0 b(int i) {
        yl1 yl1Var;
        jp0 jp0Var = this.f;
        if (jp0Var != null) {
            return jp0Var;
        }
        if (i == 0) {
            yl1Var = (yl1) this.d.getValue();
        } else if (i == 1) {
            yl1Var = (yl1) this.c.getValue();
        } else {
            if (i != 2) {
                ya.i("Invalid MemoryChunkType");
                return null;
            }
            yl1Var = (yl1) this.e.getValue();
        }
        if (yl1Var == null) {
            ya.f(jv1.d(i, "failed to get pool for chunk type: "));
            return null;
        }
        jp0 jp0Var2 = new jp0(yl1Var, (ky1) this.g.getValue());
        this.f = jp0Var2;
        return jp0Var2;
    }
}
