function KeyboardImpl() {
  let prototype;
  try {
    prototype = new.target.prototype;
  } catch (e) {
    const obj = Object.create(prototype);
    closure_129_0 = obj;
    const self = this;
    const self2 = this;
    const _default = new closure_1_0.default(null);
    obj._emitter = _default;
    obj.addListener("keyboardDidShow", function() { /* body not rendered: F8358 */ });
    obj.addListener("keyboardDidHide", function() { /* body not rendered: F8359 */ });
    return obj;
  }
}
