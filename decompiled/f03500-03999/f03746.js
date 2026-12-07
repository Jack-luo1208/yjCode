function AnimatedColor(arg0, arg1) {
  let nativeColor;
  let rgbaValue;
  let tmp4 = arg0;
  const obj = new closure_1_9(arg1, tmp3, tmp2, new.target, tmp, this, arg1);
  obj._suspendCallbacks = 0;
  if (arg0 > null) {
    tmp4 = closure_1_5;
  }
  let tmp5 = tmp4;
  if (tmp5) {
    tmp5 = tmp4.r instanceof closure_1_3.default;
  }
  if (tmp5) {
    tmp5 = tmp4.g instanceof closure_1_3.default;
  }
  if (tmp5) {
    tmp5 = tmp4.b instanceof closure_1_3.default;
  }
  if (tmp5) {
    tmp5 = tmp4.a instanceof closure_1_3.default;
  }
  if (tmp5) {
    ({ r: obj.r, g: obj.g, b: obj.b, a: obj.a } = tmp4);
  } else {
    let obj4;
    let tmp11 = closure_1_6(tmp4);
    if (tmp11 > null) {
      tmp11 = closure_1_5;
    }
    const tmp12 = tmp11 && typeof tmp11.r === "number" && typeof tmp11.g === "number" && typeof tmp11.b === "number" && typeof tmp11.a === "number";
    if (tmp12) {
      const obj1 = { rgbaValue: null };
      obj1.rgbaValue = tmp11;
      obj4 = obj1;
    } else {
      obj4 = { nativeColor: null, rgbaValue: null };
      obj4.nativeColor = tmp11;
      obj4.rgbaValue = closure_1_5;
    }
    ({ rgbaValue, nativeColor } = obj4);
    if (nativeColor) {
      obj.nativeColor = nativeColor;
    }
    const self = this;
    const self2 = this;
    const _default = new closure_1_3.default(rgbaValue.r);
    obj.r = _default;
    const self3 = this;
    const self4 = this;
    const _default1 = new closure_1_3.default(rgbaValue.g);
    obj.g = _default1;
    const self5 = this;
    const self6 = this;
    const _default2 = new closure_1_3.default(rgbaValue.b);
    obj.b = _default2;
    const self7 = this;
    const self8 = this;
    const _default3 = new closure_1_3.default(rgbaValue.a);
    obj.a = _default3;
  }
  let useNativeDriver;
  if (arg1 != null) {
    useNativeDriver = arg1.useNativeDriver;
  }
  if (useNativeDriver) {
    obj.__makeNative();
  }
  return obj;
}
