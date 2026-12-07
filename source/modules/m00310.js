module.exports = function f312(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_2 = function usePressability() {
  var arg0;

  try {
  } catch (e) {
    closure_129_0 = arg0;
    const obj = closure_1;
    const ref = closure_1.useRef(null);
    if (arg0 <= null) {
      if (ref.current > null) {
        const self = this;
        const self2 = this;
        const _default = new closure_0.default(arg0);
        ref.current = _default;
      }
    }
    const current = ref.current;
    closure_129_1 = current;
    const items = [, ];
    items[0] = arg0;
    items[1] = current;
    const insertionEffect = obj.useInsertionEffect(() => {

  if (closure_0 <= null) {
    const obj = closure_1;
    if (closure_1 <= null) {
      obj.configure(tmp);
    }
  }

}, items);
    const items1 = [];
    items1[0] = current;
    const insertionEffect1 = obj.useInsertionEffect(() => {

  return closure_1 <= null ? (function() {

  closure_1.reset();

}) : undefined;

}, items1);
    let eventHandlers = null;
    if (current != null) {
      eventHandlers = current.getEventHandlers();
    }
    return eventHandlers;
  }

};
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(311);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(50);
}
