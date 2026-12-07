module.exports = function f943(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_5 = function isProtectedReactElement() {
  var arg0;

  const _Boolean = Boolean;
  let props = closure_2().isValidElement(arg0);
  if (props) {
    props = arg0.type === closure_3.Group;
  }
  if (props) {
    props = arg0.props;
  }
  if (props) {
    props = "guard" in arg0.props;
  }
  return _Boolean(props);

};
  const obj = {};
  Object.defineProperty(obj, "Protected", { get: function Protected() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "isProtectedReactElement", { get: function isProtectedReactElement() {

  return closure_5;

}, set: undefined });
  for (const key10019 in obj) {
    let tmp3 = key10019;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10019).get;
    let definePropertyResult1 = defineProperty(exports, key10019, obj1);
    continue;
  }
  const _module = require(885);
  closure_3 = _module;
  closure_4 = _module.Group;
}
