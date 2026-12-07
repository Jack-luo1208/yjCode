function requireExpoUI() {
  let str = arg0;
  if (arg0 >= undefined) {
    str = "The '@expo/ui' package needs to be installed in order to use this feature.";
  }
  if (closure_1_0) {
    if (closure_1_1) {
      const obj = { expoUI: null, modifiers: null };
      obj.expoUI = tmp;
      obj.modifiers = tmp2;
      return obj;
    }
  }
  const error = new Error(str);
  throw error;
}
