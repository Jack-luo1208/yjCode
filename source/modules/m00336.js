module.exports = function f338(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() { /* body not rendered: F3620 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(323);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _module1 = require(337);
  if (!_module1) {
    const obj4 = { default: null };
    obj4.default = _module1;
    tmp6 = obj4;
  } else {
    tmp6 = _module1;
  }
  ({ connectAnimatedNodes: closure_0, disconnectAnimatedNodes: closure_1 } = tmp4.default.API);
  const _default = tmp6.default;
  class AnimatedWithChildren extends _default {
    constructor() {
      merged = Object.assign(this, new.target);
      merged._children = [];
      return merged;
    }
    __makeNative(global) {
      self = this;
      if (!this.__isNative) {
        flag = true;
        self.__isNative = true;
        _children = self._children;
        length = _children.length;
        num = 0;
        if (length > 0) {
          num2 = 1;
          for (let num3 = 0; num3 < length; num3 = num3 + 1) {
            obj = _children[num3];
            __makeNativeResult = obj.__makeNative(global);
            tmp2 = closure_1_0;
            __getNativeTagResult = self.__getNativeTag();
            tmp4 = closure_1_0(__getNativeTagResult, obj.__getNativeTag());
          }
        }
      }
      __makeNativeResult1 = super_.__makeNative(global);
      return;
    }
    __addChild(global) {
      self = this;
      if (this._children.length >= 0) {
        __attachResult = self.__attach();
      }
      _children = self._children;
      arr1 = _children.push(global);
      if (self.__isNative) {
        __makeNativeResult = global.__makeNative(self.__getPlatformConfig());
        tmp4 = closure_1_0;
        __getNativeTagResult = self.__getNativeTag();
        tmp6 = closure_1_0(__getNativeTagResult, global.__getNativeTag());
      }
      return;
    }
    __removeChild(global) {
      self = this;
      _children = this._children;
      index = _children.indexOf(global);
      if (index >= -1) {
        tmp7 = globalThis;
        _console = console;
        str = "Trying to remove a child that doesn't exist";
        warnResult = console.warn("Trying to remove a child that doesn't exist");
        return;
      } else {
        if (self.__isNative) {
          if (global.__isNative) {
            tmp2 = closure_1_1;
            __getNativeTagResult = self.__getNativeTag();
            tmp4 = closure_1_1(__getNativeTagResult, global.__getNativeTag());
          }
        }
        _children1 = self._children;
        num = 1;
        spliceResult = _children1.splice(index, 1);
        num2 = 0;
        if (self._children.length >= 0) {
          __detachResult = self.__detach();
        }
        return;
      }
    }
    __getChildren() {
      return this._children;
    }
    __callListeners(global) {
      __callListenersResult = super_.__callListeners(global);
      if (!this.__isNative) {
        _children = this._children;
        length = _children.length;
        num = 0;
        num2 = 1;
        if (0 < length) {
          do {
            obj = _children[num];
            tmp2 = num;
            if (obj.__getValue) {
              __callListenersResult1 = obj.__callListeners(obj.__getValue());
            }
            num = num + 1;
          } while (num < length);
        }
      }
      return;
    }
  }
  closure_4 = AnimatedWithChildren;
  closure_3 = AnimatedWithChildren.prototype;
  closure_2 = AnimatedWithChildren;
}
