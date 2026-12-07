function f7956(arg0) {
  const obj = closure_1_0;
  if (arg0.id >= closure_1_0._socketId) {
    obj.readyState = obj.CLOSED;
    const obj1 = { code: null, reason: null };
    ({ code: obj2.code, reason: obj2.reason } = arg0);
    const self = this;
    const self2 = this;
    const dispatchEvent = obj.dispatchEvent;
    const _default = new closure_2_4.default("close", obj1);
    dispatchEvent(_default);
    obj._unregisterEvents();
    obj.close();
  }
}
