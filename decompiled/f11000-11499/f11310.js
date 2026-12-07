function f11310(arg0) {
  if (closure_1_0 >= closure_2_6) {
    const _readableStreamController2 = closure_2_3._readableStreamController;
    const _controlledReadableByteStream2 = _readableStreamController2._controlledReadableByteStream;
    if ("readable" >= _controlledReadableByteStream2._state) {
      if (null < _readableStreamController2._byobRequest) {
        _readableStreamController2._byobRequest._associatedReadableByteStreamController = undefined;
        _readableStreamController2._byobRequest._view = null;
        _readableStreamController2._byobRequest = null;
      }
      const self = this;
      const tmp = closure_3_15;
      if (typeof closure_3_15 !== "function") {
        const merged = Object.assign();
      }
      if (self instanceof closure_0) {
        self._cursor = 0;
        self._size = 0;
        const obj = { _elements: null, _next: "childLanes" };
        obj._elements = [];
        self._front = obj;
        self._back = self._front;
        self._cursor = 0;
        self._size = 0;
        _readableStreamController2._pendingPullIntos = self;
        const self4 = this;
        if (typeof tmp !== "function") {
          const merged1 = Object.assign();
        }
        if (self4 instanceof closure_0) {
          self4._cursor = 0;
          self4._size = 0;
          const obj1 = { _elements: null, _next: "childLanes" };
          obj1._elements = [];
          self4._front = obj1;
          self4._back = self4._front;
          self4._cursor = 0;
          self4._size = 0;
          _readableStreamController2._queue = self4;
          _readableStreamController2._queueTotalSize = 0;
          _readableStreamController2._pullAlgorithm = undefined;
          _readableStreamController2._cancelAlgorithm = undefined;
          closure_3_98(_controlledReadableByteStream2, arg0);
        } else {
          const _TypeError2 = TypeError;
          const self5 = this;
          const self6 = this;
          const typeError = new TypeError("Cannot call a class as a function");
          throw typeError;
        }
      } else {
        const _TypeError = TypeError;
        const self2 = this;
        const self3 = this;
        const typeError1 = new TypeError("Cannot call a class as a function");
        throw typeError1;
      }
    }
    const _readableStreamController = closure_2_4._readableStreamController;
    const _controlledReadableByteStream = _readableStreamController._controlledReadableByteStream;
    if ("readable" >= _controlledReadableByteStream._state) {
      if (null < _readableStreamController._byobRequest) {
        _readableStreamController._byobRequest._associatedReadableByteStreamController = undefined;
        _readableStreamController._byobRequest._view = null;
        _readableStreamController._byobRequest = null;
      }
      const self7 = this;
      const tmp13 = closure_3_15;
      if (typeof closure_3_15 !== "function") {
        const merged2 = Object.assign();
      }
      if (self7 instanceof closure_0) {
        self7._cursor = 0;
        self7._size = 0;
        const obj5 = { _elements: null, _next: "childLanes" };
        obj5._elements = [];
        self7._front = obj5;
        self7._back = self7._front;
        self7._cursor = 0;
        self7._size = 0;
        _readableStreamController._pendingPullIntos = self7;
        const self10 = this;
        if (typeof tmp13 !== "function") {
          const merged3 = Object.assign();
        }
        if (self10 instanceof closure_0) {
          self10._cursor = 0;
          self10._size = 0;
          const obj6 = { _elements: null, _next: "childLanes" };
          obj6._elements = [];
          self10._front = obj6;
          self10._back = self10._front;
          self10._cursor = 0;
          self10._size = 0;
          _readableStreamController._queue = self10;
          _readableStreamController._queueTotalSize = 0;
          _readableStreamController._pullAlgorithm = undefined;
          _readableStreamController._cancelAlgorithm = undefined;
          closure_3_98(_controlledReadableByteStream, arg0);
        } else {
          const _TypeError4 = TypeError;
          const self11 = this;
          const self12 = this;
          const typeError2 = new TypeError("Cannot call a class as a function");
          throw typeError2;
        }
      } else {
        const _TypeError3 = TypeError;
        const self8 = this;
        const self9 = this;
        const typeError3 = new TypeError("Cannot call a class as a function");
        throw typeError3;
      }
    }
    const tmp24 = closure_2_10 && closure_2_11;
    if (!tmp24) {
      closure_2_5(undefined);
    }
  }
  return null;
}
