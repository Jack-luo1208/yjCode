function f761(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F5671 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  class DelayedFreeze {
    constructor(arg0) {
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
      effect = _default2.useEffect(function() { /* body not rendered: F9011 */ }, items);
      freeze1 = false;
      jsx = closure_1_2.jsx;
      Freeze = closure_1_1.Freeze;
      if (freeze) {
        freeze1 = tmp3;
      }
      return jsx(Freeze, { freeze: freeze1, children });
    }
  }
  closure_1 = require(dependencyMap[1]);
  closure_2 = require(dependencyMap[2]);
  closure_3 = DelayedFreeze;
}
