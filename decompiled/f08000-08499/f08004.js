function f8004(arg0) {
  let tmp = null;
  if (arg0 != null) {
    const _Number = Number;
    const NumberResult = Number(arg0);
    const _Number2 = Number;
    if (Number.isFinite(NumberResult)) {
      if (NumberResult >= 0) {
        tmp = NumberResult;
      }
      const _RangeError = RangeError;
      const self3 = this;
      const self4 = this;
      const rangeError = new RangeError("Failed to construct 'IntersectionObserver': Threshold values must be numbers between 0 and 1");
      throw rangeError;
    } else {
      const _TypeError = TypeError;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const typeError = new TypeError("Failed to read the '" + "rnRootThreshold" + "' property from 'IntersectionObserverInit': The provided double value is non-finite.");
      throw typeError;
    }
  }
  return tmp;
}
