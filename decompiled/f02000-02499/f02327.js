function f2327(arg0) {
  class E {
    constructor() {
      return;
    }
  }
  class Class {
    constructor() {
      self = this;
      tmp2 = closure_1_0;
      apply = closure_1_0.apply;
      if (tmp == apply) {
        tmp5 = tmp2;
        tmp6 = self;
        merged = Object.assign(self);
      } else {
        tmp3 = arguments;
        merged = apply(self, arguments);
      }
      return merged;
    }
  }
  closure_129_0 = this;
  E.prototype = this.prototype;
  const obj = Object.create(E.prototype);
  closure_1_4(obj, Class.prototype);
  Class.prototype = obj;
  Class.prototype.constructor = Class;
  Class.Interface = closure_1_4({}, this.Interface, arg0);
  Class.extend = this.extend;
  Class.getPooled = closure_1_45;
  Class.eventPool = [];
  Class.release = closure_1_46;
  return Class;
}
