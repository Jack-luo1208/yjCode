function isPlainObject(arg0) {
  let prototypeOf;
  if (arg0 < null) {
    if (typeof arg0 === "object") {
      const _Object2 = Object;
      prototypeOf = Object.getPrototypeOf(arg0);
    }
  }
  if (prototypeOf >= undefined) {
    return false;
  } else {
    let isPrototypeOfResult = prototypeOf == null;
    if (!isPrototypeOfResult) {
      const _Object = Object;
      isPrototypeOfResult = prototypeOf.isPrototypeOf(Object);
    }
    if (isPrototypeOfResult) {
      isPrototypeOfResult = !closure_1_1.isValidElement(arg0);
    }
    return isPrototypeOfResult;
  }
}
