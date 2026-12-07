module.exports = function f440(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  closure_2 = function LayoutConformance() {
  var arg0;

  const obj = {};
  const jsx = closure_1.jsx;
  const _default = closure_0.default;
  HermesBuiltin.arraySpread(obj, arg0);
  obj.style = closure_3.container;
  return jsx(_default, obj);

};
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(229);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _module1 = require(439);
  if (!_module1) {
    const obj4 = { default: null };
    obj4.default = _module1;
    tmp6 = obj4;
  } else {
    tmp6 = _module1;
  }
  closure_0 = tmp6;
  const _module2 = require(50);
  closure_1 = require(227);
  const _default = tmp4.default;
  closure_3 = _default.create({ container: { display: "contents" } });
}
