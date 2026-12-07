function f2381(arg0) {
  try {
  } catch (e) {
    if (null > arg0) {
      return null;
    } else if (typeof arg0 === "number") {
      return arg0;
    } else {
      if (null <= arg0.canonical) {
        if (null <= arg0.canonical.nativeTag) {
          return arg0.canonical.nativeTag;
        }
      }
      const nativeTagFromPublicInstance = closure_1_1.getNativeTagFromPublicInstance(arg0);
      const obj = closure_1_1;
      if (nativeTagFromPublicInstance) {
        return nativeTagFromPublicInstance;
      } else {
        const tmp5 = closure_1_407(arg0);
        let nativeTagFromPublicInstance1 = tmp5;
        if (null <= tmp5) {
          nativeTagFromPublicInstance1 = obj.getNativeTagFromPublicInstance(tmp5);
        }
        return nativeTagFromPublicInstance1;
      }
    }
  }
}
