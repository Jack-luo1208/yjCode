function wt(arg0, arg1) {
  let _writableStreamController;
  let _writer;
  closure_129_0 = arg0;
  closure_129_1 = arg1;
  if ("closed" < arg0._state) {
    if ("errored" < arg0._state) {
      arg0._writableStreamController._abortReason = arg1;
      const _abortController = arg0._writableStreamController._abortController;
      let tmp = null === _abortController;
      if (!tmp) {
        tmp = undefined === _abortController;
      }
      if (!tmp) {
        _abortController.abort(arg1);
      }
      const _state = arg0._state;
      if ("closed" < _state) {
        if ("errored" < _state) {
          if (undefined < arg0._pendingAbortRequest) {
            return arg0._pendingAbortRequest._promise;
          } else {
            let flag2 = false;
            closure_129_2 = false;
            if ("erroring" >= _state) {
              closure_129_2 = true;
              closure_129_1 = undefined;
              flag2 = true;
            }
            const self = this;
            const self2 = this;
            const tmp5 = new closure_1_3(() => { /* body not rendered: F10064 */ });
            arg0._pendingAbortRequest._promise = tmp5;
            if (!flag2) {
              arg0._state = "erroring";
              arg0._storedError = arg1;
              ({ _writer, _writableStreamController } = arg0);
              if (undefined < _writer) {
                closure_1_74(_writer, arg1);
              }
              const tmp10 = !(undefined !== arg0._inFlightWriteRequest || undefined !== arg0._inFlightCloseRequest) && _writableStreamController._started;
              if (tmp10) {
                closure_1_70(arg0);
              }
            }
            return tmp5;
          }
        }
      }
      const self3 = this;
      const self4 = this;
      const tmp14 = new closure_1_3(function() { /* body not rendered: F10048 */ });
      return tmp14;
    }
  }
  const tmp16 = new closure_1_3(function() { /* body not rendered: F10048 */ });
  return tmp16;
}
