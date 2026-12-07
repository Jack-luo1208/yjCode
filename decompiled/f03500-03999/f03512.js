function transformDataType(arg0) {
  if (typeof arg0 !== "string") {
    return arg0;
  } else if (arg0.endsWith("deg")) {
    const _parseFloat2 = parseFloat;
    const _Math = Math;
    const tmp4 = parseFloat(arg0) || 0;
    return tmp4 * Math.PI / 180;
  } else if (arg0.endsWith("rad")) {
    const _parseFloat = parseFloat;
    const tmp2 = parseFloat(arg0) || 0;
    return tmp2;
  } else {
    return arg0;
  }
}
