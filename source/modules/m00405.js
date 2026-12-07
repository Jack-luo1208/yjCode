module.exports = function f407(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  let tmp8;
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
  const _module1 = require(406);
  if (!_module1) {
    const obj6 = { default: null };
    obj6.default = _module1;
    tmp6 = obj6;
  } else {
    tmp6 = _module1;
  }
  closure_1 = tmp6;
  const _module2 = require(404);
  if (!_module2) {
    const obj7 = { default: null };
    obj7.default = _module2;
    tmp8 = obj7;
  } else {
    tmp8 = _module2;
  }
  closure_2 = tmp8;
  const _module3 = require(47);
  const _module4 = require(407);
  class KeyboardImpl {
    constructor() {
      try {
        tmp = new.target;
        prototype = new.target.prototype;
      } catch (e) {
        obj = Object.create(prototype);
        closure_129_0 = obj;
        self = this;
        tmp2 = null;
        self2 = this;
        _default = new closure_1_0.default(null);
        tmp4 = _default;
        obj._emitter = _default;
        str = "keyboardDidShow";
        addListenerResult = obj.addListener("keyboardDidShow", function() {
  var arg0;

  closure_0._currentlyShowing = arg0;

});
        str2 = "keyboardDidHide";
        addListenerResult1 = obj.addListener("keyboardDidHide", function() {
  var arg0;

  closure_0._currentlyShowing = null;

});
        return obj;
      }
      return;
    }
    addListener(global, require, importDefault) {
      _emitter = this._emitter;
      return _emitter.addListener(global, require);
    }
    removeAllListeners(global) {
      _emitter = this._emitter;
      removeAllListenersResult = _emitter.removeAllListeners(global);
      return;
    }
    dismiss() {
      defaultResult = closure_1_2.default();
      return;
    }
    isVisible() {
      return this._currentlyShowing;
    }
    metrics() {
      _currentlyShowing = this._currentlyShowing;
      endCoordinates = undefined;
      if (_currentlyShowing != null) {
        endCoordinates = _currentlyShowing.endCoordinates;
      }
      return endCoordinates;
    }
    scheduleLayoutAnimation(global) {
      ({ duration, easing } = global);
      if (duration <= null) {
        num = 0;
        if (duration < 0) {
          _default = closure_1_1.default;
          obj = { duration: null, update: null };
          obj.duration = duration;
          obj1 = { duration: null, type: null };
          obj1.duration = duration;
          str = easing != null;
          configureNext = _default.configureNext;
          if (str) {
            str = closure_1_1.default.Types[easing];
          }
          if (!str) {
            str = "keyboard";
          }
          obj1.type = str;
          obj.update = obj1;
          configureNextResult = configureNext(obj);
        }
      }
      return;
    }
  }
  const prototype = KeyboardImpl.prototype;
  const obj8 = Object.create(KeyboardImpl.prototype);
  closure_129_0 = obj8;
  obj8._emitter = new tmp4.default(null);
  const _default = new tmp4.default(null);
  obj8.addListener("keyboardDidShow", function() { /* body not rendered: F8358 */ });
  obj8.addListener("keyboardDidHide", function() { /* body not rendered: F8359 */ });
  closure_3 = obj8;
}
