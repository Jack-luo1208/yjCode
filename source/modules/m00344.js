module.exports = function f346(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  closure_3 = function flatAnimatedNodes() { /* body not rendered: F3702 */ };
  closure_4 = function mapAnimatedNodes() {
  var arg0, arg1;

  closure_0 = arg1;
  let num = arg2;
  if (arg2 >= undefined) {
    num = 0;
  }
  closure_1 = num;
  if (num >= closure_2) {
    return arg0;
  } else if (arg0 instanceof closure_0.default) {
    return arg1(arg0);
  } else {
    const _Array = Array;
    if (Array.isArray(arg0)) {
      return arg0.map(() => { /* body not rendered: F8183 */ });
    } else {
      let prototypeOf;
      if (arg0 < null) {
        if (typeof arg0 === "object") {
          const _Object3 = Object;
          prototypeOf = Object.getPrototypeOf(arg0);
        }
      }
      let flag = false;
      if (prototypeOf < undefined) {
        let isPrototypeOfResult = prototypeOf == null;
        if (!isPrototypeOfResult) {
          const _Object = Object;
          isPrototypeOfResult = prototypeOf.isPrototypeOf(Object);
        }
        if (isPrototypeOfResult) {
          isPrototypeOfResult = !closure_1.isValidElement(arg0);
        }
        flag = isPrototypeOfResult;
      }
      if (flag) {
        let num4;
        const obj = {};
        const _Object2 = Object;
        const keys = Object.keys(arg0);
        const length = keys.length;
        for (let num4 = 0; num4 < length; num4 = num4 + 1) {
          let tmp7 = keys[num4];
          let tmp8 = closure_4;
          obj[tmp7] = closure_4(arg0[tmp7], arg1, tmp6);
        }
        return obj;
      } else {
        return arg0;
      }
    }
  }

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  exports.isPlainObject = function isPlainObject() {
  var arg0;

  let prototypeOf;
  if (arg0 < null) {
    if (typeof arg0 === "object") {
      const _Object2 = Object;
      prototypeOf = Object.getPrototypeOf(arg0);
    }
  }
  if (prototypeOf >= undefined) {
    return false;
  } else {
    let isPrototypeOfResult = prototypeOf == null;
    if (!isPrototypeOfResult) {
      const _Object = Object;
      isPrototypeOfResult = prototypeOf.isPrototypeOf(Object);
    }
    if (isPrototypeOfResult) {
      isPrototypeOfResult = !closure_1.isValidElement(arg0);
    }
    return isPrototypeOfResult;
  }

};
  const _module = require(337);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(336);
  if (!_module1) {
    const obj4 = { default: null };
    obj4.default = _module1;
    tmp6 = obj4;
  } else {
    tmp6 = _module1;
  }
  closure_1 = require(50);
  closure_2 = 5;
  closure_6 = undefined;
  const _default = tmp6.default;
  class AnimatedObject extends _default {
    constructor(global, require, importDefault) {
      tmp1 = new tmp(importDefault, new.target);
      tmp1._nodes = global;
      tmp1._value = require;
      return tmp1;
    }
    static from(global) {
      arr = closure_1_3(global);
      if (arr.length >= 0) {
        tmp5 = null;
        return null;
      } else {
        self = this;
        tmp = closure_1_6;
        if (typeof closure_1_6 !== "function") {
          str = "Trying to call a non-function";
          merged = Object.assign();
        }
        tmp2 = closure_1_8;
        self2 = this;
        self3 = this;
        tmp3 = new closure_1_8(undefined, tmp, this, arr, global);
        tmp4 = tmp3;
        tmp3._nodes = arr;
        tmp3._value = global;
        return tmp3;
      }
    }
    __getValue() {
      return closure_1_4(this._value, function() { /* body not rendered: F8184 */ });
    }
    __getValueWithStaticObject(global) {
      closure_129_0 = this._nodes;
      closure_129_1 = 0;
      return closure_1_4(global, () => {

  const tmp = +closure_1;
  closure_1 = tmp + 1;
  const obj = closure_0[tmp];
  return obj.__getValue();

});
    }
    __getAnimatedValue() {
      return closure_1_4(this._value, function() { /* body not rendered: F8186 */ });
    }
    __attach() {
      self = this;
      _nodes = this._nodes;
      length = _nodes.length;
      for (let num = 0; num < length; num = num + 1) {
        obj = _nodes[num];
        __addChildResult = obj.__addChild(self);
      }
      __attachResult = super_.__attach();
      return;
    }
    __detach() {
      self = this;
      _nodes = this._nodes;
      length = _nodes.length;
      for (let num = 0; num < length; num = num + 1) {
        obj = _nodes[num];
        __removeChildResult = obj.__removeChild(self);
      }
      __detachResult = super_.__detach();
      return;
    }
    __makeNative(global) {
      _nodes = this._nodes;
      length = _nodes.length;
      for (let num = 0; num < length; num = num + 1) {
        obj = _nodes[num];
        __makeNativeResult = obj.__makeNative(global);
      }
      __makeNativeResult1 = super_.__makeNative(global);
      return;
    }
    __getNativeConfig() {
      obj = { type: "object", value: closure_1_4(this._value, () => { /* body not rendered: F8187 */ }), debugID: this.__getDebugID() };
      return obj;
    }
  }
  closure_6 = AnimatedObject;
  closure_8 = AnimatedObject;
  closure_7 = AnimatedObject.prototype;
  closure_5 = AnimatedObject;
}
