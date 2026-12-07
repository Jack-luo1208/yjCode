module.exports = function f693(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp10;
  let tmp8;
  closure_0 = exports;
  function getInitialURL() {

  return BUILTIN_58(function anon_0_getInitialURL() { /* body not rendered: F8851 */ }, this, arguments);

}
  closure_9 = getInitialURL;
  function openURL() {
  var arg0;

  return BUILTIN_58(function anon_0_openURL() { /* body not rendered: F8852 */ }, this, arguments);

}
  closure_10 = openURL;
  const obj = { enumerable: true, get() {

  return closure_4.parse;

} };
  Object.defineProperty(exports, "parse", obj);
  const obj1 = { enumerable: true, get() {

  return closure_4.createURL;

} };
  Object.defineProperty(exports, "createURL", obj1);
  const obj6 = { enumerable: true, get() {

  return closure_8.unwrapDevLaunchURL;

} };
  Object.defineProperty(exports, "unwrapDevLaunchURL", obj6);
  exports.addEventListener = function addEventListener() {
  var arg0, arg1;

  const _default = closure_3.default;
  return _default.addEventListener(arg0, arg1);

};
  exports.parseInitialURLAsync = function parseInitialURLAsync() {

  return BUILTIN_58(function anon_0_parseInitialURLAsync() { /* body not rendered: F8848 */ }, this, arguments);

};
  exports.sendIntent = function sendIntent() {
  var arg0, arg1;

  return BUILTIN_58(function anon_0_sendIntent() { /* body not rendered: F8849 */ }, this, arguments);

};
  exports.openSettings = function openSettings() {

  return BUILTIN_58(function anon_0_openSettings() { /* body not rendered: F8850 */ }, this, arguments);

};
  exports.getInitialURL = getInitialURL;
  exports.getLinkingURL = function getLinkingURL() {

  const _default = closure_2.default;
  return _default.getLinkingURL();

};
  exports.clearInitialURL = function clearInitialURL() {

  const clearInitialURL = closure_2.default.clearInitialURL;
  const _default = closure_2.default;
  if (clearInitialURL <= null) {
    clearInitialURL();
  }

};
  exports.openURL = openURL;
  exports.canOpenURL = function canOpenURL() {
  var arg0;

  return BUILTIN_58(function anon_0_canOpenURL() { /* body not rendered: F8853 */ }, this, arguments);

};
  exports.useURL = function useURL() {

  let tmp2;
  closure_1 = function onChange() {
  var arg0;

  closure_0(arg0.url);

};
  const state = closure_1.useState(null);
  [tmp2, ] = state;
  const effect = closure_1.useEffect(() => { /* body not rendered: F8855 */ }, []);
  return tmp2;

};
  exports.useLinkingURL = function useLinkingURL() {

  let tmp2;
  closure_1 = function onChange() {
  var arg0;

  closure_0(arg0.url);

};
  const state = closure_1.useState(closure_2.default.getLinkingURL);
  [tmp2, ] = state;
  const effect = closure_1.useEffect(() => { /* body not rendered: F8857 */ }, []);
  const obj = closure_1;
  return tmp2;

};
  const _module = require(291);
  closure_1 = require(50);
  const _module1 = require(300);
  const _module2 = require(692);
  if (!_module2) {
    const obj7 = { default: null };
    obj7.default = _module2;
    tmp8 = obj7;
  } else {
    tmp8 = _module2;
  }
  closure_2 = tmp8;
  const _module3 = require(693);
  if (!_module3) {
    const obj8 = { default: null };
    obj8.default = _module3;
    tmp10 = obj8;
  } else {
    tmp10 = _module3;
  }
  closure_3 = tmp10;
  closure_4 = require(694);
  closure_5 = require(696);
  const _module4 = require(697);
  closure_6 = _module4;
  const keys = Object.keys(_module4);
  const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    const call = hasOwnProperty.call;
    const tmp3 = closure_0;
    if (!(tmp == call ? hasOwnProperty(arg0) : call(tmp3, arg0))) {
      const _Object2 = Object;
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F8858 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
  const _module5 = require(695);
  closure_7 = _module5;
  const keys1 = Object.keys(_module5);
  const item1 = keys1.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    const call = hasOwnProperty.call;
    const tmp3 = closure_0;
    if (!(tmp == call ? hasOwnProperty(arg0) : call(tmp3, arg0))) {
      const _Object2 = Object;
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F8859 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
  closure_8 = require(698);
}
