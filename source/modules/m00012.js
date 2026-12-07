module.exports = function f14(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "default", obj);
  closure_1 = undefined;
  closure_2 = _x;
  closure_3 = _y;
  closure_4 = _width;
  closure_5 = _height;
  class DOMRectReadOnly {
    constructor(global, require, importDefault, importAll) {
      obj = Object.create(new.target.prototype);
      tmp = closure_1_2;
      if (tmp in obj) {
        str = "Cannot initialize private field twice.";
        merged = Object.assign();
        return;
      } else {
        obj[undefined] = tmp;
        tmp2 = closure_1_3;
        obj[undefined] = closure_1_3;
        tmp3 = closure_1_4;
        obj[undefined] = closure_1_4;
        tmp4 = closure_1_5;
        obj[undefined] = closure_1_5;
        tmp5 = global;
        __setInternalXResult = obj.__setInternalX(global);
        tmp7 = require;
        __setInternalYResult = obj.__setInternalY(require);
        tmp9 = importDefault;
        __setInternalWidthResult = obj.__setInternalWidth(importDefault);
        tmp11 = importAll;
        __setInternalHeightResult = obj.__setInternalHeight(importAll);
        return obj;
      }
    }
    toJSON() {
      size = { x: this.x, y: this.y, width: this.width, height: this.height, top: this.top, left: this.left, bottom: this.bottom, right: this.right };
      return size;
    }
    static fromRect(global) {
      tmp = closure_1_1;
      if (!global) {
        self = this;
        if (typeof tmp !== "function") {
          str3 = "Trying to call a non-function";
          merged = Object.assign();
        }
        obj = Object.create(tmp.prototype);
        if (closure_1_2 in obj) {
          str = "Cannot initialize private field twice.";
          merged1 = Object.assign();
        } else {
          obj[undefined] = tmp2;
          tmp3 = closure_1_3;
          obj[undefined] = closure_1_3;
          tmp4 = closure_1_4;
          obj[undefined] = closure_1_4;
          tmp5 = closure_1_5;
          obj[undefined] = closure_1_5;
          __setInternalXResult = obj.__setInternalX(undefined);
          __setInternalYResult = obj.__setInternalY(undefined);
          __setInternalWidthResult = obj.__setInternalWidth(undefined);
          __setInternalHeightResult = obj.__setInternalHeight(undefined);
          return obj;
        }
      }
      ({ x, y, width, height } = global);
      if (typeof tmp !== "function") {
        str4 = "Trying to call a non-function";
        merged2 = Object.assign();
      }
      obj1 = Object.create(tmp.prototype);
      if (closure_1_2 in obj1) {
        str2 = "Cannot initialize private field twice.";
        merged3 = Object.assign();
        return;
      } else {
        obj1[undefined] = tmp11;
        tmp12 = closure_1_3;
        obj1[undefined] = closure_1_3;
        tmp13 = closure_1_4;
        obj1[undefined] = closure_1_4;
        tmp14 = closure_1_5;
        obj1[undefined] = closure_1_5;
        __setInternalXResult1 = obj1.__setInternalX(x);
        __setInternalYResult1 = obj1.__setInternalY(y);
        __setInternalWidthResult1 = obj1.__setInternalWidth(width);
        __setInternalHeightResult1 = obj1.__setInternalHeight(height);
        return obj1;
      }
    }
    __getInternalX() {
      return this[closure_1_2];
    }
    __getInternalY() {
      return this[closure_1_3];
    }
    __getInternalWidth() {
      return this[closure_1_4];
    }
    __getInternalHeight() {
      return this[closure_1_5];
    }
    __setInternalX(global) {
      num = 0;
      tmp = closure_1_2;
      if (global) {
        tmp2 = globalThis;
        _Number = Number;
        num = Number(global);
      }
      this[tmp] = num;
      return;
    }
    __setInternalY(global) {
      num = 0;
      tmp = closure_1_3;
      if (global) {
        tmp2 = globalThis;
        _Number = Number;
        num = Number(global);
      }
      this[tmp] = num;
      return;
    }
    __setInternalWidth(global) {
      num = 0;
      tmp = closure_1_4;
      if (global) {
        tmp2 = globalThis;
        _Number = Number;
        num = Number(global);
      }
      this[tmp] = num;
      return;
    }
    __setInternalHeight(global) {
      try {
        tmp = global;
        num = 0;
        tmp2 = closure_1_5;
        if (!global) {
        } else {
          tmp3 = globalThis;
        }
        self = this;
        this[tmp2] = num;
        return;
      } catch (e) {
        _Number = Number;
        num = Number(global);
      }
      return;
    }
  }
  const prototype = DOMRectReadOnly.prototype;
  const _module = require(11);
  Object.defineProperty(prototype, "x", { get: function x() {

  return this[closure_2];

}, set: undefined });
  Object.defineProperty(prototype, "y", { get: function y() {

  return this[closure_3];

}, set: undefined });
  Object.defineProperty(prototype, "width", { get: function width() {

  return this[closure_4];

}, set: undefined });
  Object.defineProperty(prototype, "height", { get: function height() {

  return this[closure_5];

}, set: undefined });
  Object.defineProperty(prototype, "top", { get: function top() {

  const tmp = this[closure_5];
  const tmp2 = this[closure_3];
  return tmp < 0 ? tmp2 + tmp : tmp2;

}, set: undefined });
  Object.defineProperty(prototype, "right", { get: function right() {

  const tmp = this[closure_4];
  const tmp2 = this[closure_2];
  return tmp < 0 ? tmp2 : tmp2 + tmp;

}, set: undefined });
  Object.defineProperty(prototype, "bottom", { get: function bottom() {

  const tmp = this[closure_5];
  const tmp2 = this[closure_3];
  return tmp < 0 ? tmp2 : tmp2 + tmp;

}, set: undefined });
  Object.defineProperty(prototype, "left", { get: function left() {

  const tmp = this[closure_4];
  const tmp2 = this[closure_2];
  return tmp < 0 ? tmp2 + tmp : tmp2;

}, set: undefined });
  closure_1 = DOMRectReadOnly;
  closure_0 = DOMRectReadOnly;
  const obj1 = { clone() {
  var arg0;

  let height;
  let width;
  let x;
  let y;
  ({ x, y, width, height } = arg0);
  const tmp = closure_0;
  if (typeof closure_0 !== "function") {
    const merged = Object.assign();
  }
  const obj = Object.create(tmp.prototype);
  if (closure_2 in obj) {
    const merged1 = Object.assign();
  } else {
    obj[undefined] = tmp2;
    obj[undefined] = closure_3;
    obj[undefined] = closure_4;
    obj[undefined] = closure_5;
    obj.__setInternalX(x);
    obj.__setInternalY(y);
    obj.__setInternalWidth(width);
    obj.__setInternalHeight(height);
    return obj;
  }

} };
  _module.setPlatformObject(DOMRectReadOnly, obj1);
}
