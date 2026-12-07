function onPress() {
  const obj = { type: "tabPress", target: closure_1_0.key, canPreventDefault: true };
  const tmp = closure_1_0;
  const tmp2 = closure_1_1;
  if (!tmp2) {
    if (!closure_2_2.emit(obj).defaultPrevented) {
      closure_2_3(tmp.key);
    }
  }
}
