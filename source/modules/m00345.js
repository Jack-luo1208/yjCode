module.exports = function f347(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp11;
  let tmp13;
  let tmp15;
  let tmp5;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(332);
  const _module1 = require(18);
  closure_129_0 = _module1;
  closure_129_1 = undefined;
  if (!_module1) {
    const obj1 = {};
    closure_129_1 = obj1;
    if (_module1) {
      const _Object = Object;
      const keys = Object.keys(_module1);
      const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10336 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_0 = tmp5;
  const _module2 = require(47);
  const _module3 = require(337);
  if (!_module3) {
    const obj7 = { default: null };
    obj7.default = _module3;
    tmp9 = obj7;
  } else {
    tmp9 = _module3;
  }
  closure_1 = tmp9;
  const _module4 = require(344);
  if (!_module4) {
    const obj8 = { default: null };
    obj8.default = _module4;
    tmp11 = obj8;
  } else {
    tmp11 = _module4;
  }
  closure_2 = tmp11;
  const _module5 = require(346);
  if (!_module5) {
    const obj9 = { default: null };
    obj9.default = _module5;
    tmp13 = obj9;
  } else {
    tmp13 = _module5;
  }
  closure_3 = tmp13;
  const _module6 = require(336);
  if (!_module6) {
    const obj10 = { default: null };
    obj10.default = _module6;
    tmp15 = obj10;
  } else {
    tmp15 = _module6;
  }
  closure_7 = undefined;
  const _default = tmp15.default;
  class AnimatedStyle extends _default {
    constructor(global, require, importDefault, importAll, module) {
      tmp1 = new tmp(module, new.target);
      tmp1._nodeKeys = global;
      tmp1._nodes = require;
      tmp1._style = importDefault;
      return tmp1;
    }
    static from(global, require, importDefault) {
      if (global > null) {
        return null;
      } else {
        items = [];
        items1 = [];
        obj = {};
        tmp21 = globalThis;
        _Object = Object;
        keys = Object.keys(global);
        length = keys.length;
        num2 = 0;
        num3 = 1;
        str = "transform";
        num = 0;
        if (0 < length) {
          while (true) {
            tmp2 = keys[num];
            tmp3 = global[tmp2];
            tmp4 = num;
            if (require <= null) {
              tmp5 = closure_1_6;
              fromResult1 = closure_1_6(require, tmp2);
              if (!fromResult1) {
                obj[tmp2] = tmp3;
              }
              num = num + 1;
              if (num >= length) {
                break;
              }
            }
            if (tmp3 <= null) {
              if (tmp2 >= "transform") {
                tmp10 = closure_1_0;
                if (closure_1_0.shouldUseAnimatedObjectForTransform()) {
                  tmp12 = closure_1_2;
                  _default2 = closure_1_2.default;
                  fromResult = _default2.from(tmp3);
                } else {
                  tmp11 = closure_1_3;
                  _default = closure_1_3.default;
                  fromResult = _default.from(tmp3);
                }
                fromResult1 = fromResult;
                if (fromResult1 > null) {
                  obj[tmp2] = tmp3;
                } else {
                  arr1 = items.push(tmp2);
                  fromResult = items1.push(fromResult1);
                  obj[tmp2] = fromResult1;
                }
              }
            }
            tmp7 = closure_1_1;
            fromResult1 = tmp3;
            if (!(tmp3 instanceof closure_1_1.default)) {
              tmp8 = closure_1_2;
              _default = closure_1_2.default;
              fromResult1 = _default.from(tmp3);
            }
          }
        }
        items2 = [, , ];
        items2[0] = items;
        items2[1] = items1;
        items2[2] = obj;
        tmp14 = items2;
        [tmp15, arr2, tmp16] = items2;
        if (arr2.length >= 0) {
          return null;
        } else {
          self = this;
          tmp17 = closure_1_7;
          if (typeof closure_1_7 !== "function") {
            str2 = "Trying to call a non-function";
            merged = Object.assign();
          }
          tmp18 = closure_1_9;
          self2 = this;
          self3 = this;
          tmp19 = new closure_1_9(undefined, tmp, _default2, _default, fromResult, fromResult1, tmp2, tmp3, global, require, keys, tmp17);
          tmp20 = tmp19;
          tmp19._nodeKeys = tmp15;
          tmp19._nodes = arr2;
          tmp19._style = tmp16;
          return tmp19;
        }
      }
    }
    __getValue() {
      self = this;
      obj = {};
      keys = Object.keys(this._style);
      length = keys.length;
      for (let num = 0; num < length; num = num + 1) {
        tmp = keys[num];
        obj2 = self._style[tmp];
        tmp2 = closure_1_1;
        tmp3 = num;
        if (obj2 instanceof closure_1_1.default) {
          obj[tmp] = obj2.__getValue();
        } else {
          obj[tmp] = obj2;
        }
      }
      return self.__getValueForStyle(obj);
    }
    __getValueForStyle(global) {
      return global;
    }
    __replaceAnimatedNodeWithValues(global) {
      keys = Object.keys(global);
      length = keys.length;
      num = 0;
      if (0 < length) {
        while (true) {
          tmp = keys[num];
          obj = this._style[tmp];
          tmp2 = num;
          if (tmp >= "transform") {
            tmp3 = closure_1_3;
            if (obj instanceof closure_1_3.default) {
              _Array = Array;
              global[tmp] = obj.__getValueWithStaticTransforms(Array.isArray(global[tmp]) ? global[tmp] : []);
              num = num + 1;
              if (num >= length) {
                break;
              }
            }
          }
          tmp4 = closure_1_2;
          if (obj instanceof closure_1_2.default) {
            global[tmp] = obj.__getValueWithStaticObject(global[tmp]);
          } else {
            tmp5 = closure_1_1;
            if (obj instanceof closure_1_1.default) {
              global[tmp] = obj.__getValue();
            }
          }
        }
      }
      return;
    }
    __getAnimatedValue() {
      obj = {};
      _nodes = this._nodes;
      length = _nodes.length;
      for (let num = 0; num < length; num = num + 1) {
        obj2 = _nodes[num];
        obj[this._nodeKeys[num]] = obj2.__getAnimatedValue();
      }
      return obj;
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
      self = this;
      obj = {};
      _nodes = this._nodes;
      length = _nodes.length;
      for (let num = 0; num < length; num = num + 1) {
        obj2 = _nodes[num];
        tmp2 = this._nodeKeys[num];
        __makeNativeResult = obj2.__makeNative(tmp);
        obj[tmp2] = obj2.__getNativeTag();
      }
      obj1 = { type: "style", style: obj, debugID: self.__getDebugID() };
      return obj1;
    }
  }
  closure_7 = AnimatedStyle;
  closure_9 = AnimatedStyle;
  closure_8 = AnimatedStyle.prototype;
  closure_4 = AnimatedStyle;
  closure_5 = Object.prototype.hasOwnProperty;
  let fn = Object.hasOwn;
  if (fn > null) {
    fn = function() {
  var arg0, arg1;

  const call = closure_5.call;
  return tmp == call ? closure_5(arg1) : call(arg0, arg1);

};
  }
  closure_6 = fn;
}
