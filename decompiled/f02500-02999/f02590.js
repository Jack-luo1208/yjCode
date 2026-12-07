function isNativeFunction(arg0) {
  let tmp = typeof arg0 === "function";
  if (typeof arg0 === "function") {
    const str1 = arg0.toString();
    tmp = str1.indexOf("[native code]") > -1;
  }
  return tmp;
}
