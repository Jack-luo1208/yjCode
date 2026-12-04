package io.github.expo.modules.v2.sharedobjects;

import defpackage.jv1;
import defpackage.kr2;
import defpackage.xp;
import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.modules.v2.ExpoContext;
import io.github.expo.modules.v2.SharedObject;
import io.github.expo.modules.v2.SharedRef;
import io.github.expo.modules.v2.binary.BinaryBufferExtensionKt;
import io.github.expo.modules.v2.binary.ModuleDescriptorEncoder;
import io.github.expo.modules.v2.cache.MultiKeyCache;
import io.github.expo.modules.v2.events.Event;
import io.github.expo.modules.v2.jni.ClassExtensionsKt;
import io.github.expo.modules.v2.jsi.JavaScriptRuntime;
import io.github.expo.modules.v2.loader.ExpoClassLoader;
import io.github.expo.modules.v2.modules.ModuleBuilder;
import io.github.expo.modules.v2.sharedobjects.SharedClassId;
import io.github.expo.modules.v2.sharedobjects.SharedObjectRegistry;
import io.github.expo.modules.v2.types.AnyType;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.nio.BufferOverflowException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u00015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\f*\u00020\f2\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0005H\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u0005H\u0007¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u0007H\u0007¢\u0006\u0004\b&\u0010\u0016JE\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020#0'¢\u0006\u0004\b\u0010\u0010)J\u001f\u0010,\u001a\u00020*2\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b+\u0010\tJ!\u0010.\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b-\u0010\u0019R*\u00100\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00170/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R$\u00103\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020*028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lio/github/expo/modules/v2/sharedobjects/SharedObjectRegistry;", "", "<init>", "()V", "Ljava/lang/Class;", "Lio/github/expo/modules/v2/SharedObject;", "sharedClass", "", "reserve", "(Ljava/lang/Class;)I", "", "jsName", "Lio/github/expo/modules/v2/modules/ModuleBuilder;", "definition", "", "reportsMemoryPressure", "register", "(Ljava/lang/String;Ljava/lang/Class;Lio/github/expo/modules/v2/modules/ModuleBuilder;Z)I", "classId", "sharedClassOf", "(I)Ljava/lang/Class;", "classDescriptorOf", "(I)Ljava/lang/String;", "Lio/github/expo/modules/v2/sharedobjects/SharedObjectRegistry$ClassEntry;", "entryFor", "(Ljava/lang/Class;)Lio/github/expo/modules/v2/sharedobjects/SharedObjectRegistry$ClassEntry;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "notRegistered", "(Ljava/lang/Class;)Ljava/lang/IllegalArgumentException;", "alsoDeclaringRefType", "(Lio/github/expo/modules/v2/modules/ModuleBuilder;Ljava/lang/Class;)Lio/github/expo/modules/v2/modules/ModuleBuilder;", "instance", "classIdOf", "(Lio/github/expo/modules/v2/SharedObject;)I", "", "release", "(Lio/github/expo/modules/v2/SharedObject;)V", "encodeClass", "Lkotlin/Function1;", "build", "(Ljava/lang/String;Ljava/lang/Class;ZLkotlin/jvm/functions/Function1;)I", "Lio/github/expo/modules/v2/sharedobjects/SharedClassId;", "classIdFor-t-OptiM$react_release", "classIdFor", "entryOrNull$react_release", "entryOrNull", "Lio/github/expo/modules/v2/cache/MultiKeyCache;", "classes", "Lio/github/expo/modules/v2/cache/MultiKeyCache;", "Ljava/util/concurrent/ConcurrentHashMap;", "reservedIds", "Ljava/util/concurrent/ConcurrentHashMap;", "ClassEntry", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SharedObjectRegistry {
    public static final SharedObjectRegistry INSTANCE;
    private static final MultiKeyCache<Class<?>, SharedClassId, ClassEntry> classes;
    private static final ConcurrentHashMap<Class<?>, SharedClassId> reservedIds;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lio/github/expo/modules/v2/sharedobjects/SharedObjectRegistry$ClassEntry;", "", "id", "Lio/github/expo/modules/v2/sharedobjects/SharedClassId;", "sharedClass", "Ljava/lang/Class;", "Lio/github/expo/modules/v2/SharedObject;", "jsName", "", "definition", "Lio/github/expo/modules/v2/modules/ModuleBuilder;", "reportsMemoryPressure", "", "<init>", "(ILjava/lang/Class;Ljava/lang/String;Lio/github/expo/modules/v2/modules/ModuleBuilder;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId-OgimwPA", "()I", "I", "getSharedClass", "()Ljava/lang/Class;", "getJsName", "()Ljava/lang/String;", "getDefinition", "()Lio/github/expo/modules/v2/modules/ModuleBuilder;", "getReportsMemoryPressure", "()Z", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ClassEntry {
        private final ModuleBuilder definition;
        private final int id;
        private final String jsName;
        private final boolean reportsMemoryPressure;
        private final Class<? extends SharedObject> sharedClass;

        private ClassEntry(int i, Class<? extends SharedObject> cls, String str, ModuleBuilder moduleBuilder, boolean z) {
            cls.getClass();
            str.getClass();
            moduleBuilder.getClass();
            this.id = i;
            this.sharedClass = cls;
            this.jsName = str;
            this.definition = moduleBuilder;
            this.reportsMemoryPressure = z;
        }

        public /* synthetic */ ClassEntry(int i, Class cls, String str, ModuleBuilder moduleBuilder, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, cls, str, moduleBuilder, z);
        }

        public final ModuleBuilder getDefinition() {
            return this.definition;
        }

        /* renamed from: getId-OgimwPA, reason: not valid java name and from getter */
        public final int getId() {
            return this.id;
        }

        public final String getJsName() {
            return this.jsName;
        }

        public final boolean getReportsMemoryPressure() {
            return this.reportsMemoryPressure;
        }

        public final Class<? extends SharedObject> getSharedClass() {
            return this.sharedClass;
        }
    }

    static {
        SharedObjectRegistry sharedObjectRegistry = new SharedObjectRegistry();
        INSTANCE = sharedObjectRegistry;
        classes = new MultiKeyCache<>();
        reservedIds = new ConcurrentHashMap<>();
        register$default(sharedObjectRegistry, "SharedRef", SharedRef.class, false, null, 8, null);
    }

    private SharedObjectRegistry() {
    }

    private final ModuleBuilder alsoDeclaringRefType(ModuleBuilder moduleBuilder, Class<? extends SharedObject> cls) {
        if (!SharedRef.class.isAssignableFrom(cls)) {
            return moduleBuilder;
        }
        ModuleBuilder.property$default(moduleBuilder, "nativeRefType", new AnyType(new TypeDescriptor.Simple(String.class, false), false, 2, null), false, null, null, false, 60, null);
        return moduleBuilder;
    }

    public static final String classDescriptorOf(int classId) {
        Class<?> sharedClassOf = sharedClassOf(classId);
        if (sharedClassOf != null) {
            return ClassExtensionsKt.getJniDescriptor(sharedClassOf);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int classIdOf(SharedObject instance) {
        ExpoContext context;
        instance.getClass();
        JavaScriptRuntime current = JavaScriptRuntime.INSTANCE.getCurrent();
        if (current != null && (context = current.getContext()) != null) {
            instance.bindContext$react_release(context);
        }
        return INSTANCE.entryFor(instance.getClass()).getId();
    }

    public static final String encodeClass(int classId) {
        ClassEntry key2 = classes.getKey2(SharedClassId.m184boximpl(SharedClassId.m185constructorimpl(classId)));
        if (key2 == null) {
            return null;
        }
        try {
            ModuleDescriptorEncoder.INSTANCE.m120encodeSharedClass18NA9x0(BinaryBufferExtensionKt.newSharedView$default(BinaryBuffer.INSTANCE, 0, 1, null), key2.getDefinition().getFunctions$react_release(), key2.getDefinition().getProperties$react_release(), key2.getDefinition().getEvents$react_release(), key2.getReportsMemoryPressure());
            return key2.getJsName();
        } catch (BufferOverflowException e) {
            throw new IllegalArgumentException(jv1.g("Shared object class '", key2.getJsName(), "' metadata does not fit in the fixed bridge buffer"), e);
        }
    }

    private final ClassEntry entryFor(Class<? extends SharedObject> sharedClass) {
        ClassEntry entryOrNull$react_release = entryOrNull$react_release(sharedClass);
        if (entryOrNull$react_release != null) {
            return entryOrNull$react_release;
        }
        throw notRegistered(sharedClass);
    }

    private final IllegalArgumentException notRegistered(Class<? extends SharedObject> sharedClass) {
        return new IllegalArgumentException(sharedClass.getName() + " is not annotated with @JS, so it declares no exports - annotate it, or describe it with SharedObjectRegistry.register(name, " + sharedClass.getSimpleName() + "::class.java) { ... } before anything names it");
    }

    public static final int register(String jsName, Class<? extends SharedObject> sharedClass, ModuleBuilder definition, boolean reportsMemoryPressure) {
        jsName.getClass();
        sharedClass.getClass();
        definition.getClass();
        MultiKeyCache<Class<?>, SharedClassId, ClassEntry> multiKeyCache = classes;
        ClassEntry key1 = multiKeyCache.getKey1(sharedClass);
        if (key1 != null) {
            return key1.getId();
        }
        INSTANCE.alsoDeclaringRefType(definition, sharedClass);
        ClassEntry classEntry = new ClassEntry(SharedClassId.m185constructorimpl(reserve(sharedClass)), sharedClass, jsName, definition, reportsMemoryPressure, null);
        multiKeyCache.put(sharedClass, SharedClassId.m184boximpl(classEntry.getId()), classEntry);
        reservedIds.remove(sharedClass);
        return classEntry.getId();
    }

    public static /* synthetic */ int register$default(SharedObjectRegistry sharedObjectRegistry, String str, Class cls, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            function1 = new kr2(0);
        }
        return sharedObjectRegistry.register(str, (Class<? extends SharedObject>) cls, z, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit register$lambda$4(ModuleBuilder moduleBuilder) {
        moduleBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final void release(SharedObject instance) {
        instance.getClass();
        ArrayList<Event<?>> arrayList = instance.events;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                ((Event) it.next()).detachAll$react_release();
            }
        }
        instance.sharedObjectDidRelease();
    }

    public static final int reserve(Class<? extends SharedObject> sharedClass) {
        sharedClass.getClass();
        ClassEntry key1 = classes.getKey1(sharedClass);
        if (key1 != null) {
            return key1.getId();
        }
        ConcurrentHashMap<Class<?>, SharedClassId> concurrentHashMap = reservedIds;
        final xp xpVar = new xp(29);
        return concurrentHashMap.computeIfAbsent(sharedClass, new Function() { // from class: jr2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                SharedClassId reserve$lambda$2;
                reserve$lambda$2 = SharedObjectRegistry.reserve$lambda$2(xp.this, obj);
                return reserve$lambda$2;
            }
        }).m191unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedClassId reserve$lambda$1(Class cls) {
        cls.getClass();
        return SharedClassId.m184boximpl(SharedClassId.INSTANCE.m192nextOgimwPA());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedClassId reserve$lambda$2(Function1 function1, Object obj) {
        return (SharedClassId) function1.invoke(obj);
    }

    public static final Class<?> sharedClassOf(int classId) {
        ClassEntry key2 = classes.getKey2(SharedClassId.m184boximpl(SharedClassId.m185constructorimpl(classId)));
        if (key2 != null) {
            return key2.getSharedClass();
        }
        return null;
    }

    /* renamed from: classIdFor-t-OptiM$react_release, reason: not valid java name */
    public final int m193classIdFortOptiM$react_release(Class<? extends SharedObject> sharedClass) {
        sharedClass.getClass();
        ClassEntry entryOrNull$react_release = entryOrNull$react_release(sharedClass);
        if (entryOrNull$react_release != null) {
            return entryOrNull$react_release.getId();
        }
        SharedClassId sharedClassId = reservedIds.get(sharedClass);
        if (sharedClassId != null) {
            return sharedClassId.m191unboximpl();
        }
        throw notRegistered(sharedClass);
    }

    public final ClassEntry entryOrNull$react_release(Class<? extends SharedObject> sharedClass) {
        sharedClass.getClass();
        MultiKeyCache<Class<?>, SharedClassId, ClassEntry> multiKeyCache = classes;
        ClassEntry key1 = multiKeyCache.getKey1(sharedClass);
        if (key1 != null) {
            return key1;
        }
        ExpoClassLoader.INSTANCE.loadAndInitializeClass(sharedClass);
        return multiKeyCache.getKey1(sharedClass);
    }

    public final int register(String jsName, Class<? extends SharedObject> sharedClass, boolean reportsMemoryPressure, Function1 build) {
        jsName.getClass();
        sharedClass.getClass();
        build.getClass();
        ModuleBuilder moduleBuilder = new ModuleBuilder();
        build.invoke(moduleBuilder);
        return register(jsName, sharedClass, moduleBuilder, reportsMemoryPressure);
    }
}
