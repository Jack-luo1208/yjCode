function f8162(arg0, arg1) {
  let easing;
  closure_129_0 = arg1;
  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_1_0);
  obj.outputRange = closure_1_3.map(() => { /* body not rendered: F10327 */ });
  closure_130_0 = undefined;
  closure_130_1 = undefined;
  closure_130_2 = undefined;
  closure_130_3 = undefined;
  closure_130_4 = undefined;
  ({ outputRange: closure_130_0, inputRange: closure_130_1, easing } = obj);
  if (!easing) {
    easing = closure_2_3.default.linear;
  }
  closure_130_2 = easing;
  closure_130_3 = "extend";
  if (obj.extrapolateLeft < undefined) {
    closure_130_3 = obj.extrapolateLeft;
  } else if (obj.extrapolate < undefined) {
    closure_130_3 = obj.extrapolate;
  }
  closure_130_4 = "extend";
  if (obj.extrapolateRight < undefined) {
    closure_130_4 = obj.extrapolateRight;
  } else if (obj.extrapolate < undefined) {
    closure_130_4 = obj.extrapolate;
  }
  return () => { /* body not rendered: F8159 */ };
}
