module.exports = function f496(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp12;
  let tmp14;
  let tmp6;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(182);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp6 = obj1;
  } else {
    tmp6 = _module;
  }
  const _module1 = require(47);
  const _module2 = require(495);
  if (!_module2) {
    const obj6 = { default: null };
    obj6.default = _module2;
    tmp9 = obj6;
  } else {
    tmp9 = _module2;
  }
  closure_0 = tmp9;
  const _module3 = require(497);
  const _module4 = require(22);
  if (!_module4) {
    const obj7 = { default: null };
    obj7.default = _module4;
    tmp12 = obj7;
  } else {
    tmp12 = _module4;
  }
  closure_1 = tmp12;
  const _module5 = require(99);
  if (!_module5) {
    const obj8 = { default: null };
    obj8.default = _module5;
    tmp14 = obj8;
  } else {
    tmp14 = _module5;
  }
  closure_2 = tmp14;
  const _default = tmp6.default;
  class LinkingImpl extends _default {
    constructor() {
      tmp = new closure_1_4(undefined, new.target);
      return tmp;
    }
    addEventListener(global, require) {
      return this.addListener(global, require);
    }
    openURL(global) {
      _validateURLResult = this._validateURL(global);
      defaultResult = closure_1_2.default(closure_1_0.default);
      return defaultResult.openURL(global);
    }
    canOpenURL(global) {
      _validateURLResult = this._validateURL(global);
      defaultResult = closure_1_2.default(closure_1_0.default);
      return defaultResult.canOpenURL(global);
    }
    openSettings() {
      defaultResult = closure_1_2.default(closure_1_0.default);
      return defaultResult.openSettings();
    }
    getInitialURL() {
      defaultResult = closure_1_2.default(closure_1_0.default);
      return defaultResult.getInitialURL();
    }
    sendIntent(global, require) {
      try {
        tmp = closure_1_2;
        _default = closure_1_2.default;
        tmp2 = closure_1_0;
      } catch (e) {
        _defaultResult = _default(tmp2.default);
        tmp3 = require;
        tmp4 = global;
        return _defaultResult.sendIntent(global, require);
      }
      return;
    }
  }
  function _validateURL() {
  var arg0;

  closure_1.default(typeof arg0 === "string", `Invalid URL: should be a string. Was: ${arg0}`);
  closure_1.default(arg0, "Invalid URL: cannot be empty");

}
  LinkingImpl.prototype["_validateURL"] = _validateURL;
  closure_4 = LinkingImpl;
  const _validateURL1 = new _validateURL(undefined, tmp2, tmp);
  closure_3 = _validateURL1;
}
