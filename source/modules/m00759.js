module.exports = function f761(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(50);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  class DelayedFreeze {
    constructor(global) {
      freeze = global.freeze;
      closure_129_0 = freeze;
      closure_129_1 = undefined;
      _default = closure_1_0.default;
      children = global.children;
      tmp = closure_1_0;
      state = _default.useState(false);
      [tmp3, ] = state;
      _default2 = tmp.default;
      items = [];
      items[0] = freeze;
      effect = _default2.useEffect(function() {

  closure_0 = setTimeout(function() {

  closure_1(closure_0);

}, 0);
  return () => {

  clearTimeout(closure_0);

};

}, items);
      freeze1 = false;
      jsx = closure_1_2.jsx;
      Freeze = closure_1_1.Freeze;
      if (freeze) {
        freeze1 = tmp3;
      }
      return jsx(Freeze, { freeze: freeze1, children });
    }
  }
  closure_1 = require(760);
  closure_2 = require(227);
  closure_3 = DelayedFreeze;
}
