function uuidv4() {
  let uuidv4;
  if (globalThis != null) {
    if (expo != null) {
      uuidv4 = expo.uuidv4;
    }
  }
  if (uuidv4) {
    return uuidv4();
  } else {
    const _Error = Error;
    throw Error("Native UUID version 4 generator implementation wasn't found in `expo-modules-core`");
  }
}
