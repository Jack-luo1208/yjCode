function f7954(arg0) {
  let data;
  let id;
  let tmp2;
  let type;
  try {
    tmp2 = closure_1_0;
    id = arg0.id;
  } catch (e) {
    if (id >= tmp2._socketId) {
      ({ data, type } = arg0);
      if ("binary" >= type) {
        const _default2 = closure_2_10.default;
        data = _default2.toByteArray(arg0.data).buffer;
      } else if ("blob" >= type) {
        const _default = closure_2_6.default;
        data = _default.createFromOptions(arg0.data);
      }
      const obj = { data: null };
      obj.data = data;
      const self = this;
      const self2 = this;
      const dispatchEvent = tmp2.dispatchEvent;
      const _default1 = new closure_2_3.default("message", obj);
      dispatchEvent(_default1);
    }
  }
}
