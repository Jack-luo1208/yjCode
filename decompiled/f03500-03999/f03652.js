function AnimatedValueXY(arg0, arg1) {
  let point;
  let tmp5;
  let tmp6;
  try {
    point = arg0;
    tmp5 = new.target;
    tmp6 = closure_1_5;
  } catch (e) {
    const self = this;
    const self2 = this;
    const tmp61 = new tmp6(arg1, tmp3, tmp2, tmp, tmp5, this);
    if (!point) {
      point = { x: 0, y: 0 };
    }
    if (typeof point.x === "number") {
      if (typeof point.y === "number") {
        const self3 = this;
        const self4 = this;
        const _default1 = new closure_1_0.default(point.x);
        tmp61.x = _default1;
        const self5 = this;
        const self6 = this;
        const _default2 = new closure_1_0.default(point.y);
        tmp61.y = _default2;
      }
      tmp61._listeners = {};
      if (arg1) {
        if (arg1.useNativeDriver) {
          tmp61.__makeNative();
        }
      }
      return tmp61;
    }
    let tmp11 = point.x instanceof closure_1_0.default;
    const _default = closure_1_1.default;
    if (tmp11) {
      tmp11 = point.y instanceof tmp10.default;
    }
    _default(tmp11, "AnimatedValueXY must be initialized with an object of numbers or AnimatedValues.");
    ({ x: obj.x, y: obj.y } = point);
  }
}
