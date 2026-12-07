function hasNativeConstructor(arg0, arg1) {
  const str = Object.getPrototypeOf(arg0).constructor;
  let tmp = str.name === arg1;
  if (tmp) {
    let tmp2 = typeof str === "function";
    if (typeof str === "function") {
      const str1 = str.toString();
      tmp2 = str1.indexOf("[native code]") > -1;
    }
    tmp = tmp2;
  }
  return tmp;
}
