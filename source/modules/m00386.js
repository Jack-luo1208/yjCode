module.exports = function f388(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  exports.unstable_setImageComponentDecorator = function unstable_setImageComponentDecorator() {
  var arg0;

  closure_2 = arg0;

};
  exports.unstable_getImageComponentDecorator = function unstable_getImageComponentDecorator() {

  return closure_2;

};
  exports.unstable_registerImageAttachedCallback = function unstable_registerImageAttachedCallback() {
  var arg0;

  closure_3.add(arg0);

};
  exports.unstable_unregisterImageAttachedCallback = function unstable_unregisterImageAttachedCallback() {
  var arg0;

  closure_3.delete(arg0);

};
  exports.useWrapRefWithImageAttachedCallbacks = function useWrapRefWithImageAttachedCallbacks() {
  var arg0;

  closure_0 = closure_1.useRef([]);
  const ref = closure_1.useRef(null);
  if (ref.current > null) {
    ref.current = function current() { /* body not rendered: F8304 */ };
  }
  return closure_0.default(arg0, ref.current);

};
  const _module = require(356);
  if (!_module) {
    const obj = { default: null };
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_0 = tmp3;
  closure_1 = require(50);
  closure_3 = new Set();
  const set = new Set();
}
