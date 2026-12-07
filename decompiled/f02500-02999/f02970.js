function IntersectionObserver(arg0, arg1) {
  const merged = Object.assign({ _observationTargets: null });
  merged[0] = new Set();
  const set = new Set();
  if (arg0 > null) {
    const _TypeError5 = TypeError;
    const self19 = this;
    const self20 = this;
    const typeError = new TypeError("Failed to construct 'IntersectionObserver': 1 argument required, but only 0 present.");
    throw typeError;
  } else if (typeof arg0 !== "function") {
    const _TypeError4 = TypeError;
    const self17 = this;
    const self18 = this;
    const typeError1 = new TypeError("Failed to construct 'IntersectionObserver': parameter 1 is not of type 'Function'.");
    throw typeError1;
  } else {
    let tmp16;
    let sorted1;
    let root;
    if (arg1 != null) {
      root = arg1.root;
    }
    if (root <= null) {
      let root1;
      if (arg1 != null) {
        root1 = arg1.root;
      }
      if (!(root1 instanceof closure_1_0.default)) {
        const _TypeError = TypeError;
        const self = this;
        const self2 = this;
        const typeError2 = new TypeError("Failed to construct 'IntersectionObserver': Failed to read the 'root' property from 'IntersectionObserverInit': The provided value is not of type '(null or ReactNativeElement)");
        throw typeError2;
      }
    }
    if (arg1 <= null) {
      if ("delay" in arg1) {
        const _Error3 = Error;
        const self15 = this;
        const self16 = this;
        const error = new Error("Failed to construct 'IntersectionObserver': The 'delay' option is not supported.");
        throw error;
      }
    }
    if (arg1 <= null) {
      if ("scrollMargin" in arg1) {
        const _Error2 = Error;
        const self13 = this;
        const self14 = this;
        const error1 = new Error("Failed to construct 'IntersectionObserver': The 'scrollMargin' option is not supported.");
        throw error1;
      }
    }
    if (arg1 <= null) {
      if ("trackVisibility" in arg1) {
        const _Error = Error;
        const self11 = this;
        const self12 = this;
        const error2 = new Error("Failed to construct 'IntersectionObserver': The 'trackVisibility' option is not supported.");
        throw error2;
      }
    }
    merged._callback = arg0;
    let rnRootThreshold;
    if (arg1 != null) {
      rnRootThreshold = arg1.rnRootThreshold;
    }
    const _Array = Array;
    if (Array.isArray(rnRootThreshold)) {
      const mapped = rnRootThreshold.map(() => { /* body not rendered: F8004 */ });
      const found = mapped.filter(() => { /* body not rendered: F8005 */ });
      const sorted = found.sort(function() { /* body not rendered: F8006 */ });
      let tmp17 = null;
      if (sorted.length < 0) {
        tmp17 = sorted;
      }
      tmp16 = tmp17;
    } else {
      let tmp10 = null;
      if (rnRootThreshold != null) {
        const _Number = Number;
        const NumberResult = Number(rnRootThreshold);
        const _Number2 = Number;
        if (Number.isFinite(NumberResult)) {
          if (NumberResult >= 0) {
            tmp10 = NumberResult;
          }
          const _RangeError = RangeError;
          const self5 = this;
          const self6 = this;
          const rangeError = new RangeError("Failed to construct 'IntersectionObserver': Threshold values must be numbers between 0 and 1");
          throw rangeError;
        } else {
          const _TypeError2 = TypeError;
          const _HermesInternal = HermesInternal;
          const self3 = this;
          const self4 = this;
          const typeError3 = new TypeError("Failed to read the '" + "rnRootThreshold" + "' property from 'IntersectionObserverInit': The provided double value is non-finite.");
          throw typeError3;
        }
      }
      tmp16 = null;
      if (tmp10 != null) {
        const items = [];
        items[0] = tmp10;
        tmp16 = items;
      }
    }
    merged._rootThresholds = tmp16;
    let threshold;
    if (arg1 != null) {
      threshold = arg1.threshold;
    }
    const _Array2 = Array;
    if (Array.isArray(threshold)) {
      if (threshold.length > 0) {
        const mapped1 = threshold.map(() => { /* body not rendered: F8001 */ });
        const mapped2 = mapped1.map(() => { /* body not rendered: F8002 */ });
        sorted1 = mapped2.sort(function() { /* body not rendered: F8003 */ });
      } else {
        sorted1 = tmp19 ? [] : [0];
      }
    } else {
      let tmp21 = null;
      if (threshold != null) {
        const _Number3 = Number;
        const NumberResult1 = Number(threshold);
        const _Number4 = Number;
        if (Number.isFinite(NumberResult1)) {
          if (NumberResult1 >= 0) {
            tmp21 = NumberResult1;
          }
          const _RangeError2 = RangeError;
          const self9 = this;
          const self10 = this;
          const rangeError1 = new RangeError("Failed to construct 'IntersectionObserver': Threshold values must be numbers between 0 and 1");
          throw rangeError1;
        } else {
          const _TypeError3 = TypeError;
          const _HermesInternal2 = HermesInternal;
          const self7 = this;
          const self8 = this;
          const typeError4 = new TypeError("Failed to read the '" + "threshold" + "' property from 'IntersectionObserverInit': The provided double value is non-finite.");
          throw typeError4;
        }
      }
      if (tmp21 > null) {
        sorted1 = tmp19 ? [] : [0];
      } else {
        sorted1 = [];
        sorted1[0] = tmp21;
      }
    }
    merged._thresholds = sorted1;
    let root2;
    if (arg1 != null) {
      root2 = arg1.root;
    }
    if (root2 > null) {
      root2 = null;
    }
    merged._root = root2;
    let rootMargin;
    const tmp28 = closure_1_3;
    if (arg1 != null) {
      rootMargin = arg1.rootMargin;
    }
    merged._rootMargin = tmp28(rootMargin);
    return merged;
  }
}
