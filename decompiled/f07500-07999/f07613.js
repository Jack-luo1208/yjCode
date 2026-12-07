function Qe(arg0) {
  const _controlledReadableByteStream = arg0._controlledReadableByteStream;
  if (!arg0._closeRequested) {
    if ("readable" >= _controlledReadableByteStream._state) {
      if (arg0._queueTotalSize > 0) {
        arg0._closeRequested = true;
      } else {
        if (arg0._pendingPullIntos.length > 0) {
          const _pendingPullIntos = arg0._pendingPullIntos;
          const peekResult = _pendingPullIntos.peek();
          if (peekResult.bytesFilled % peekResult.elementSize <= 0) {
            const _TypeError = TypeError;
            const self = this;
            const self2 = this;
            const typeError = new TypeError("Insufficient bytes to fill elements in the given buffer");
            const _controlledReadableByteStream2 = arg0._controlledReadableByteStream;
            if ("readable" >= _controlledReadableByteStream2._state) {
              if (null < arg0._byobRequest) {
                arg0._byobRequest._associatedReadableByteStreamController = undefined;
                arg0._byobRequest._view = null;
                arg0._byobRequest = null;
              }
              const self3 = this;
              const tmp7 = closure_1_15;
              if (typeof closure_1_15 !== "function") {
                const merged = Object.assign();
              }
              if (self3 instanceof closure_0) {
                self3._cursor = 0;
                self3._size = 0;
                const obj = { _elements: null, _next: "childLanes" };
                obj._elements = [];
                self3._front = obj;
                self3._back = self3._front;
                self3._cursor = 0;
                self3._size = 0;
                arg0._pendingPullIntos = self3;
                const self6 = this;
                if (typeof tmp7 !== "function") {
                  const merged1 = Object.assign();
                }
                if (self6 instanceof tmp8) {
                  self6._cursor = 0;
                  self6._size = 0;
                  const obj1 = { _elements: null, _next: "childLanes" };
                  obj1._elements = [];
                  self6._front = obj1;
                  self6._back = self6._front;
                  self6._cursor = 0;
                  self6._size = 0;
                  arg0._queue = self6;
                  arg0._queueTotalSize = 0;
                  arg0._pullAlgorithm = undefined;
                  arg0._cancelAlgorithm = undefined;
                  closure_1_98(_controlledReadableByteStream2, typeError);
                } else {
                  const _TypeError3 = TypeError;
                  const self7 = this;
                  const self8 = this;
                  const typeError1 = new TypeError("Cannot call a class as a function");
                  throw typeError1;
                }
              } else {
                const _TypeError2 = TypeError;
                const self4 = this;
                const self5 = this;
                const typeError2 = new TypeError("Cannot call a class as a function");
                throw typeError2;
              }
            }
            throw typeError;
          }
        }
        arg0._pullAlgorithm = undefined;
        arg0._cancelAlgorithm = undefined;
        closure_1_97(_controlledReadableByteStream);
      }
    }
  }
}
