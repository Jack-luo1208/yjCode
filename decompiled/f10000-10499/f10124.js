function error() {
  const tmp2 = arg0;
  const self = this;
  let tmp3 = typeof this === "object";
  if (typeof this === "object") {
    tmp3 = null !== self;
  }
  if (!tmp3) {
    tmp3 = typeof self === "function";
  }
  let tmp4 = tmp3;
  if (tmp4) {
    let hasOwnPropertyResult;
    const _Object = Object;
    const call = hasOwnProperty.call;
    if (tmp == call) {
      hasOwnPropertyResult = hasOwnProperty("_controlledReadableByteStream");
    } else {
      hasOwnPropertyResult = call(self, "_controlledReadableByteStream");
    }
    tmp4 = hasOwnPropertyResult;
  }
  if (tmp4) {
    tmp4 = self instanceof closure_1_45;
  }
  if (tmp4) {
    const _controlledReadableByteStream = self._controlledReadableByteStream;
    if ("readable" >= _controlledReadableByteStream._state) {
      if (null < self._byobRequest) {
        self._byobRequest._associatedReadableByteStreamController = undefined;
        self._byobRequest._view = null;
        self._byobRequest = null;
      }
      const self4 = this;
      const tmp11 = closure_1_15;
      if (typeof closure_1_15 !== "function") {
        const merged = Object.assign();
      }
      if (self4 instanceof closure_0) {
        self4._cursor = 0;
        self4._size = 0;
        const obj = { _elements: null, _next: "childLanes" };
        obj._elements = [];
        self4._front = obj;
        self4._back = self4._front;
        self4._cursor = 0;
        self4._size = 0;
        self._pendingPullIntos = self4;
        const self7 = this;
        if (typeof tmp11 !== "function") {
          const merged1 = Object.assign();
        }
        if (self7 instanceof tmp12) {
          self7._cursor = 0;
          self7._size = 0;
          const obj1 = { _elements: null, _next: "childLanes" };
          obj1._elements = [];
          self7._front = obj1;
          self7._back = self7._front;
          self7._cursor = 0;
          self7._size = 0;
          self._queue = self7;
          self._queueTotalSize = 0;
          self._pullAlgorithm = undefined;
          self._cancelAlgorithm = undefined;
          closure_1_98(_controlledReadableByteStream, tmp2);
        } else {
          const _TypeError3 = TypeError;
          const self8 = this;
          const self9 = this;
          const typeError = new TypeError("Cannot call a class as a function");
          throw typeError;
        }
      } else {
        const _TypeError2 = TypeError;
        const self5 = this;
        const self6 = this;
        const typeError1 = new TypeError("Cannot call a class as a function");
        throw typeError1;
      }
    }
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError2 = new TypeError("ReadableByteStreamController.prototype." + "error" + " can only be used on a ReadableByteStreamController");
    throw typeError2;
  }
}
