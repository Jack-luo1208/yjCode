function getHandler(arg0, arg1) {
  const tmp = closure_1_3.getCurrentProps(arg0)[arg1];
  return typeof tmp === "function" ? tmp : undefined;
}
