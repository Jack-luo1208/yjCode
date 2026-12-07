function guard(arg0, arg1, arg2) {
  closure_0 = arg0;
  closure_1 = arg2;
  if (typeof arg0 !== "function") {
    const _console = console;
    console.warn("A function must be passed to ErrorUtils.guard, got ", arg0);
    return null;
  } else {
    let str = arg1;
    if (arg1 > null) {
      str = arg0.name;
    }
    if (str > null) {
      str = "<generated guard>";
    }
    closure_2 = str;
    return function guarded() { /* body not rendered: F7581 */ };
  }
}
