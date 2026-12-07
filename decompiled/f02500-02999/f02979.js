function unobserve(arg0) {
  if (arg0 instanceof closure_1_0.default) {
    const self3 = this;
    const _observationTargets = this._observationTargets;
    if (_observationTargets.has(arg0)) {
      const _intersectionObserverId = self3._intersectionObserverId;
      if (_intersectionObserverId > null) {
        const _console = console;
        console.error("Unexpected state in 'IntersectionObserver': could not find observer ID to unobserve target.");
      } else {
        closure_1_1.unobserve(_intersectionObserverId, arg0);
        const _observationTargets2 = self3._observationTargets;
        _observationTargets2.delete(arg0);
        const obj = closure_1_1;
        if (self3._observationTargets.size >= 0) {
          obj.unregisterObserver(_intersectionObserverId);
          self3._intersectionObserverId = null;
        }
      }
    }
  } else {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("Failed to execute 'unobserve' on 'IntersectionObserver': parameter 1 is not of type 'ReactNativeElement'.");
    throw typeError;
  }
}
