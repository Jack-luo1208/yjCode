module.exports = function f784(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp7;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(50);
  const _module1 = require(300);
  const _module2 = require(223);
  const _module3 = require(783);
  if (!_module3) {
    const obj1 = { default: null };
    obj1.default = _module3;
    tmp7 = obj1;
  } else {
    tmp7 = _module3;
  }
  closure_0 = tmp7;
  closure_1 = require(227);
  closure_2 = function DebugContainer() {
  var arg0;

  let contentStyle;
  let style;
  ({ contentStyle, style } = arg0);
  const obj = { style: null };
  const items = [, ];
  items[0] = style;
  items[1] = contentStyle;
  obj.style = items;
  const jsx = closure_1.jsx;
  const _default = closure_0.default;
  HermesBuiltin.arraySpread(obj, HermesBuiltin.arraySpread({}, arg0, Object.assign({ contentStyle: 0, style: 0 })));
  return jsx(_default, obj);

};
}
