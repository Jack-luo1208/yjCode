function getRgbaValueAndNativeColor(arg0) {
  let tmp = closure_1_6(arg0);
  if (tmp > null) {
    tmp = closure_1_5;
  }
  const tmp2 = tmp && typeof tmp.r === "number" && typeof tmp.g === "number" && typeof tmp.b === "number" && typeof tmp.a === "number";
  if (tmp2) {
    const obj1 = { rgbaValue: null };
    obj1.rgbaValue = tmp;
    return obj1;
  } else {
    const obj = { nativeColor: null, rgbaValue: null };
    obj.nativeColor = tmp;
    obj.rgbaValue = closure_1_5;
    return obj;
  }
}
