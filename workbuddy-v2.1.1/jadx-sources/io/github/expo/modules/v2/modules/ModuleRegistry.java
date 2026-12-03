package io.github.expo.modules.v2.modules;

import defpackage.jv1;
import defpackage.us;
import defpackage.ws;
import defpackage.ya;
import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.modules.v2.ExpoContext;
import io.github.expo.modules.v2.Module;
import io.github.expo.modules.v2.binary.BinaryBufferExtensionKt;
import io.github.expo.modules.v2.binary.ModuleDescriptorEncoder;
import io.github.expo.modules.v2.core.ExpoModulesV2;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002('B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0018J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\t\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u001d*\u00020\b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0000¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R0\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020$0#j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020$`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010&¨\u0006)"}, d2 = {"Lio/github/expo/modules/v2/modules/ModuleRegistry;", "", "Lio/github/expo/modules/v2/ExpoContext;", "context", "<init>", "(Lio/github/expo/modules/v2/ExpoContext;)V", "", "name", "Lio/github/expo/modules/v2/Module;", "module", "Lio/github/expo/modules/v2/modules/ModuleBuilder;", "definition", "", "add", "(Ljava/lang/String;Lio/github/expo/modules/v2/Module;Lio/github/expo/modules/v2/modules/ModuleBuilder;)V", "encodeModule", "(Ljava/lang/String;)Ljava/lang/Object;", "", "encodeModuleNames", "()I", "Lkotlin/Function1;", "build", "register", "(Ljava/lang/String;Lio/github/expo/modules/v2/Module;Lkotlin/jvm/functions/Function1;)V", "(Lio/github/expo/modules/v2/Module;)V", "", "modules$react_release", "()Ljava/util/List;", "modules", "T", "Ljava/lang/Class;", "type", "module$react_release", "(Ljava/lang/Class;)Lio/github/expo/modules/v2/Module;", "Lio/github/expo/modules/v2/ExpoContext;", "Ljava/util/LinkedHashMap;", "Lio/github/expo/modules/v2/modules/ModuleRegistry$Entry;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "Companion", "Entry", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ModuleRegistry {
    private final ExpoContext context;
    private final LinkedHashMap<String, Entry> modules;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lio/github/expo/modules/v2/modules/ModuleRegistry$Entry;", "", "module", "Lio/github/expo/modules/v2/Module;", "functions", "", "Lio/github/expo/modules/v2/modules/ModuleFunctionDefinition;", "properties", "Lio/github/expo/modules/v2/modules/ModulePropertyDefinition;", "sharedClasses", "Lio/github/expo/modules/v2/modules/ModuleSharedClassDefinition;", "events", "Lio/github/expo/modules/v2/modules/ModuleEventDefinition;", "<init>", "(Lio/github/expo/modules/v2/Module;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getModule", "()Lio/github/expo/modules/v2/Module;", "getFunctions", "()Ljava/util/List;", "getProperties", "getSharedClasses", "getEvents", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Entry {
        private final List<ModuleEventDefinition> events;
        private final List<ModuleFunctionDefinition> functions;
        private final Module module;
        private final List<ModulePropertyDefinition> properties;
        private final List<ModuleSharedClassDefinition> sharedClasses;

        public Entry(Module module, List<ModuleFunctionDefinition> list, List<ModulePropertyDefinition> list2, List<ModuleSharedClassDefinition> list3, List<ModuleEventDefinition> list4) {
            module.getClass();
            list.getClass();
            list2.getClass();
            list3.getClass();
            list4.getClass();
            this.module = module;
            this.functions = list;
            this.properties = list2;
            this.sharedClasses = list3;
            this.events = list4;
        }

        public final List<ModuleEventDefinition> getEvents() {
            return this.events;
        }

        public final List<ModuleFunctionDefinition> getFunctions() {
            return this.functions;
        }

        public final Module getModule() {
            return this.module;
        }

        public final List<ModulePropertyDefinition> getProperties() {
            return this.properties;
        }

        public final List<ModuleSharedClassDefinition> getSharedClasses() {
            return this.sharedClasses;
        }
    }

    static {
        ExpoModulesV2.INSTANCE.load();
    }

    public ModuleRegistry(ExpoContext expoContext) {
        expoContext.getClass();
        this.context = expoContext;
        this.modules = new LinkedHashMap<>();
    }

    private final void add(String name, Module module, ModuleBuilder definition) {
        synchronized (this.modules) {
            if (this.modules.containsKey(name)) {
                throw new IllegalArgumentException(("Module '" + name + "' is already registered").toString());
            }
            module.bindContext$react_release(this.context);
            this.modules.put(name, new Entry(module, definition.getFunctions$react_release(), definition.getProperties$react_release(), definition.getSharedClasses$react_release(), definition.getEvents$react_release()));
        }
    }

    private final Object encodeModule(String name) {
        Entry entry;
        synchronized (this.modules) {
            entry = this.modules.get(name);
        }
        if (entry == null) {
            return null;
        }
        try {
            ModuleDescriptorEncoder.INSTANCE.m119encode18NA9x0(BinaryBufferExtensionKt.newSharedView$default(BinaryBuffer.INSTANCE, 0, 1, null), entry.getFunctions(), entry.getProperties(), entry.getSharedClasses(), entry.getEvents());
            return entry.getModule();
        } catch (BufferOverflowException e) {
            throw new IllegalArgumentException(jv1.g("Module '", name, "' registration metadata does not fit in the fixed bridge buffer"), e);
        }
    }

    private final int encodeModuleNames() {
        List G0;
        ByteBuffer newSharedView$default = BinaryBufferExtensionKt.newSharedView$default(BinaryBuffer.INSTANCE, 0, 1, null);
        try {
            synchronized (this.modules) {
                Set<String> keySet = this.modules.keySet();
                keySet.getClass();
                G0 = us.G0(keySet);
            }
            BinaryBuffer.m63putStringCollectionWPjWIpM(newSharedView$default, G0);
            return BinaryBuffer.m36getPositionimpl(newSharedView$default);
        } catch (BufferOverflowException e) {
            throw new IllegalArgumentException("The registered module names do not fit in the fixed bridge buffer", e);
        }
    }

    public final <T extends Module> T module$react_release(Class<T> type) {
        Object obj;
        Module module;
        type.getClass();
        synchronized (this.modules) {
            try {
                Collection<Entry> values = this.modules.values();
                values.getClass();
                Iterator<T> it = values.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (type.isInstance(((Entry) obj).getModule())) {
                        break;
                    }
                }
                Entry entry = (Entry) obj;
                module = entry != null ? entry.getModule() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (module != null) {
            return type.cast(module);
        }
        return null;
    }

    public final List<Module> modules$react_release() {
        ArrayList arrayList;
        synchronized (this.modules) {
            Collection<Entry> values = this.modules.values();
            values.getClass();
            arrayList = new ArrayList(ws.T(values));
            Iterator<T> it = values.iterator();
            while (it.hasNext()) {
                arrayList.add(((Entry) it.next()).getModule());
            }
        }
        return arrayList;
    }

    public final void register(Module module) {
        module.getClass();
        ModuleBuilder moduleBuilder = new ModuleBuilder();
        String define$ExpoModulesV2 = module.define$ExpoModulesV2(moduleBuilder);
        if (define$ExpoModulesV2 != null) {
            add(define$ExpoModulesV2, module, moduleBuilder);
        } else {
            ya.f(module.getClass().getName().concat(" is not annotated with @JS, so it declares no exports — annotate it, or register it with register(name, module) { ... }"));
        }
    }

    public final void register(String name, Module module, Function1 build) {
        name.getClass();
        module.getClass();
        build.getClass();
        ModuleBuilder moduleBuilder = new ModuleBuilder();
        build.invoke(moduleBuilder);
        add(name, module, moduleBuilder);
    }
}
