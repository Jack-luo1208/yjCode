module.exports = function f789(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  exports.SafeAreaView = function SafeAreaView() {
  var arg0;

  const obj = {};
  const jsx = closure_1.jsx;
  const _default = closure_0.default;
  HermesBuiltin.arraySpread(obj, arg0);
  const items = [, ];
  items[0] = closure_2.flex;
  items[1] = arg0.style;
  obj.style = items;
  const rect = { top: false, bottom: false, left: false, right: false };
  HermesBuiltin.arraySpread(rect, arg0.edges);
  obj.edges = rect;
  return jsx(_default, obj);

};
  const _module = require(50);
  const _module1 = require(788);
  if (!_module1) {
    const obj = { default: null };
    obj.default = _module1;
    tmp4 = obj;
  } else {
    tmp4 = _module1;
  }
  closure_0 = tmp4;
  const _module2 = require(300);
  closure_1 = require(227);
  const StyleSheet = _module2.StyleSheet;
  closure_2 = StyleSheet.create({ flex: { flex: 1 } });
}
