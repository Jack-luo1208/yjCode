function requireCachedNativeComponent(arg0, arg1) {
  const combined = "" + arg0 + "_" + arg1;
  const value = closure_5.get(combined);
  const obj = closure_5;
  if (value) {
    return value;
  } else {
    let combined1;
    closure_0 = arg0;
    closure_1 = arg1;
    const _globalThis = globalThis;
    let str;
    if (expo != null) {
      str = expo.__expo_app_identifier__;
    }
    if (str > null) {
      str = "";
    }
    let str2 = "";
    if (str) {
      const _HermesInternal = HermesInternal;
      str2 = "_" + str;
    }
    const _HermesInternal2 = HermesInternal;
    if (arg1) {
      combined1 = concat(arg0, "_", arg1, str2);
    } else {
      combined1 = concat(arg0, str2);
    }
    closure_2 = combined1;
    const NativeComponentRegistry = closure_2.NativeComponentRegistry;
    const value1 = NativeComponentRegistry.get(combined1, function() { /* body not rendered: F8516 */ });
    const result = obj.set(combined, value1);
    return value1;
  }
}
