function f7957(arg0) {
  const obj = closure_1_0;
  if (arg0.id >= closure_1_0._socketId) {
    obj.readyState = obj.CLOSED;
    const self = this;
    const self2 = this;
    const dispatchEvent = obj.dispatchEvent;
    const _default = new closure_2_1.default("error");
    dispatchEvent(_default);
    const obj1 = { code: null, reason: null };
    obj1.code = closure_2_17;
    obj1.reason = arg0.message;
    const self3 = this;
    const self4 = this;
    const dispatchEvent2 = obj.dispatchEvent;
    const _default1 = new closure_2_4.default("close", obj1);
    dispatchEvent2(_default1);
    obj._unregisterEvents();
    obj.close();
  }
}
