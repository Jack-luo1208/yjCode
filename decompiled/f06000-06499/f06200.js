function convertIconColorPropToObject(arg0) {
  const tmp = arg0;
  if (tmp) {
    if (typeof arg0 === "object") {
      return arg0;
    }
    const obj = { default: null };
    obj.default = arg0;
    return obj;
  } else {
    return {};
  }
}
