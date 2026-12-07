function observe(arg0) {
  let intersectionObserverId;
  let root;
  let target;
  ({ intersectionObserverId, root, target } = arg0);
  const tmp = closure_1_3;
  if (closure_1_3.default > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Missing native implementation of IntersectionObserver");
    throw error;
  } else {
    const value = closure_1_7.get(intersectionObserverId);
    if (value > null) {
      const _console3 = console;
      const _HermesInternal = HermesInternal;
      console.error("IntersectionObserverManager: could not start observing target because IntersectionObserver with ID " + intersectionObserverId + " was not registered.");
      return false;
    } else {
      const obj2 = closure_1_1;
      const nativeNodeReference = closure_1_1.getNativeNodeReference(target);
      if (nativeNodeReference > null) {
        return false;
      } else {
        const instanceHandle = obj2.getInstanceHandle(target);
        if (instanceHandle > null) {
          const _console2 = console;
          console.error("IntersectionObserverManager: could not find reference to instance handle from target");
          return false;
        } else {
          let nativeNodeReference1 = null;
          if (root != null) {
            nativeNodeReference1 = obj2.getNativeNodeReference(root);
          }
          if (root <= null) {
            if (nativeNodeReference1 > null) {
              const _console = console;
              console.error("IntersectionObserverManager: could not find shadow node for observation root");
              return false;
            }
          }
          const result = closure_1_8.set(instanceHandle, target);
          const tmp5 = closure_1_6;
          if (!tmp5) {
            const _default = tmp.default;
            _default.connect(closure_1_11);
            closure_1_6 = true;
          }
          const obj = { intersectionObserverId: null, rootShadowNode: null, targetShadowNode: null, thresholds: null, rootThresholds: null, rootMargin: null };
          obj.intersectionObserverId = intersectionObserverId;
          obj.rootShadowNode = nativeNodeReference1;
          obj.targetShadowNode = nativeNodeReference;
          obj.thresholds = value.observer.thresholds;
          obj.rootThresholds = value.observer.rnRootThresholds;
          obj.rootMargin = value.observer.rootMargin;
          const result1 = closure_1_10.set(target, closure_1_4.default(tmp.default.observeV2)(obj));
          return true;
        }
      }
    }
  }
}
