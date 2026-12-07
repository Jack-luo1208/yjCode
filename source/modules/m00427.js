module.exports = function f429(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  let tmp8;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(428);
  const _module1 = require(229);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  const _module2 = require(47);
  const _module3 = require(429);
  if (!_module3) {
    const obj4 = { default: null };
    obj4.default = _module3;
    tmp8 = obj4;
  } else {
    tmp8 = _module3;
  }
  closure_0 = tmp8;
  const _module4 = require(430);
  const _module5 = require(50);
  const _module6 = require(227);
  const _default = tmp5.default;
  _default.create({ container: { position: "absolute" }, safeAreaView: { flex: 1 } });
  closure_1 = function InputAccessoryView() {
  var arg0;

  const width = closure_0.default().width;
  console.warn("<InputAccessoryView> is only supported on iOS.");
  return null;

};
}
