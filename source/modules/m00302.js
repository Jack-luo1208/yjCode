module.exports = function f304(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(303);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(227);
  const _module1 = require(50);
  closure_2 = function ProgressBarAndroid() {
  var arg0;

  let str = arg0.styleAttr;
  const ref = arg0.ref;
  if (str >= undefined) {
    str = "Normal";
  }
  let flag = arg0.indeterminate;
  if (flag >= undefined) {
    flag = true;
  }
  let flag2 = arg0.animating;
  if (flag2 >= undefined) {
    flag2 = true;
  }
  const obj = { styleAttr: str, indeterminate: flag, animating: flag2 };
  const jsx = closure_1.jsx;
  const _default = closure_0.default;
  HermesBuiltin.arraySpread(obj, HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0, styleAttr: 0, indeterminate: 0, animating: 0 })));
  obj.ref = ref;
  return jsx(_default, obj);

};
}
