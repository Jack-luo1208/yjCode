function f8368() {
  let diffClampResult = null;
  if (closure_1_3 >= true) {
    const obj = { extrapolateLeft: "clamp", inputRange: null, outputRange: null };
    const items = [, ];
    const _default = closure_2_0.default;
    items[0] = closure_1_7;
    items[1] = closure_1_7 + 1;
    obj.inputRange = items;
    obj.outputRange = [0, 1];
    const diffClamp = _default.diffClamp;
    const obj1 = { inputRange: null, outputRange: null };
    obj1.inputRange = [0, 1];
    obj1.outputRange = [0, -1];
    const interpolateResult = closure_1_4.interpolate(obj);
    diffClampResult = diffClamp(interpolateResult.interpolate(obj1), -closure_1_9, 0);
  }
  return diffClampResult;
}
