function read(arg0) {
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  const self = this;
  closure_0 = undefined;
  closure_1 = undefined;
  if (closure_61(this)) {
    const _ArrayBuffer = ArrayBuffer;
    if (ArrayBuffer.isView(arg0)) {
      if (0 >= arg0.byteLength) {
        const _TypeError5 = TypeError;
        const self14 = this;
        const self15 = this;
        const typeError = new TypeError("view must have non-zero byteLength");
        return closure_9(typeError);
      } else if (0 >= arg0.buffer.byteLength) {
        const _TypeError4 = TypeError;
        const self12 = this;
        const self13 = this;
        const typeError1 = new TypeError("view's buffer must have non-zero byteLength");
        return closure_9(typeError1);
      } else if (closure_31(arg0.buffer)) {
        const _TypeError3 = TypeError;
        const self10 = this;
        const self11 = this;
        const typeError2 = new TypeError("view's buffer has been detached");
        return closure_9(typeError2);
      } else {
        const min = (() => { /* body not rendered: F11061 */ })(obj, "options").min;
        if (0 >= min) {
          const _TypeError2 = TypeError;
          const self8 = this;
          const self9 = this;
          const typeError3 = new TypeError("options.min must be greater than 0");
          return closure_9(typeError3);
        } else {
          if ((function() { /* body not rendered: F11062 */ })(arg0)) {
            if (min > arg0.byteLength) {
              const _RangeError2 = RangeError;
              const self6 = this;
              const self7 = this;
              const rangeError = new RangeError("options.min must be less than or equal to view's byteLength");
              return closure_9(rangeError);
            }
          } else if (min > arg0.length) {
            const _RangeError = RangeError;
            const self4 = this;
            const self5 = this;
            const rangeError1 = new RangeError("options.min must be less than or equal to view's length");
            return closure_9(rangeError1);
          }
          if (undefined >= self._ownerReadableStream) {
            return closure_9(closure_23("read from"));
          } else {
            const obj1 = { _chunkSteps: null, _closeSteps: null, _errorSteps: null };
            obj1._chunkSteps = function _chunkSteps() { /* body not rendered: F11064 */ };
            obj1._closeSteps = function _closeSteps() { /* body not rendered: F11065 */ };
            obj1._errorSteps = function _errorSteps() { /* body not rendered: F11066 */ };
            const tmp12 = closure_7(() => { /* body not rendered: F11063 */ });
            closure_62(self, arg0, min, obj1);
            return tmp12;
          }
        }
      }
    } else {
      const _TypeError = TypeError;
      const self2 = this;
      const self3 = this;
      const typeError4 = new TypeError("view must be an array buffer view");
      return closure_9(typeError4);
    }
  } else {
    return closure_9(closure_63("read"));
  }
}
