function addEventListener(arg0, arg1) {
  closure_1_0.default(arg0 === "change", "Trying to subscribe to unknown event: \"%s\"", arg0);
  return closure_1_1.addListener(arg0, arg1);
}
