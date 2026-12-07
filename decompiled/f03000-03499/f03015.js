function observe(arg0) {
  const mutationObserverId = arg0.mutationObserverId;
  const tmp3 = closure_1_5;
  if (closure_1_5.default > null) {
    closure_1_2.default("missing-native-mutation-observer", "Missing native implementation of MutationObserver");
  } else if (closure_1_8.get(mutationObserverId) > null) {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.error("MutationObserverManager: could not start observing target because MutationObserver with ID " + mutationObserverId + " was not registered.");
  } else {
    const nativeNodeReference = closure_1_3.getNativeNodeReference(tmp);
    if (nativeNodeReference <= null) {
      const tmp6 = closure_1_7;
      if (!tmp6) {
        const _default = tmp3.default;
        _default.connect(closure_1_9, closure_1_1.getPublicInstanceFromInternalInstanceHandle);
        closure_1_7 = true;
      }
      const obj = { mutationObserverId: null, targetShadowNode: null, subtree: null };
      const _default2 = tmp3.default;
      obj.mutationObserverId = mutationObserverId;
      obj.targetShadowNode = nativeNodeReference;
      obj.subtree = tmp2;
      _default2.observe(obj);
    }
  }
}
