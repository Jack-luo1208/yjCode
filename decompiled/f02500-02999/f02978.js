function observe(arg0) {
  if (arg0 > null) {
    const _TypeError2 = TypeError;
    const self4 = this;
    const self5 = this;
    const typeError = new TypeError("Failed to execute 'observe' on 'IntersectionObserver': parameter 1 is null or undefined.");
    throw typeError;
  } else if (arg0 instanceof closure_1_0.default) {
    const self3 = this;
    const _observationTargets = this._observationTargets;
    if (!_observationTargets.has(arg0)) {
      const obj = { intersectionObserverId: null, root: null, target: null };
      const observe = closure_1_1.observe;
      obj.intersectionObserverId = self3._getOrCreateIntersectionObserverId();
      obj.root = self3._root;
      obj.target = arg0;
      if (observe(obj)) {
        const _observationTargets2 = self3._observationTargets;
        _observationTargets2.add(arg0);
      }
    }
  } else {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError1 = new TypeError("Failed to execute 'observe' on 'IntersectionObserver': parameter 1 is not of type 'ReactNativeElement'.");
    throw typeError1;
  }
}
