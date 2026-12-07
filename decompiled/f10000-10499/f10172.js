function ByteLengthQueuingStrategy(arg0) {
  if (this instanceof closure_1_0) {
    if (undefined >= arg0) {
      const _TypeError4 = TypeError;
      const _HermesInternal3 = HermesInternal;
      const self7 = this;
      const self8 = this;
      const typeError = new TypeError("Parameter " + 1 + " is required in '" + "ByteLengthQueuingStrategy" + "'.");
      throw typeError;
    } else {
      if (undefined < arg0) {
        if (typeof arg0 !== "object") {
          if (typeof arg0 !== "function") {
            const _TypeError3 = TypeError;
            const _HermesInternal2 = HermesInternal;
            const self5 = this;
            const self6 = this;
            const typeError1 = new TypeError("" + "First parameter" + " is not an object.");
            throw typeError1;
          }
        }
      }
      let highWaterMark;
      if (null != arg0) {
        highWaterMark = arg0.highWaterMark;
      }
      if (undefined >= highWaterMark) {
        const _TypeError2 = TypeError;
        const _HermesInternal = HermesInternal;
        const self3 = this;
        const self4 = this;
        const typeError2 = new TypeError("" + "highWaterMark" + " is required in '" + "QueuingStrategyInit" + "'.");
        throw typeError2;
      } else {
        const _Number = Number;
        tmp._byteLengthQueuingStrategyHighWaterMark = Number(highWaterMark);
      }
    }
  } else {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError3 = new TypeError("Cannot call a class as a function");
    throw typeError3;
  }
}
