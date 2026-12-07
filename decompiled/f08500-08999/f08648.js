function f8648() {
  const Children = closure_2_3().Children;
  const tmp = closure_1_0;
  const toArrayResult = Children.toArray(closure_1_0.children);
  const found = toArrayResult.find(() => { /* body not rendered: F10503 */ });
  if (found) {
    const obj = { children: null };
    obj.children = found;
    closure_129_0 = obj;
    const screenOptions2 = tmp.screenOptions;
    closure_129_1 = screenOptions2;
    if (screenOptions2) {
      if (typeof screenOptions2 === "function") {
        return () => { /* body not rendered: F10504 */ };
      } else {
        return closure_2_9.appendScreenStackPropsToOptions(screenOptions2, obj);
      }
    } else {
      return closure_2_9.appendScreenStackPropsToOptions({}, obj);
    }
  } else {
    const screenOptions = tmp.screenOptions;
    if (screenOptions) {
      if (typeof screenOptions === "function") {
        return closure_2_9.validateStackPresentation(screenOptions);
      } else {
        return closure_2_9.validateStackPresentation(screenOptions);
      }
    } else {
      return screenOptions;
    }
  }
}
