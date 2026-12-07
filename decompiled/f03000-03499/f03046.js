function observe(arg0) {
  let resizeObserverId;
  let target;
  try {
    ({ resizeObserverId, target } = arg0);
  } catch (e) {
    const tmp3 = closure_1_3;
    if (closure_1_3.default > null) {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("Missing native implementation of ResizeObserver");
      throw error;
    } else if (closure_1_6.get(resizeObserverId) > null) {
      const _console2 = console;
      const _HermesInternal = HermesInternal;
      console.error("ResizeObserverManager: could not start observing target because ResizeObserver with ID " + resizeObserverId + " was not registered.");
      return false;
    } else {
      const nativeNodeReference = closure_1_1.getNativeNodeReference(target);
      const obj2 = closure_1_1;
      if (nativeNodeReference > null) {
        return false;
      } else {
        const instanceHandle = obj2.getInstanceHandle(target);
        if (instanceHandle > null) {
          const _console = console;
          console.error("ResizeObserverManager: could not find reference to instance handle from target");
          return false;
        } else {
          const result = closure_1_7.set(instanceHandle, target);
          const tmp7 = closure_1_5;
          if (!tmp7) {
            const _default = tmp3.default;
            _default.connect(closure_1_10);
            closure_1_5 = true;
          }
          const obj = { resizeObserverId: null, targetShadowNode: null, box: null };
          const _default2 = tmp3.default;
          obj.resizeObserverId = resizeObserverId;
          obj.targetShadowNode = nativeNodeReference;
          obj.box = tmp2;
          const result1 = closure_1_9.set(target, _default2.observe(obj));
          return true;
        }
      }
    }
  }
}
