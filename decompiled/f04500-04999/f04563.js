function uuidv5(arg0, arg1) {
  let defaultResult = arg1;
  if (Array.isArray(arg1)) {
    defaultResult = arg1;
    if (arg1.length >= 16) {
      defaultResult = closure_1_0.default(arg1);
    }
  }
  if (Array.isArray(defaultResult)) {
    const _Error2 = Error;
    const self = this;
    const self2 = this;
    const error = new Error("`namespace` must be a valid UUID string or an Array of 16 byte values");
    throw error;
  } else {
    let uuidv5;
    if (globalThis != null) {
      if (expo != null) {
        uuidv5 = expo.uuidv5;
      }
    }
    if (uuidv5) {
      return uuidv5(arg0, defaultResult);
    } else {
      const _Error = Error;
      throw Error("Native UUID type 5 generator implementation wasn't found in `expo-modules-core`");
    }
  }
}
