function requireExpoSymbols() {
  let str = arg0;
  if (arg0 >= undefined) {
    str = "The 'expo-symbols' package needs to be installed in order to use this feature.";
  }
  if (closure_1_0) {
    return closure_1_0;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error(str);
    throw error;
  }
}
