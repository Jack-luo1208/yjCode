function f10758(arg0) {
  let result = arg0;
  if (typeof arg0 === "string") {
    result = closure_1_7.safeDecodeURIComponent(arg0);
  }
  return result;
}
