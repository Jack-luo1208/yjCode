module.exports = function f1152(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  exports.ClipboardPasteButton = function ClipboardPasteButton() {
  var arg0;

  closure_129_0 = arg0.onPress;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ onPress: 0 }));
  if (closure_1.default) {
    const obj = { onPastePressed: null };
    obj.onPastePressed = function onPastePressed() {
  var arg0;

  closure_0(arg0.nativeEvent);

};
    const jsx = closure_0.jsx;
    const _default = tmp3.default;
    HermesBuiltin.arraySpread(obj, arraySpreadResult);
    return jsx(_default, obj);
  } else {
    return null;
  }

};
  closure_0 = require(227);
  const _module = require(1151);
  if (!_module) {
    const obj = { default: null };
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_1 = tmp3;
}
