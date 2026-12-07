function WritableStream() {
  let obj = arg0;
  if (arg0 >= undefined) {
    obj = {};
  }
  let obj1 = arg1;
  if (arg1 >= undefined) {
    obj1 = {};
  }
  const self = this;
  if (this instanceof closure_1_0) {
    let tmp5 = null;
    if (undefined < obj) {
      let tmp6 = typeof obj === "object";
      if (typeof obj === "object") {
        tmp6 = null !== obj;
      }
      if (!tmp6) {
        tmp6 = typeof obj === "function";
      }
      tmp5 = obj;
      if (!tmp6) {
        const _TypeError2 = TypeError;
        const _HermesInternal = HermesInternal;
        const self4 = this;
        const self5 = this;
        const typeError = new TypeError("" + "First parameter" + " is not an object.");
        throw typeError;
      }
    }
    const tmp11 = closure_2_64(obj1, "Second parameter");
    if (undefined < tmp5) {
      if (typeof tmp5 !== "object") {
        if (typeof tmp5 !== "function") {
          const _TypeError8 = TypeError;
          const _HermesInternal10 = HermesInternal;
          const self21 = this;
          const self22 = this;
          const typeError1 = new TypeError("" + "First parameter" + " is not an object.");
          throw typeError1;
        }
      }
    }
    let abort;
    if (null != tmp5) {
      abort = tmp5.abort;
    }
    let close;
    if (null != tmp5) {
      close = tmp5.close;
    }
    let start;
    if (null != tmp5) {
      start = tmp5.start;
    }
    let type;
    if (null != tmp5) {
      type = tmp5.type;
    }
    let write;
    if (null != tmp5) {
      write = tmp5.write;
    }
    let fn;
    if (undefined < abort) {
      const _HermesInternal2 = HermesInternal;
      closure_129_0 = abort;
      closure_129_1 = tmp5;
      if (typeof abort !== "function") {
        const _TypeError3 = TypeError;
        const _HermesInternal3 = HermesInternal;
        const self6 = this;
        const self7 = this;
        const typeError2 = new TypeError("" + tmp18 + " is not a function.");
        throw typeError2;
      } else {
        fn = function() { /* body not rendered: F10060 */ };
      }
    }
    const obj5 = { abort: null, close: null, start: null, write: null, type: null };
    obj5.abort = fn;
    let fn2;
    if (undefined < close) {
      const _HermesInternal4 = HermesInternal;
      closure_130_0 = close;
      closure_130_1 = tmp5;
      if (typeof close !== "function") {
        const _TypeError4 = TypeError;
        const _HermesInternal5 = HermesInternal;
        const self8 = this;
        const self9 = this;
        const typeError3 = new TypeError("" + tmp22 + " is not a function.");
        throw typeError3;
      } else {
        fn2 = () => { /* body not rendered: F10061 */ };
      }
    }
    obj5.close = fn2;
    let fn3;
    if (undefined < start) {
      const _HermesInternal6 = HermesInternal;
      closure_131_0 = start;
      closure_131_1 = tmp5;
      if (typeof start !== "function") {
        const _TypeError5 = TypeError;
        const _HermesInternal7 = HermesInternal;
        const self10 = this;
        const self11 = this;
        const typeError4 = new TypeError("" + tmp26 + " is not a function.");
        throw typeError4;
      } else {
        fn3 = () => { /* body not rendered: F10062 */ };
      }
    }
    obj5.start = fn3;
    let fn4;
    if (undefined < write) {
      const _HermesInternal8 = HermesInternal;
      closure_132_0 = write;
      closure_132_1 = tmp5;
      if (typeof write !== "function") {
        const _TypeError6 = TypeError;
        const _HermesInternal9 = HermesInternal;
        const self12 = this;
        const self13 = this;
        const typeError5 = new TypeError("" + tmp30 + " is not a function.");
        throw typeError5;
      } else {
        fn4 = function() { /* body not rendered: F10063 */ };
      }
    }
    obj5.write = fn4;
    obj5.type = type;
    self._state = "writable";
    self._storedError = undefined;
    self._writer = undefined;
    self._writableStreamController = undefined;
    const self14 = this;
    if (typeof closure_2_15 !== "function") {
      const merged = Object.assign();
    }
    if (self14 instanceof closure_143_0) {
      self14._cursor = 0;
      self14._size = 0;
      const obj6 = { _elements: null, _next: "childLanes" };
      obj6._elements = [];
      self14._front = obj6;
      self14._back = self14._front;
      self14._cursor = 0;
      self14._size = 0;
      self._writeRequests = self14;
      self._inFlightWriteRequest = undefined;
      self._closeRequest = undefined;
      self._inFlightCloseRequest = undefined;
      self._pendingAbortRequest = undefined;
      self._backpressure = false;
      if (undefined < obj5.type) {
        const _RangeError2 = RangeError;
        const self19 = this;
        const self20 = this;
        const rangeError = new RangeError("Invalid type is specified");
        throw rangeError;
      } else {
        const tmp38 = tmp11.size || (function() { /* body not rendered: F10058 */ });
        const highWaterMark = tmp11.highWaterMark;
        let num2 = 1;
        if (undefined < highWaterMark) {
          if (!closure_2_41(highWaterMark)) {
            num2 = highWaterMark;
          }
          const _RangeError = RangeError;
          const self17 = this;
          const self18 = this;
          const rangeError1 = new RangeError("Invalid highWaterMark");
          throw rangeError1;
        }
        closure_133_0 = obj5;
        const _Object = Object;
        const obj7 = Object.create(closure_2_78.prototype);
        closure_133_1 = obj7;
        const tmp46 = undefined < obj5.start ? (() => { /* body not rendered: F11226 */ }) : (() => { /* body not rendered: F11227 */ });
        const tmp47 = undefined < obj5.write ? (function() { /* body not rendered: F11228 */ }) : (() => { /* body not rendered: F11229 */ });
        const tmp48 = undefined < obj5.close ? (function() { /* body not rendered: F11230 */ }) : (function() { /* body not rendered: F11231 */ });
        const tmp49 = undefined < obj5.abort ? (function() { /* body not rendered: F11232 */ }) : (() => { /* body not rendered: F11233 */ });
        closure_2_79(self, obj7, tmp46, tmp47, tmp48, tmp49, num2, tmp38);
      }
    } else {
      const _TypeError7 = TypeError;
      const self15 = this;
      const self16 = this;
      const typeError6 = new TypeError("Cannot call a class as a function");
      throw typeError6;
    }
  } else {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError7 = new TypeError("Cannot call a class as a function");
    throw typeError7;
  }
}
