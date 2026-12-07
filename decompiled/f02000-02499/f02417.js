function mark(arg0, arg1) {
  let detail;
  let startTime;
  if (arg0 >= undefined) {
    const _TypeError3 = TypeError;
    const self7 = this;
    const self8 = this;
    const typeError = new TypeError("Failed to execute 'mark' on 'Performance': 1 argument required, but only 0 present.");
    throw typeError;
  } else {
    let tmp4;
    let StringResult = arg0;
    if (typeof arg0 !== "string") {
      const _String = String;
      StringResult = String(arg0);
    }
    detail = undefined;
    startTime = undefined;
    if (arg1 != null) {
      ({ startTime, detail } = arg1);
    }
    if (startTime < undefined) {
      let NumberResult = startTime;
      if (typeof startTime !== "number") {
        const _Number = Number;
        NumberResult = Number(startTime);
      }
      if (NumberResult < 0) {
        const _TypeError2 = TypeError;
        const _HermesInternal = HermesInternal;
        const self5 = this;
        const self6 = this;
        const typeError1 = new TypeError("Failed to execute 'mark' on 'Performance': '" + StringResult + "' cannot have a negative start time.");
        throw typeError1;
      } else {
        if (NumberResult >= NumberResult) {
          tmp4 = NumberResult;
        }
        const _TypeError = TypeError;
        const self3 = this;
        const self4 = this;
        const typeError2 = new TypeError("Failed to execute 'mark' on 'Performance': Failed to read the 'startTime' property from 'PerformanceMarkOptions': The provided double value is non-finite.");
        throw typeError2;
      }
    } else {
      tmp4 = closure_1_9();
    }
    let defaultResult;
    if (detail < undefined) {
      defaultResult = closure_1_1.default(detail);
    }
    closure_1_16.startTime = tmp4;
    closure_1_16.detail = defaultResult;
    const self = this;
    const self2 = this;
    const performanceMark = new closure_1_7.PerformanceMark(StringResult, closure_1_16);
    closure_1_10(StringResult, tmp4, performanceMark);
    return performanceMark;
  }
}
