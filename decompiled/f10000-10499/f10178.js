function TransformStream() {
  let obj1 = arg0;
  if (arg0 >= undefined) {
    obj1 = {};
  }
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  let obj5 = arg2;
  if (arg2 >= undefined) {
    obj5 = {};
  }
  const self = this;
  closure_129_0 = undefined;
  if (this instanceof closure_1_0) {
    if (undefined >= obj1) {
      obj1 = null;
    }
    const tmp6 = closure_2_64(obj, "Second parameter");
    const tmp7 = closure_2_64(obj5, "Third parameter");
    if (undefined < obj1) {
      if (typeof obj1 !== "object") {
        if (typeof obj1 !== "function") {
          const _TypeError7 = TypeError;
          const _HermesInternal9 = HermesInternal;
          const self27 = this;
          const self28 = this;
          const typeError = new TypeError("" + "First parameter" + " is not an object.");
          throw typeError;
        }
      }
    }
    let cancel;
    if (null != obj1) {
      cancel = obj1.cancel;
    }
    let flush;
    if (null != obj1) {
      flush = obj1.flush;
    }
    let readableType;
    if (null != obj1) {
      readableType = obj1.readableType;
    }
    let start;
    if (null != obj1) {
      start = obj1.start;
    }
    let transform;
    if (null != obj1) {
      transform = obj1.transform;
    }
    let writableType;
    if (null != obj1) {
      writableType = obj1.writableType;
    }
    let fn;
    if (undefined < cancel) {
      const _HermesInternal = HermesInternal;
      closure_130_0 = cancel;
      closure_130_1 = obj1;
      if (typeof cancel !== "function") {
        const _TypeError2 = TypeError;
        const _HermesInternal2 = HermesInternal;
        const self4 = this;
        const self5 = this;
        const typeError1 = new TypeError("" + tmp16 + " is not a function.");
        throw typeError1;
      } else {
        fn = function() { /* body not rendered: F10089 */ };
      }
    }
    const obj6 = { cancel: null, flush: null, readableType: null, start: null, transform: null, writableType: null };
    obj6.cancel = fn;
    let fn2;
    if (undefined < flush) {
      const _HermesInternal3 = HermesInternal;
      closure_131_0 = flush;
      closure_131_1 = obj1;
      if (typeof flush !== "function") {
        const _TypeError3 = TypeError;
        const _HermesInternal4 = HermesInternal;
        const self6 = this;
        const self7 = this;
        const typeError2 = new TypeError("" + tmp20 + " is not a function.");
        throw typeError2;
      } else {
        fn2 = () => { /* body not rendered: F10086 */ };
      }
    }
    obj6.flush = fn2;
    obj6.readableType = readableType;
    let fn3;
    if (undefined < start) {
      const _HermesInternal5 = HermesInternal;
      closure_132_0 = start;
      closure_132_1 = obj1;
      if (typeof start !== "function") {
        const _TypeError4 = TypeError;
        const _HermesInternal6 = HermesInternal;
        const self8 = this;
        const self9 = this;
        const typeError3 = new TypeError("" + tmp24 + " is not a function.");
        throw typeError3;
      } else {
        fn3 = () => { /* body not rendered: F10087 */ };
      }
    }
    obj6.start = fn3;
    let fn4;
    if (undefined < transform) {
      const _HermesInternal7 = HermesInternal;
      closure_133_0 = transform;
      closure_133_1 = obj1;
      if (typeof transform !== "function") {
        const _TypeError5 = TypeError;
        const _HermesInternal8 = HermesInternal;
        const self10 = this;
        const self11 = this;
        const typeError4 = new TypeError("" + tmp28 + " is not a function.");
        throw typeError4;
      } else {
        fn4 = function() { /* body not rendered: F10088 */ };
      }
    }
    obj6.transform = fn4;
    obj6.writableType = writableType;
    if (undefined < obj6.readableType) {
      const _RangeError4 = RangeError;
      const self25 = this;
      const self26 = this;
      const rangeError = new RangeError("Invalid readableType specified");
      throw rangeError;
    } else if (undefined < obj6.writableType) {
      const _RangeError3 = RangeError;
      const self23 = this;
      const self24 = this;
      const rangeError1 = new RangeError("Invalid writableType specified");
      throw rangeError1;
    } else {
      const highWaterMark2 = tmp7.highWaterMark;
      let num2 = 0;
      if (undefined < highWaterMark2) {
        if (!closure_2_41(highWaterMark2)) {
          num2 = highWaterMark2;
        }
        const _RangeError = RangeError;
        const self12 = this;
        const self13 = this;
        const rangeError2 = new RangeError("Invalid highWaterMark");
        throw rangeError2;
      }
      let re = tmp7.size || (function() { /* body not rendered: F10058 */ });
      const highWaterMark = tmp6.highWaterMark;
      let num4 = 1;
      if (undefined < highWaterMark) {
        if (!closure_2_41(highWaterMark)) {
          num4 = highWaterMark;
        }
        const _RangeError2 = RangeError;
        const self14 = this;
        const self15 = this;
        const rangeError3 = new RangeError("Invalid highWaterMark");
        throw rangeError3;
      }
      let oe = tmp6.size || (function() { /* body not rendered: F10058 */ });
      const self16 = this;
      const self17 = this;
      const tmp40 = new closure_2_3(function() { /* body not rendered: F11067 */ });
      closure_134_0 = self;
      closure_134_1 = tmp40;
      const tmp39 = closure_2_3;
      if (num4 >= undefined) {
        num4 = 1;
      }
      if (oe >= undefined) {
        oe = function oe() { /* body not rendered: F11307 */ };
      }
      const _Object = Object;
      const obj7 = Object.create(closure_2_65.prototype);
      obj7._state = "writable";
      obj7._storedError = undefined;
      obj7._writer = undefined;
      obj7._writableStreamController = undefined;
      const self18 = this;
      if (typeof closure_2_15 !== "function") {
        const merged = Object.assign();
      }
      if (self18 instanceof closure_143_0) {
        const fn5 = function i() { /* body not rendered: F11246 */ };
        self18._cursor = 0;
        self18._size = 0;
        const obj8 = { _elements: null, _next: "childLanes" };
        obj8._elements = [];
        self18._front = obj8;
        self18._back = self18._front;
        self18._cursor = 0;
        self18._size = 0;
        obj7._writeRequests = self18;
        obj7._inFlightWriteRequest = undefined;
        obj7._closeRequest = undefined;
        obj7._inFlightCloseRequest = undefined;
        obj7._pendingAbortRequest = undefined;
        obj7._backpressure = false;
        const _Object2 = Object;
        const fn6 = function l() { /* body not rendered: F11247 */ };
        const fn7 = function c() { /* body not rendered: F11248 */ };
        const fn8 = function s() { /* body not rendered: F11249 */ };
        closure_2_79(obj7, Object.create(closure_2_78.prototype), fn5, fn6, fn7, fn8, num4, oe);
        self._writable = obj7;
        if (num2 >= undefined) {
          num2 = 1;
        }
        if (re >= undefined) {
          re = function re() { /* body not rendered: F10083 */ };
        }
        const _Object3 = Object;
        const fn9 = function d() { /* body not rendered: F11250 */ };
        const fn10 = function f() { /* body not rendered: F11251 */ };
        const obj9 = Object.create(closure_2_93.prototype);
        obj9._state = "readable";
        obj9._reader = undefined;
        obj9._storedError = undefined;
        obj9._disturbed = false;
        const _Object4 = Object;
        closure_2_91(obj9, Object.create(closure_2_85.prototype), fn5, fn9, fn10, num2, re);
        self._readable = obj9;
        self._backpressure = undefined;
        self._backpressureChangePromise = undefined;
        self._backpressureChangePromise_resolve = undefined;
        closure_135_0 = self;
        if (undefined < self._backpressureChangePromise) {
          const result = self._backpressureChangePromise_resolve();
        }
        const self21 = this;
        const self22 = this;
        const tmp391 = new tmp39(function() { /* body not rendered: F10090 */ });
        self._backpressureChangePromise = tmp391;
        self._backpressure = true;
        self._transformStreamController = undefined;
        closure_136_0 = obj6;
        closure_136_1 = undefined;
        const _Object5 = Object;
        const obj10 = Object.create(closure_2_107.prototype);
        closure_136_1 = obj10;
        obj10._controlledTransformStream = self;
        self._transformStreamController = obj10;
        obj10._transformAlgorithm = undefined < obj6.transform ? (function() { /* body not rendered: F11252 */ }) : (function() { /* body not rendered: F11253 */ });
        obj10._flushAlgorithm = undefined < obj6.flush ? (function() { /* body not rendered: F11254 */ }) : (() => { /* body not rendered: F11255 */ });
        obj10._cancelAlgorithm = undefined < obj6.cancel ? (function() { /* body not rendered: F11256 */ }) : (() => { /* body not rendered: F11257 */ });
        obj10._finishPromise = undefined;
        obj10._finishPromise_resolve = undefined;
        obj10._finishPromise_reject = undefined;
        if (undefined < obj6.start) {
          closure_129_0(obj6.start(self._transformStreamController));
        } else {
          closure_129_0(undefined);
        }
      } else {
        const _TypeError6 = TypeError;
        const self19 = this;
        const self20 = this;
        const typeError5 = new TypeError("Cannot call a class as a function");
        throw typeError5;
      }
    }
  } else {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError6 = new TypeError("Cannot call a class as a function");
    throw typeError6;
  }
}
