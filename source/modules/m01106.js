module.exports = function f1108(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  exports.ScrollViewMarker = function ScrollViewMarker() {
  var arg0;

  const scrollEdgeEffects = arg0.scrollEdgeEffects;
  let left;
  const jsx = closure_1.jsx;
  const _default = closure_0.default;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ scrollEdgeEffects: 0 }));
  if (scrollEdgeEffects != null) {
    left = scrollEdgeEffects.left;
  }
  const obj = { leftScrollEdgeEffect: left, topScrollEdgeEffect: null, rightScrollEdgeEffect: null, bottomScrollEdgeEffect: null };
  let top;
  if (scrollEdgeEffects != null) {
    top = scrollEdgeEffects.top;
  }
  obj.topScrollEdgeEffect = top;
  let right;
  if (scrollEdgeEffects != null) {
    right = scrollEdgeEffects.right;
  }
  obj.rightScrollEdgeEffect = right;
  let bottom;
  if (scrollEdgeEffects != null) {
    bottom = scrollEdgeEffects.bottom;
  }
  obj.bottomScrollEdgeEffect = bottom;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  return jsx(_default, obj);

};
  const _module = require(50);
  const _module1 = require(1107);
  if (!_module1) {
    const obj = { default: null };
    obj.default = _module1;
    tmp4 = obj;
  } else {
    tmp4 = _module1;
  }
  closure_0 = tmp4;
  closure_1 = require(227);
}
