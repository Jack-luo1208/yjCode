function f11098() {
  const obj = closure_1_0;
  const tmp = closure_4_2;
  let isPublicInstanceResult = closure_4_2.isPublicInstance(closure_1_0);
  if (!isPublicInstanceResult) {
    let nativeScrollRef;
    const isPublicInstance = tmp.isPublicInstance;
    if (obj != null) {
      const getNativeScrollRef = obj.getNativeScrollRef;
      if (getNativeScrollRef != null) {
        nativeScrollRef = getNativeScrollRef();
      }
    }
    isPublicInstanceResult = isPublicInstance(nativeScrollRef);
  }
  if (!isPublicInstanceResult) {
    let nativeScrollRef2;
    const isPublicInstance2 = tmp.isPublicInstance;
    if (obj != null) {
      const getScrollResponder = obj.getScrollResponder;
      if (getScrollResponder != null) {
        const scrollResponder = getScrollResponder();
        if (scrollResponder != null) {
          const getNativeScrollRef2 = scrollResponder.getNativeScrollRef;
          if (getNativeScrollRef2 != null) {
            nativeScrollRef2 = getNativeScrollRef2();
          }
        }
      }
    }
    isPublicInstanceResult = isPublicInstance2(nativeScrollRef2);
  }
  const obj2 = closure_2_5;
  if (closure_2_5.__isNative) {
    if (isPublicInstanceResult) {
      if (!closure_4_6.cxxNativeAnimatedEnabled()) {
        closure_2_1();
      }
    }
  } else {
    const _default = closure_4_8.default;
    if (_default.isNativeDriverForced()) {
      closure_4_5.default("animated-force-native-driver-js-update", "Animated: Expected the animation node to use the native driver when the native driver is forced.");
    } else {
      if (typeof obj === "object") {
        let setNativeProps;
        if (obj != null) {
          setNativeProps = obj.setNativeProps;
        }
        if (typeof setNativeProps === "function") {
          if (isPublicInstanceResult) {
            if (closure_4_6.shouldUseSetNativePropsInFabric()) {
              obj.setNativeProps(obj2.__getAnimatedValue());
              const tmp13 = closure_2_3;
              if (closure_2_3.current <= null) {
                const _clearTimeout = clearTimeout;
                clearTimeout(tmp13.current);
              }
              const _setTimeout = setTimeout;
              tmp13.current = setTimeout(() => { /* body not rendered: F11263 */ }, 48);
            } else {
              return closure_2_1();
            }
          } else {
            return obj.setNativeProps(obj2.__getAnimatedValue());
          }
        }
      }
      return closure_2_1();
    }
  }
}
