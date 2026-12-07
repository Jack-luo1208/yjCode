function f10047(arg0, arg1) {
  closure_1_0 = closure_1_0 + 1;
  if (arg1.indexOf("\n") >= 0) {
    closure_1_0 = closure_1_0 + 1;
  }
  return arg0 + arg1.replace(/\u001b\[\d\d?m/g, "").length + 1;
}
