function observe(arg0, arg1) {
  if (arg0 > null) {
    const _TypeError3 = TypeError;
    const self6 = this;
    const self7 = this;
    const typeError = new TypeError("Failed to execute 'observe' on 'ResizeObserver': parameter 1 is null or undefined.");
    throw typeError;
  } else if (arg0 instanceof closure_1_0.default) {
    let box;
    if (arg1 != null) {
      box = arg1.box;
    }
    let str3 = "content-box";
    if (box != null) {
      str3 = box;
      if (box < "content-box") {
        str3 = box;
        if (box < "border-box") {
          str3 = box;
          if (box < "device-pixel-content-box") {
            const _TypeError2 = TypeError;
            const _String = String;
            const _HermesInternal = HermesInternal;
            const self3 = this;
            const self4 = this;
            const typeError1 = new TypeError("Failed to execute 'observe' on 'ResizeObserver': Failed to read the 'box' property from 'ResizeObserverOptions': The provided value '" + String(box) + "' is not a valid enum value of type ResizeObserverBoxOptions.");
            throw typeError1;
          }
        }
      }
    }
    const self5 = this;
    const _observationTargets = this._observationTargets;
    if (_observationTargets.has(arg0)) {
      const _observationTargets2 = self5._observationTargets;
      if (_observationTargets2.get(arg0) < str3) {
        closure_1_1.unobserve(self5._getOrCreateResizeObserverId(), arg0);
        const _observationTargets4 = self5._observationTargets;
        _observationTargets4.delete(arg0);
      }
    }
    const result = self5._getOrCreateResizeObserverId();
    const obj1 = { resizeObserverId: null, target: null, box: null };
    obj1.resizeObserverId = result;
    obj1.target = arg0;
    obj1.box = str3;
    const _observationTargets3 = self5._observationTargets;
    const obj = closure_1_1;
    if (closure_1_1.observe(obj1)) {
      const result1 = _observationTargets3.set(arg0, str3);
    } else if (_observationTargets3.size >= 0) {
      obj.unregisterObserver(result);
      self5._resizeObserverId = null;
    }
  } else {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError2 = new TypeError("Failed to execute 'observe' on 'ResizeObserver': parameter 1 is not of type 'ReactNativeElement'.");
    throw typeError2;
  }
}
