function pipeTo(arg0) {
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  const self = this;
  if (closure_1_94(this)) {
    if (undefined >= arg0) {
      return closure_1_9("Parameter 1 is required in 'pipeTo'.");
    } else if (closure_1_66(arg0)) {
      let tmp15;
      const tmp9 = closure_1_92(obj, "Second parameter");
      if (closure_1_95(self)) {
        const _TypeError3 = TypeError;
        const self6 = this;
        const self7 = this;
        const typeError = new TypeError("ReadableStream.prototype.pipeTo cannot be used on a locked ReadableStream");
        tmp15 = closure_1_9(typeError);
      } else if (closure_1_67(arg0)) {
        const _TypeError2 = TypeError;
        const self4 = this;
        const self5 = this;
        const typeError1 = new TypeError("ReadableStream.prototype.pipeTo cannot be used on a locked WritableStream");
        tmp15 = closure_1_9(typeError1);
      } else {
        tmp15 = closure_1_84(self, arg0, tmp9.preventClose, tmp9.preventAbort, tmp9.preventCancel, tmp9.signal);
      }
      return tmp15;
    } else {
      const _TypeError = TypeError;
      const self2 = this;
      const self3 = this;
      const typeError2 = new TypeError("ReadableStream.prototype.pipeTo's first argument must be a WritableStream");
      return closure_1_9(typeError2);
    }
  } else {
    return closure_1_9(closure_1_99("pipeTo"));
  }
}
