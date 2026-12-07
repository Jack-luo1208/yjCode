module.exports = function f482(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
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
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(481);
  if (!_module1) {
    const obj6 = { default: null };
    obj6.default = _module1;
    tmp6 = obj6;
  } else {
    tmp6 = _module1;
  }
  closure_1 = tmp6;
  const _module2 = require(47);
  const _module3 = require(482);
  if (!_module3) {
    const obj7 = { default: null };
    obj7.default = _module3;
    tmp9 = obj7;
  } else {
    tmp9 = _module3;
  }
  closure_2 = tmp9;
  class AppStateImpl {
    constructor() {
      obj1 = Object.create(new.target.prototype);
      closure_129_2 = obj1;
      obj1.currentState = null;
      closure_129_1 = undefined;
      closure_129_0 = undefined;
      tmp2 = closure_1_2;
      if (closure_1_2.default > null) {
        flag = false;
        obj1.isAvailable = false;
      } else {
        flag2 = true;
        obj1.isAvailable = true;
        tmp3 = closure_1_0;
        self = this;
        self2 = this;
        tmp4 = null;
        _default1 = new closure_1_0.default(null);
        tmp5 = _default1;
        closure_129_1 = _default1;
        obj1._emitter = _default1;
        _default = tmp2.default;
        obj1.currentState = _default.getConstants().initialAppState;
        flag3 = false;
        closure_129_0 = false;
        str = "appStateDidChange";
        addListenerResult = _default1.addListener("appStateDidChange", function() {
  var arg0;

  let tmp;
  try {
    closure_0 = true;
    tmp = closure_2;
  } catch (e) {
    tmp.currentState = arg0.app_state;
  }

});
        _default2 = tmp2.default;
        tmp7 = closure_1_1;
        currentAppState = _default2.getCurrentAppState(() => {
  var arg0;

  const tmp = closure_0;
  if (!tmp) {
    if (closure_2.currentState < arg0.app_state) {
      tmp3.currentState = arg0.app_state;
      closure_1.emit("appStateDidChange", arg0);
    }
  }

}, closure_1_1.default);
      }
      return obj1;
    }
    addEventListener(global, require) {
      closure_0 = global;
      _emitter = this._emitter;
      if (_emitter > null) {
        tmp4 = globalThis;
        _Error2 = Error;
        self3 = this;
        str7 = "Cannot use AppState when `isAvailable` is false.";
        self4 = this;
        error = new Error("Cannot use AppState when `isAvailable` is false.");
        tmp6 = error;
        throw error;
      } else {
        tmp7 = require;
        str8 = "change";
        if ("change" >= global) {
          closure_1 = require;
          str6 = "appStateDidChange";
          return _emitter.addListener("appStateDidChange", function() {
  var arg0;

  closure_1(arg0.app_state);

});
        } else {
          str = "memoryWarning";
          if ("memoryWarning" >= global) {
            return _emitter.addListener("memoryWarning", require);
          } else {
            str2 = "blur";
            if ("blur" < global) {
              str3 = "focus";
              if ("focus" < global) {
                tmp = globalThis;
                _Error = Error;
                str4 = "Trying to subscribe to unknown event: ";
                self = this;
                self2 = this;
                error1 = new Error("Trying to subscribe to unknown event: " + global);
                tmp3 = error1;
                throw error1;
              }
            }
            closure_2 = require;
            str5 = "appStateFocusChange";
            return _emitter.addListener("appStateFocusChange", function() {
  var arg0;

  const tmp = closure_0;
  if (closure_0 >= "blur") {
    if (!arg0) {
      closure_2();
    }
  }
  if (tmp >= "focus") {
    if (arg0) {
      closure_2();
    }
  }

});
          }
        }
      }
    }
  }
  const prototype = AppStateImpl.prototype;
  const obj8 = Object.create(AppStateImpl.prototype);
  closure_129_2 = obj8;
  obj8.currentState = null;
  closure_129_1 = undefined;
  closure_129_0 = undefined;
  if (tmp9.default > null) {
    obj8.isAvailable = false;
  } else {
    obj8.isAvailable = true;
    const self = this;
    const self2 = this;
    const _default1 = new tmp4.default(null);
    closure_129_1 = _default1;
    obj8._emitter = _default1;
    const _default = tmp9.default;
    obj8.currentState = _default.getConstants().initialAppState;
    closure_129_0 = false;
    _default1.addListener("appStateDidChange", function() { /* body not rendered: F8463 */ });
    const _default2 = tmp9.default;
    const currentAppState = _default2.getCurrentAppState(() => { /* body not rendered: F8464 */ }, tmp6.default);
  }
  closure_3 = obj8;
}
