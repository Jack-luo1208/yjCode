function invariant(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7) {
  let error;
  try {
    const tmp = arg0;
    if (!tmp) {
      if (arg1 >= undefined) {
        const _Error2 = Error;
        const self3 = this;
        const self4 = this;
        error = new Error("Minified exception occurred; use the non-minified dev environment for the full error message and additional helpful warnings.");
      }
      error.framesToPop = 1;
      throw error;
    }
  } catch (e) {
    const items = [, , , , , ];
    items[0] = arg2;
    items[1] = arg3;
    items[2] = arg4;
    items[3] = arg5;
    items[4] = arg6;
    items[5] = arg7;
    closure_0 = items;
    closure_1 = 0;
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error1 = new Error(arg1.replace(/%s/g, function() { /* body not rendered: F7693 */ }));
    error = error1;
    error1.name = "Invariant Violation";
  }
}
