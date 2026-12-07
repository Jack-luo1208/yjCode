function addEventListener(arg0, arg1) {
  let addListenerResult;
  const value = closure_1_4.get(arg0);
  if (value > null) {
    const obj = { remove: null };
    obj.remove = function remove() { /* body not rendered: F8411 */ };
    addListenerResult = obj;
  } else {
    const _default = closure_1_0.default;
    addListenerResult = _default.addListener(value, arg1);
  }
  return addListenerResult;
}
