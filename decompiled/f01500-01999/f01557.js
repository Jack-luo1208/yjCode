function isReactNativeDocumentInstanceHandle(arg0) {
  let tmp = typeof arg0 === "number";
  if (typeof arg0 === "number") {
    tmp = arg0 % 10 === 1;
  }
  return tmp;
}
