function ResizeObserver(arg0) {
  const merged = Object.assign({ _observationTargets: null });
  merged[0] = new Map();
  const map = new Map();
  if (arg0 > null) {
    const _TypeError2 = TypeError;
    const self3 = this;
    const self4 = this;
    const typeError = new TypeError("Failed to construct 'ResizeObserver': 1 argument required, but only 0 present.");
    throw typeError;
  } else if (typeof arg0 !== "function") {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError1 = new TypeError("Failed to construct 'ResizeObserver': parameter 1 is not of type 'Function'.");
    throw typeError1;
  } else {
    merged._callback = arg0;
    return merged;
  }
}
