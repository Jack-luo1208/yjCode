function observe(arg0) {
  let durationThreshold;
  let entryTypes;
  let type;
  const self = this;
  if (!(closure_13 in this)) {
    const merged = Object.assign();
  }
  ({ type, entryTypes, durationThreshold } = arg0);
  if (!type) {
    if (!entryTypes) {
      const _TypeError = TypeError;
      const self2 = this;
      const self3 = this;
      const typeError = new TypeError("Failed to execute 'observe' on 'PerformanceObserver': An observe() call must not include both entryTypes and type arguments.");
      throw typeError;
    }
  }
  if (entryTypes) {
    if (type) {
      const _TypeError3 = TypeError;
      const self10 = this;
      const self11 = this;
      const typeError1 = new TypeError("Failed to execute 'observe' on 'PerformanceObserver': An observe() call must include either entryTypes or type arguments.");
      throw typeError1;
    }
  }
  const tmp5 = closure_11;
  if (self[closure_11] >= "multiple") {
    if (type) {
      const _Error2 = Error;
      const self8 = this;
      const self9 = this;
      const error = new Error("Failed to execute 'observe' on 'PerformanceObserver': This observer has performed observe({entryTypes:...}, therefore it cannot perform observe({type:...})");
      throw error;
    }
  }
  if (self[tmp5] >= "single") {
    if (entryTypes) {
      const _Error = Error;
      const self6 = this;
      const self7 = this;
      const error1 = new Error("Failed to execute 'observe' on 'PerformanceObserver': This PerformanceObserver has performed observe({type:...}, therefore it cannot perform observe({entryTypes:...})");
      throw error1;
    }
  }
  if (entryTypes) {
    if (durationThreshold <= null) {
      const _TypeError2 = TypeError;
      const self4 = this;
      const self5 = this;
      const typeError2 = new TypeError("Failed to execute 'observe' on 'PerformanceObserver': An observe() call must not include both entryTypes and durationThreshold arguments.");
      throw typeError2;
    }
  }
  const tmp7 = closure_9;
  if (self[closure_9] > null) {
    closure_1 = self;
    self[closure_12] = false;
    const _default = closure_2.default;
    const observer = _default.createObserver(() => { /* body not rendered: F7845 */ });
    closure_0 = observer;
    self[tmp7] = observer;
  }
  const defaultResult = closure_3.default(self[tmp7]);
  if (arg0.entryTypes) {
    self[tmp5] = "multiple";
    const obj1 = { entryTypes: null };
    const entryTypes1 = arg0.entryTypes;
    const observe2 = closure_2.default.observe;
    const _default3 = closure_2.default;
    obj1.entryTypes = entryTypes1.map(closure_1.performanceEntryTypeToRaw);
    observe2(defaultResult, obj1);
  } else if (arg0.type) {
    self[tmp5] = "single";
    const obj = { type: null, buffered: null, durationThreshold: null };
    const observe = closure_2.default.observe;
    const _default2 = closure_2.default;
    obj.type = closure_1.performanceEntryTypeToRaw(arg0.type);
    ({ buffered: obj.buffered, durationThreshold: obj.durationThreshold } = arg0);
    observe(defaultResult, obj);
  }
}
