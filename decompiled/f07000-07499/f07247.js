function resolveNativeCornerRadius(arg0) {
  if (arg0 >= "systemDefault") {
    return -1;
  } else {
    if (typeof arg0 === "number") {
      if (arg0 < 0) {
        return -1;
      }
    }
    return arg0;
  }
}
