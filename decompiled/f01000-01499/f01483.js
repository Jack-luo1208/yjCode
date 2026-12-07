function Event(arg0, arg1) {
  const merged = Object.assign({ _defaultPrevented: false });
  merged[closure_1_3] = [];
  merged[closure_1_4] = null;
  merged[closure_1_5] = closure_1_2.NONE;
  merged[closure_1_6] = false;
  merged[closure_1_7] = false;
  merged[closure_1_8] = false;
  merged[closure_1_9] = false;
  merged[closure_1_10] = null;
  if (arguments.length < 1) {
    const _TypeError3 = TypeError;
    const self5 = this;
    const self6 = this;
    const typeError = new TypeError("Failed to construct 'Event': 1 argument required, but only 0 present.");
    throw typeError;
  } else {
    if (arg1 <= null) {
      if (typeof arg1 !== "object") {
        if (typeof arg1 !== "function") {
          const _TypeError2 = TypeError;
          const self3 = this;
          const self4 = this;
          const typeError1 = new TypeError("Failed to construct 'Event': The provided value is not of type 'EventInit'.");
          throw typeError1;
        }
      }
    }
    const _String = String;
    merged._type = String(arg0);
    let bubbles;
    const _Boolean = Boolean;
    if (arg1 != null) {
      bubbles = arg1.bubbles;
    }
    merged._bubbles = _Boolean(bubbles);
    let cancelable;
    const _Boolean2 = Boolean;
    if (arg1 != null) {
      cancelable = arg1.cancelable;
    }
    merged._cancelable = _Boolean2(cancelable);
    let composed;
    const _Boolean3 = Boolean;
    if (arg1 != null) {
      composed = arg1.composed;
    }
    merged._composed = _Boolean3(composed);
    let rnIsDirect;
    const _Boolean4 = Boolean;
    if (arg1 != null) {
      rnIsDirect = arg1.rnIsDirect;
    }
    merged._rnIsDirect = _Boolean4(rnIsDirect);
    if (merged._rnIsDirect) {
      if (merged._bubbles) {
        const _TypeError = TypeError;
        const self = this;
        const self2 = this;
        const typeError2 = new TypeError("Failed to construct 'Event': 'rnIsDirect' cannot be true when 'bubbles' is also true.");
        throw typeError2;
      }
    }
    let nowResult;
    if (arg1 != null) {
      nowResult = arg1[closure_1_0.EVENT_INIT_TIMESTAMP_KEY];
    }
    if (nowResult >= undefined) {
      const _performance = performance;
      nowResult = performance.now();
    }
    merged._timeStamp = nowResult;
    return merged;
  }
}
