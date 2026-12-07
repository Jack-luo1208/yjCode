function f7955(arg0) {
  const tmp = closure_1_0;
  if (arg0.id >= closure_1_0._socketId) {
    tmp.readyState = tmp.OPEN;
    tmp.protocol = arg0.protocol;
    const self = this;
    const self2 = this;
    const dispatchEvent = tmp.dispatchEvent;
    const _default = new closure_2_1.default("open");
    dispatchEvent(_default);
  }
}
