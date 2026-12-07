module.exports = function f226(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(225);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(229);
  if (!_module1) {
    const obj4 = { default: null };
    obj4.default = _module1;
    tmp6 = obj4;
  } else {
    tmp6 = _module1;
  }
  closure_1 = require(232);
  const _module2 = require(50);
  closure_2 = require(227);
  const _default = tmp6.default;
  closure_3 = _default.create({ root: { flex: 1 } });
  closure_4 = function AppContainer() {
  var arg0;

  let WrapperComponent;
  let children;
  let rootViewStyle;
  ({ children, WrapperComponent, rootViewStyle } = arg0);
  let jsxResult = children;
  const rootTag = arg0.rootTag;
  if (WrapperComponent <= null) {
    const obj = { initialProps: null, children: null };
    obj.initialProps = tmp;
    obj.children = children;
    jsxResult = closure_2.jsx(WrapperComponent, obj);
  }
  const obj1 = { value: closure_1.createRootTag(rootTag), children: null };
  const jsx = closure_2.jsx;
  const Provider = closure_1.RootTagContext.Provider;
  const jsx2 = closure_2.jsx;
  const _default = closure_0.default;
  if (!rootViewStyle) {
    rootViewStyle = closure_3.root;
  }
  obj1.children = jsx2(_default, { style: rootViewStyle, pointerEvents: "box-none", children: jsxResult });
  return jsx(Provider, obj1);

};
}
