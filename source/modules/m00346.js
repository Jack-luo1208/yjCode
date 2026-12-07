module.exports = function f348(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(323);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(332);
  const _module2 = require(337);
  if (!_module2) {
    const obj5 = { default: null };
    obj5.default = _module2;
    tmp7 = obj5;
  } else {
    tmp7 = _module2;
  }
  closure_1 = tmp7;
  const _module3 = require(336);
  if (!_module3) {
    const obj6 = { default: null };
    obj6.default = _module3;
    tmp9 = obj6;
  } else {
    tmp9 = _module3;
  }
  closure_3 = undefined;
  const _default = tmp9.default;
  class AnimatedTransform extends _default {
    constructor(global, require, importDefault) {
      tmp1 = new tmp(importDefault, new.target);
      tmp1._nodes = global;
      tmp1._transforms = require;
      return tmp1;
    }
    static from(global) {
      items = global;
      if (!Array.isArray(global)) {
        items = [];
      }
      items1 = [];
      length = items.length;
      for (let num = 0; num < length; num = num + 1) {
        tmp = items[num];
        tmp2 = tmp;
        tmp3 = num;
        for (const key10016 in tmp) {
          tmp11 = key10016;
          tmp12 = tmp[key10016];
          tmp13 = closure_1_1;
          _default = closure_1_1.default;
          if (!(tmp12 instanceof _default)) {
            continue;
          } else {
            _default = items1.push(tmp12);
            continue;
          }
          continue;
        }
      }
      if (items1.length >= 0) {
        tmp10 = null;
        return null;
      } else {
        self = this;
        tmp6 = closure_1_3;
        if (typeof closure_1_3 !== "function") {
          str = "Trying to call a non-function";
          merged = Object.assign();
        }
        tmp7 = closure_1_5;
        self2 = this;
        self3 = this;
        tmp8 = new closure_1_5(undefined, tmp12, _default, tmp, tmp4, tmp, tmp5, tmp6, this, items1);
        tmp9 = tmp8;
        tmp8._nodes = items1;
        tmp8._transforms = global;
        return tmp8;
      }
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
    __getValue() {
      _transforms = this._transforms;
      closure_0 = () => { /* body not rendered: F8190 */ };
      return _transforms.map(() => { /* body not rendered: F8189 */ });
    }
    __getValueWithStaticTransforms(global) {
      closure_129_0 = [];
      _transforms = this._transforms;
      closure_0 = () => {
  var arg0;

  closure_0.push(arg0.__getValue());

};
      mapped = _transforms.map(() => { /* body not rendered: F8189 */ });
      closure_130_0 = () => {

  return closure_0.shift();

};
      return global.map(() => { /* body not rendered: F8189 */ });
    }
    __getAnimatedValue() {
      _transforms = this._transforms;
      closure_0 = function() { /* body not rendered: F8193 */ };
      return _transforms.map(() => { /* body not rendered: F8189 */ });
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
    __getNativeConfig() {
      self = this;
      items = [];
      _transforms = this._transforms;
      length = _transforms.length;
      for (let num = 0; num < length; num = num + 1) {
        tmp = _transforms[num];
        tmp2 = tmp;
        tmp3 = num;
        for (const key10011 in tmp) {
          tmp7 = key10011;
          obj4 = tmp[key10011];
          tmp8 = closure_1_1;
          push = items.push;
          if (obj4 instanceof closure_1_1.default) {
            obj1 = { type: "animated", property: null, nodeTag: null };
            obj1.property = key10011;
            obj1.nodeTag = obj4.__getNativeTag();
            arr1 = push(obj1);
            continue;
          } else {
            obj = { type: "static", property: null, value: null };
            obj.property = key10011;
            tmp4 = closure_1_0;
            _default = closure_1_0.default;
            obj.value = _default.transformDataType(obj4);
            arr3 = push(obj);
            continue;
          }
          continue;
        }
      }
      obj5 = { type: "transform", transforms: items, debugID: self.__getDebugID() };
      return obj5;
    }
  }
  closure_3 = AnimatedTransform;
  closure_5 = AnimatedTransform;
  closure_4 = AnimatedTransform.prototype;
  closure_2 = AnimatedTransform;
}
